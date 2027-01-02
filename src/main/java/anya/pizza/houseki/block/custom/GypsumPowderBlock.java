package anya.pizza.houseki.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

public class GypsumPowderBlock extends FallingBlock {

    public GypsumPowderBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public void onLand(@NonNull Level level, @NonNull BlockPos pos, @NonNull BlockState state, @NonNull BlockState replacedBlock, @NonNull FallingBlockEntity entity) {
        if (GypsumPowderBlock.shouldSolidify(level, pos, replacedBlock)) {
            level.setBlockAndUpdate(pos, this.defaultBlockState());
        }
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState replacedBlock;
        BlockPos pos;
        Level level = context.getLevel();
        if (GypsumPowderBlock.shouldSolidify(level, pos = context.getClickedPos(), replacedBlock = level.getBlockState(pos))) {
            return this.defaultBlockState();
        }
        return super.getStateForPlacement(context);
    }

    private static boolean shouldSolidify(BlockGetter level, BlockPos pos, BlockState replacedBlock) {
        return GypsumPowderBlock.canSolidify(replacedBlock) || GypsumPowderBlock.touchesLiquid(level, pos);
    }

    private static boolean touchesLiquid(BlockGetter level, BlockPos pos) {
        boolean touchesLiquid = false;
        BlockPos.MutableBlockPos testPos = pos.mutable();
        for (Direction direction : Direction.values()) {
            BlockState blockState = level.getBlockState(testPos);
            if (direction == Direction.DOWN && !GypsumPowderBlock.canSolidify(blockState)) continue;
            testPos.setWithOffset(pos, direction);
            blockState = level.getBlockState(testPos);
            if (!GypsumPowderBlock.canSolidify(blockState) || blockState.isFaceSturdy(level, pos, direction.getOpposite())) continue;
            touchesLiquid = true;
            break;
        }
        return touchesLiquid;
    }

    private static boolean canSolidify(BlockState state) {
        return state.getFluidState().is(FluidTags.WATER);
    }

    @Override
    @NonNull
    protected BlockState updateShape(@NonNull BlockState state, @NonNull LevelReader level, @NonNull ScheduledTickAccess ticks, @NonNull BlockPos pos, @NonNull Direction directionToNeighbour, @NonNull BlockPos neighbourPos, @NonNull BlockState neighbourState, @NonNull RandomSource random) {
        if (GypsumPowderBlock.touchesLiquid(level, pos)) {
            return this.defaultBlockState();
        }
        return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }

    @Override
    public int getDustColor(BlockState blockState, @NonNull BlockGetter level, @NonNull BlockPos pos) {
        return blockState.getMapColor(level, pos).col;
    }
}