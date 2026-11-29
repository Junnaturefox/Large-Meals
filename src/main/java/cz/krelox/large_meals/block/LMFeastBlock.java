package cz.krelox.large_meals.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import vectorwing.farmersdelight.common.block.FeastBlock;

import java.util.function.Supplier;

/**
 * A Farmer's Delight feast served on a tray: five servings, and the empty tray is left behind
 * afterwards.
 * <p>
 * The three feasts in this mod differ only in how much room the food takes up on the tray, so
 * instead of one nearly identical block class per dish they share this one and pass their own
 * food box.
 */
public class LMFeastBlock extends FeastBlock {
    /** The bare tray everybody gets: fourteen pixels wide, two pixels tall. */
    private static final VoxelShape PLATE_SHAPE = Block.box(1.0, 0.0, 1.0, 15.0, 2.0, 15.0);

    private final VoxelShape filledShape;

    /**
     * @param foodBox the volume the food itself occupies; the tray shape is merged in automatically
     */
    public LMFeastBlock(BlockBehaviour.Properties properties, Supplier<Item> servingItem, VoxelShape foodBox) {
        // Leftovers are always on: the blockstate provider expects a "_leftover" model for serving 0.
        super(properties, servingItem, true);
        this.filledShape = Shapes.joinUnoptimized(PLATE_SHAPE, foodBox, BooleanOp.OR);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(SERVINGS) == 0 ? PLATE_SHAPE : filledShape;
    }
}
