#!/usr/bin/env bash
#
# 1.21 renamed most data pack directories to singular form. Minecraft scans only the new names,
# so a file left in an old plural directory is silently ignored: no parse error, no log line.
# That is exactly how this mod once shipped an advancement that never registered (#2) and a Diet
# integration that never applied.
#
# This check is static on purpose - it catches the mistake even when no datagen provider has ever
# heard of the file, which `runData` cannot do because it only writes src/generated.

set -uo pipefail

# Directories directly under data/<namespace>/ that are no longer read.
NAMESPACE_DIRS=(advancements recipes loot_tables item_modifiers predicates structures functions damage_types)
# Directories directly under data/<namespace>/tags/ that are no longer read.
TAG_DIRS=(items blocks entity_types fluids game_events damage_types)

ROOTS=("src/main/resources/data" "src/generated/resources/data")
status=0

report() {
    echo "::error file=$1::data pack directory '$(basename "$1")' is not read by 1.21 (renamed to singular)"
    status=1
}

for root in "${ROOTS[@]}"; do
    [ -d "$root" ] || continue

    for name in "${NAMESPACE_DIRS[@]}"; do
        while IFS= read -r dir; do
            report "$dir"
        done < <(find "$root" -mindepth 2 -maxdepth 2 -type d -name "$name" -print)
    done

    for name in "${TAG_DIRS[@]}"; do
        while IFS= read -r dir; do
            report "$dir"
        done < <(find "$root" -mindepth 3 -maxdepth 3 -type d -path "*/tags/$name" -print)
    done
done

if [ "$status" -eq 0 ]; then
    echo "data pack directory names: ok"
fi

exit "$status"
