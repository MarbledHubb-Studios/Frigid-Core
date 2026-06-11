package com.marbledhubb.frigidcore.init.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class DeerSkullBlock extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    public DeerSkullBlock(Properties properties) {
        super(properties);
    }
    private static final VoxelShape SHAPE_N = Shapes.join(Block.box(6.4999999999999964, 0, 10, 9.499999999999996, 5, 14), Block.box(4.9999999999999964, 0, 3, 10.999999999999996, 6, 10), BooleanOp.OR);
    private static final VoxelShape SHAPE_E = Shapes.join(Block.box(1.9999999999999982, 0, 6.499999999999998, 5.999999999999998, 5, 9.499999999999998), Block.box(5.999999999999998, 0, 4.999999999999998, 12.999999999999998, 6, 10.999999999999998), BooleanOp.OR);
    private static final VoxelShape SHAPE_S = Shapes.join(Block.box(6.5, 0, 2, 9.5, 5, 6), Block.box(5, 0, 6, 11, 6, 13), BooleanOp.OR);
    private static final VoxelShape SHAPE_W = Shapes.join(Block.box(9.999999999999998, 0, 6.500000000000002, 13.999999999999998, 5, 9.500000000000002), Block.box(2.9999999999999982, 0, 5.000000000000002, 9.999999999999998, 6, 11.000000000000002), BooleanOp.OR);

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(FACING)) {
            case NORTH -> SHAPE_N;
            case EAST -> SHAPE_E;
            case SOUTH -> SHAPE_S;
            case WEST -> SHAPE_W;
            default -> SHAPE_S;
        };
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {

        for (Direction direction : context.getNearestLookingDirections()) {
            if (direction.getAxis() == Direction.Axis.Y) {
                BlockState blockstate = this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());

                if (blockstate.canSurvive(context.getLevel(), context.getClickedPos())) {
                    return blockstate.setValue(HorizontalDirectionalBlock.FACING, context.getHorizontalDirection());
                }
            }
        }
        return null;
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }
}
