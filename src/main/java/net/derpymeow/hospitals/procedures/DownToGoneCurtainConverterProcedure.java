package net.derpymeow.hospitals.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.derpymeow.hospitals.init.HospitalsModBlocks;

public class DownToGoneCurtainConverterProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == HospitalsModBlocks.CURTAIN_RAIL_SEGMENT.get()) {
			world.setBlock(BlockPos.containing(x + 1, y, z), (blockStateWithDirection(HospitalsModBlocks.CURTAIN_RAILS_SEGMENT_EMPTY.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 1, y, z))))))),
					3);
			world.setBlock(BlockPos.containing(x + 1, y - 1, z + 0), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x + 1, y - 2, z + 0), Blocks.AIR.defaultBlockState(), 3);
			DownToGoneCurtainConverterProcedure.execute(world, x + 1, y, z);
		}
		if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == HospitalsModBlocks.CURTAIN_RAIL_SEGMENT.get()) {
			world.setBlock(BlockPos.containing(x - 1, y, z), (blockStateWithDirection(HospitalsModBlocks.CURTAIN_RAILS_SEGMENT_EMPTY.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 1, y, z))))))),
					3);
			world.setBlock(BlockPos.containing(x - 1, y - 1, z + 0), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x - 1, y - 2, z + 0), Blocks.AIR.defaultBlockState(), 3);
			DownToGoneCurtainConverterProcedure.execute(world, x - 1, y, z);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == HospitalsModBlocks.CURTAIN_RAIL_SEGMENT.get()) {
			world.setBlock(BlockPos.containing(x, y, z + 1), (blockStateWithDirection(HospitalsModBlocks.CURTAIN_RAILS_SEGMENT_EMPTY.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z + 1))))))),
					3);
			world.setBlock(BlockPos.containing(x + 0, y - 1, z + 1), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x + 0, y - 2, z + 1), Blocks.AIR.defaultBlockState(), 3);
			DownToGoneCurtainConverterProcedure.execute(world, x, y, z + 1);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == HospitalsModBlocks.CURTAIN_RAIL_SEGMENT.get()) {
			world.setBlock(BlockPos.containing(x, y, z - 1), (blockStateWithDirection(HospitalsModBlocks.CURTAIN_RAILS_SEGMENT_EMPTY.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z - 1))))))),
					3);
			world.setBlock(BlockPos.containing(x + 0, y - 1, z - 1), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x + 0, y - 2, z - 1), Blocks.AIR.defaultBlockState(), 3);
			DownToGoneCurtainConverterProcedure.execute(world, x, y, z - 1);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == HospitalsModBlocks.CURTAIN_RAIL_SEGMENT.get()) {
			world.setBlock(BlockPos.containing(x, y, z), (blockStateWithDirection(HospitalsModBlocks.CURTAIN_RAILS_SEGMENT_EMPTY.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z))))))), 3);
			world.setBlock(BlockPos.containing(x + 0, y - 1, z + 0), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x + 0, y - 2, z + 0), Blocks.AIR.defaultBlockState(), 3);
		}
		if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == HospitalsModBlocks.CURTAINRAILSEGMENTCORNER.get()) {
			world.setBlock(BlockPos.containing(x + 1, y, z),
					(blockStateWithDirection(HospitalsModBlocks.CURTAINRAILSSEGMENTEMPTY_CORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 1, y, z))))))), 3);
			world.setBlock(BlockPos.containing(x + 1, y - 1, z + 0), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x + 1, y - 2, z + 0), Blocks.AIR.defaultBlockState(), 3);
			DownToGoneCurtainConverterProcedure.execute(world, x + 1, y, z);
		}
		if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == HospitalsModBlocks.CURTAINRAILSEGMENTCORNER.get()) {
			world.setBlock(BlockPos.containing(x - 1, y, z),
					(blockStateWithDirection(HospitalsModBlocks.CURTAINRAILSSEGMENTEMPTY_CORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 1, y, z))))))), 3);
			world.setBlock(BlockPos.containing(x - 1, y - 1, z + 0), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x - 1, y - 2, z + 0), Blocks.AIR.defaultBlockState(), 3);
			DownToGoneCurtainConverterProcedure.execute(world, x - 1, y, z);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == HospitalsModBlocks.CURTAINRAILSEGMENTCORNER.get()) {
			world.setBlock(BlockPos.containing(x, y, z + 1),
					(blockStateWithDirection(HospitalsModBlocks.CURTAINRAILSSEGMENTEMPTY_CORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z + 1))))))), 3);
			world.setBlock(BlockPos.containing(x + 0, y - 1, z + 1), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x + 0, y - 2, z + 1), Blocks.AIR.defaultBlockState(), 3);
			DownToGoneCurtainConverterProcedure.execute(world, x, y, z + 1);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == HospitalsModBlocks.CURTAINRAILSEGMENTCORNER.get()) {
			world.setBlock(BlockPos.containing(x, y, z - 1),
					(blockStateWithDirection(HospitalsModBlocks.CURTAINRAILSSEGMENTEMPTY_CORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z - 1))))))), 3);
			world.setBlock(BlockPos.containing(x + 0, y - 1, z - 1), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x + 0, y - 2, z - 1), Blocks.AIR.defaultBlockState(), 3);
			DownToGoneCurtainConverterProcedure.execute(world, x, y, z - 1);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == HospitalsModBlocks.CURTAINRAILSEGMENTCORNER.get()) {
			world.setBlock(BlockPos.containing(x, y, z), (blockStateWithDirection(HospitalsModBlocks.CURTAINRAILSSEGMENTEMPTY_CORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z))))))), 3);
			world.setBlock(BlockPos.containing(x + 0, y - 1, z + 0), Blocks.AIR.defaultBlockState(), 3);
			world.setBlock(BlockPos.containing(x + 0, y - 2, z + 0), Blocks.AIR.defaultBlockState(), 3);
		}
	}

	private static Direction getDirectionFromBlockState(BlockState blockState) {
		Property<?> prop = getPropertyByName(blockState, "facing");
		if (prop instanceof DirectionProperty dp)
			return blockState.getValue(dp);
		prop = getPropertyByName(blockState, "axis");
		return prop instanceof EnumProperty ep && ep.getPossibleValues().toArray()[0] instanceof Direction.Axis ? Direction.fromAxisAndDirection((Direction.Axis) blockState.getValue(ep), Direction.AxisDirection.POSITIVE) : Direction.NORTH;
	}

	private static BlockState blockStateWithDirection(BlockState blockState, Direction newValue) {
		Property<?> prop = blockState.getBlock().getStateDefinition().getProperty("facing");
		if (prop instanceof DirectionProperty dp && dp.getPossibleValues().contains(newValue))
			return blockState.setValue(dp, newValue);
		prop = blockState.getBlock().getStateDefinition().getProperty("axis");
		return prop instanceof EnumProperty ep && ep.getPossibleValues().contains(newValue.getAxis()) ? blockState.setValue(ep, newValue.getAxis()) : blockState;
	}

	private static Property<?> getPropertyByName(BlockState state, String name) {
		for (Property<?> property : state.getProperties()) {
			if (property.getName().equals(name)) {
				return property;
			}
		}
		return null;
	}
}