package cz.krelox.large_meals.item;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.registry.ModEffects;

/**
 * Food values for every dish in the mod, kept apart from {@link LMItems} so the numbers can be
 * compared at a glance.
 * <p>
 * This also removes the shadowing the old nested class caused: it was called {@code FoodValues}
 * inside {@code LMItems}, which hid Farmer's Delight's class of the same name, so the duration
 * constants below looked like they were defined locally when they were imported from FD.
 */
public final class LMFoods {
    /**
     * How long the three sweets hand out Regeneration, in ticks. Deliberately shorter than Farmer's
     * Delight's duration ladder, which starts at {@link FoodValues#BRIEF_DURATION}.
     */
    private static final int REGENERATION_DURATION = 5 * 20;

    // Basic foods
    public static final FoodProperties RAW_MUTTON_RACK = base(5, 0.3F).build();
    public static final FoodProperties COOKED_MUTTON_RACK = base(10, 0.8F).build();

    // Soups and stews
    public static final FoodProperties PUFFERFISH_BROTH = meal(8, 0.7F, ModEffects.COMFORT, FoodValues.SHORT_DURATION).build();
    public static final FoodProperties POTATO_SOUP = meal(10, 0.6F, ModEffects.COMFORT, FoodValues.MEDIUM_DURATION).build();
    public static final FoodProperties RED_SOUP = meal(10, 0.6F, ModEffects.COMFORT, FoodValues.MEDIUM_DURATION).build();
    public static final FoodProperties TOMATO_EGG_SOUP = meal(10, 0.6F, ModEffects.COMFORT, FoodValues.MEDIUM_DURATION).build();

    // Plated meals
    public static final FoodProperties COD_DELUXE = meal(12, 0.8F, ModEffects.NOURISHMENT, FoodValues.MEDIUM_DURATION).build();
    public static final FoodProperties HEARTY_LUNCH = meal(12, 0.8F, ModEffects.NOURISHMENT, FoodValues.MEDIUM_DURATION)
            .effect(() -> instant(MobEffects.REGENERATION, REGENERATION_DURATION), 1.0F)
            .build();
    public static final FoodProperties CHICKEN_CURRY = meal(12, 0.8F, ModEffects.NOURISHMENT, FoodValues.MEDIUM_DURATION).build();
    public static final FoodProperties PASTA_WITH_MUSHROOM_SAUCE = meal(12, 0.8F, ModEffects.NOURISHMENT, FoodValues.MEDIUM_DURATION).build();

    // Feasts
    public static final FoodProperties OMURICE = meal(12, 0.8F, ModEffects.NOURISHMENT, FoodValues.LONG_DURATION).build();
    public static final FoodProperties MUSHROOM_POT_PIE = meal(12, 0.8F, ModEffects.COMFORT, FoodValues.LONG_DURATION).build();
    public static final FoodProperties ROASTED_MUTTON_RACK = meal(14, 0.75F, ModEffects.NOURISHMENT, FoodValues.LONG_DURATION).build();

    // Sweets
    public static final FoodProperties SWEET_BERRY_CUSTARD = meal(7, 0.6F, MobEffects.REGENERATION, REGENERATION_DURATION)
            .alwaysEdible()
            .build();
    public static final FoodProperties RICE_PUDDING = meal(7, 0.6F, MobEffects.REGENERATION, REGENERATION_DURATION).build();

    private static FoodProperties.Builder base(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation);
    }

    /** A dish that always applies one Farmer's Delight effect at amplifier 0. */
    private static FoodProperties.Builder meal(int nutrition, float saturation, Holder<MobEffect> effect, int duration) {
        return base(nutrition, saturation).effect(() -> instant(effect, duration), 1.0F);
    }

    private static MobEffectInstance instant(Holder<MobEffect> effect, int duration) {
        return new MobEffectInstance(effect, duration, 0);
    }

    private LMFoods() {
    }
}
