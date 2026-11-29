package cz.krelox.large_meals.item;

import cz.krelox.large_meals.LargeMeals;
import cz.krelox.large_meals.block.LMBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.item.ConsumableItem;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.common.registry.ModItems.CREATIVE_TAB_ITEMS;
import static vectorwing.farmersdelight.common.registry.ModItems.basicItem;
import static vectorwing.farmersdelight.common.registry.ModItems.bowlFoodItem;
import static vectorwing.farmersdelight.common.registry.ModItems.foodItem;

public class LMItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LargeMeals.MOD_ID);

    /** Registers an item and adds it to Farmer's Delight's creative tab. */
    private static <I extends Item> DeferredItem<I> registerWithTab(String name, Supplier<I> supplier) {
        var item = ITEMS.register(name, supplier);
        CREATIVE_TAB_ITEMS.add(item::get);
        return item;
    }

    // Foodstuffs
    public static final DeferredItem<Item> RAW_MUTTON_RACK = registerWithTab("raw_mutton_rack",
            () -> new Item(foodItem(LMFoods.RAW_MUTTON_RACK)));
    public static final DeferredItem<Item> COOKED_MUTTON_RACK = registerWithTab("cooked_mutton_rack",
            () -> new Item(foodItem(LMFoods.COOKED_MUTTON_RACK)));

    // Soups and stews
    public static final DeferredItem<ConsumableItem> PUFFERFISH_BROTH = registerWithTab("pufferfish_broth",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.PUFFERFISH_BROTH), true));
    public static final DeferredItem<ConsumableItem> POTATO_SOUP = registerWithTab("potato_soup",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.POTATO_SOUP), true));
    public static final DeferredItem<ConsumableItem> RED_SOUP = registerWithTab("red_soup",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.RED_SOUP), true));
    public static final DeferredItem<ConsumableItem> TOMATO_EGG_SOUP = registerWithTab("tomato_egg_soup",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.TOMATO_EGG_SOUP), true));

    // Plated meals
    public static final DeferredItem<ConsumableItem> COD_DELUXE = registerWithTab("cod_deluxe",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.COD_DELUXE), true));
    public static final DeferredItem<ConsumableItem> HEARTY_LUNCH = registerWithTab("hearty_lunch",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.HEARTY_LUNCH), true));
    public static final DeferredItem<ConsumableItem> CHICKEN_CURRY = registerWithTab("chicken_curry",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.CHICKEN_CURRY), true));
    public static final DeferredItem<ConsumableItem> PASTA_WITH_MUSHROOM_SAUCE = registerWithTab("pasta_with_mushroom_sauce",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.PASTA_WITH_MUSHROOM_SAUCE), true));

    // Feasts. The block item stacks to one, like Farmer's Delight's own feasts.
    public static final DeferredItem<BlockItem> OMURICE_BLOCK = registerWithTab("omurice_block",
            () -> new BlockItem(LMBlocks.OMURICE_BLOCK.get(), basicItem().stacksTo(1)));
    public static final DeferredItem<ConsumableItem> OMURICE = registerWithTab("omurice",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.OMURICE), true));
    public static final DeferredItem<BlockItem> MUSHROOM_POT_PIE_BLOCK = registerWithTab("mushroom_pot_pie_block",
            () -> new BlockItem(LMBlocks.MUSHROOM_POT_PIE_BLOCK.get(), basicItem().stacksTo(1)));
    public static final DeferredItem<ConsumableItem> MUSHROOM_POT_PIE = registerWithTab("mushroom_pot_pie",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.MUSHROOM_POT_PIE), true));
    public static final DeferredItem<BlockItem> ROASTED_MUTTON_RACK_BLOCK = registerWithTab("roasted_mutton_rack_block",
            () -> new BlockItem(LMBlocks.ROASTED_MUTTON_RACK_BLOCK.get(), basicItem().stacksTo(1)));
    public static final DeferredItem<ConsumableItem> ROASTED_MUTTON_RACK = registerWithTab("roasted_mutton_rack",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.ROASTED_MUTTON_RACK), true));

    // Sweets
    public static final DeferredItem<ConsumableItem> SWEET_BERRY_CUSTARD = registerWithTab("sweet_berry_custard",
            () -> new ConsumableItem(foodItem(LMFoods.SWEET_BERRY_CUSTARD).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));
    public static final DeferredItem<ConsumableItem> RICE_PUDDING = registerWithTab("rice_pudding",
            () -> new ConsumableItem(bowlFoodItem(LMFoods.RICE_PUDDING), true));

    private LMItems() {
    }
}
