package cz.krelox.large_meals.data;

import cz.krelox.large_meals.LargeMeals;
import cz.krelox.large_meals.item.LMItems;
import net.minecraft.advancements.critereon.EntityEquipmentPredicate;
import net.minecraft.advancements.critereon.EntityFlagsPredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import vectorwing.farmersdelight.common.loot.modifier.AddItemModifier;
import vectorwing.farmersdelight.common.tag.CommonTags;

import java.util.concurrent.CompletableFuture;

/**
 * Butchering a sheep with a knife drops a rack of mutton: raw normally, cooked if the sheep was
 * burning when it died.
 */
public class LMLootModifierProvider extends GlobalLootModifierProvider {
    public LMLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, LargeMeals.MOD_ID);
    }

    @Override
    protected void start() {
        add("scavenging_cooked_mutton_rack_from_sheep", rackFromSheep(LMItems.COOKED_MUTTON_RACK.get(), true));
        add("scavenging_raw_mutton_rack_from_sheep", rackFromSheep(LMItems.RAW_MUTTON_RACK.get(), false));
    }

    private static AddItemModifier rackFromSheep(Item rack, boolean burning) {
        return new AddItemModifier(new LootItemCondition[]{
                killedByKnife(),
                thisEntity(EntityPredicate.Builder.entity()
                        .flags(EntityFlagsPredicate.Builder.flags().setOnFire(burning))),
                thisEntity(EntityPredicate.Builder.entity().of(EntityType.SHEEP))
        }, rack, 1);
    }

    private static LootItemCondition killedByKnife() {
        return LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.DIRECT_ATTACKER,
                EntityPredicate.Builder.entity().equipment(EntityEquipmentPredicate.Builder.equipment()
                        .mainhand(ItemPredicate.Builder.item().of(CommonTags.Items.TOOLS_KNIFE)))).build();
    }

    private static LootItemCondition thisEntity(EntityPredicate.Builder predicate) {
        return LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, predicate).build();
    }
}
