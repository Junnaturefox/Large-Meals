package cz.krelox.large_meals.block;

import cz.krelox.large_meals.LargeMeals;
import cz.krelox.large_meals.item.LMItems;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class LMBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(LargeMeals.MOD_ID);

    // Feasts. The three differ only by the volume their food occupies on the tray.
    public static final DeferredBlock<LMFeastBlock> OMURICE_BLOCK = BLOCKS.register("omurice_block",
            () -> new LMFeastBlock(feastProperties(), LMItems.OMURICE::get,
                    Block.box(4.0, 2.0, 4.0, 12.0, 10.0, 12.0)));
    public static final DeferredBlock<LMFeastBlock> MUSHROOM_POT_PIE_BLOCK = BLOCKS.register("mushroom_pot_pie_block",
            () -> new LMFeastBlock(feastProperties(), LMItems.MUSHROOM_POT_PIE::get,
                    Block.box(2.0, 2.0, 2.0, 14.0, 6.0, 14.0)));
    public static final DeferredBlock<LMFeastBlock> ROASTED_MUTTON_RACK_BLOCK = BLOCKS.register("roasted_mutton_rack_block",
            () -> new LMFeastBlock(feastProperties(), LMItems.ROASTED_MUTTON_RACK::get,
                    Block.box(2.0, 2.0, 2.0, 14.0, 10.0, 14.0)));

    /**
     * The same properties Farmer's Delight gives its own feast blocks. Previously these blocks
     * copied {@code Blocks.CAKE}, which is an unrelated full-cake block: it left the tray sounding
     * like wool on a wooden table.
     */
    private static BlockBehaviour.Properties feastProperties() {
        return BlockBehaviour.Properties.of()
                .forceSolidOn()
                .strength(0.5F)
                .mapColor(MapColor.WOOD)
                .sound(SoundType.WOOD)
                .pushReaction(PushReaction.DESTROY);
    }

    private LMBlocks() {
    }
}
