# Changelog

All notable changes to this mod are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and versions use the
`<minecraft>-<mod>` scheme this repository has always used (`1.21.1-1.0.2`).

History before `1.21.1-1.0.2` is maintained by the original author at
[KreloX/Large-Meals](https://github.com/KreloX/Large-Meals).

## [Unreleased]

## [1.21.1-1.0.2] - 2026-11-29

### Fixed

- The mod's only advancement (`large_meals:main/get_mutton_rack`) never registered.
  Since 1.21 the datapack directory is `advancement` (singular) and anything under
  `advancements/` is never scanned, so the game silently ignored the file. Moved it
  to `data/large_meals/advancement/main/` and changed `display.icon` from the
  pre-1.20.5 `item` field to `id`, which `Advancement.CODEC` requires — the old
  field would still have failed parsing at the correct path. (#2)
- Placed food lost its plate texture on Farmer's Delight 1.3.x. FD replaced
  `tray_top` with `tray` and dropped `honey_glazed_ham_bone`, so six model
  references resolved to the missing texture. Both textures are now bundled under
  the mod's own namespace (`large_meals:block/tray_top`, `tray_bottom`, `bone`), so
  the models no longer depend on FD's internal asset names. Farmer's Delight is MIT
  licensed; see the credits in `gradle.properties`. (#4)
- The rack's bone elements rendered as solid black boxes. The block models never
  declared a render type, so transparent texels were drawn opaque. All 15 block
  models now declare `render_type: minecraft:cutout`, which is the supported
  mechanism in NeoForge 21.1 (`ItemBlockRenderTypes` is deprecated in its favour).
  (#4)
- The Diet integration tags sat on the pre-1.21 `tags/items` directory, so Diet
  never saw them. Moved to `tags/item`.
- `vi_vn.json` was stored as UTF-16LE. Minecraft reads language files as UTF-8, so
  the whole Vietnamese translation failed to load. Re-encoded as UTF-8.

### Added

- Simplified Chinese translation (`zh_cn.json`), contributed in #3 and verified
  against the current `en_us` keys (21/21 covered).

### Changed

- The build now targets Farmer's Delight `1.21.1-1.3.4`, and the data generation
  sources were migrated to FD 1.3.x's tag constants (`CommonTags.Items`,
  `ModTags.Items`). They previously did not compile against the current FD at all.
- The Farmer's Delight dependency is now `[1.3,2)` instead of a bare `1`. A bare
  version is not a constraint in FML — `9.0` loads happily next to 1.3.4 — so the
  old declaration promised nothing. **This is breaking for anyone still on FD
  1.2.x: the game stops at the loading screen with an explicit message.**

### Notes

- Verified with `gradlew build` and `gradlew runData`; both pass on NeoForge
  21.1.219 with JDK 21.
