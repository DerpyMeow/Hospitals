package net.derpymeow.hospitals.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.derpymeow.hospitals.init.HospitalsModBlocks;

public class TGoneToDownCurtainConverterProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == HospitalsModBlocks.T_CURTAINRAILSEGMENTEMPTY.get()) {
			world.setBlock(BlockPos.containing(x + 1, y, z + 0), (blockStateWithDirection(HospitalsModBlocks.T_CURTAINRAILSEGMENT.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 1, y, z + 0))))))),
					3);
			if (!(HospitalsModBlocks.T_CURTAINMAINSEGMENT.get() == (world.getBlockState(BlockPos.containing(x + 1, y - 2, z + 0))).getBlock())) {
				if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 1, y - 2, z + 0))).getBlock() && Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 1, y - 1, z + 0))).getBlock()) {
					world.setBlock(BlockPos.containing(x + 1, y - 2, z + 0),
							(blockStateWithDirection(HospitalsModBlocks.T_CURTAINMAINSEGMENT.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 1, y, z + 0))))))), 3);
				} else {
					world.setBlock(BlockPos.containing(x + 1, y, z + 0), Blocks.AIR.defaultBlockState(), 3);
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, (x + 1), y, (z + 0), new ItemStack(HospitalsModBlocks.T_CURTAINRAILSEGMENT.get()));
						entityToSpawn.setPickUpDelay(2);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			TGoneToDownCurtainConverterProcedure.execute(world, x + 1, y, z, blockstate);
		}
		if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == HospitalsModBlocks.T_CURTAINRAILSEGMENTEMPTY.get()) {
			world.setBlock(BlockPos.containing(x - 1, y, z), (blockStateWithDirection(HospitalsModBlocks.T_CURTAINRAILSEGMENT.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 1, y, z))))))), 3);
			if (!(HospitalsModBlocks.T_CURTAINMAINSEGMENT.get() == (world.getBlockState(BlockPos.containing(x - 1, y - 2, z + 0))).getBlock())) {
				if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x - 1, y - 2, z + 0))).getBlock() && Blocks.AIR == (world.getBlockState(BlockPos.containing(x - 1, y - 1, z + 0))).getBlock()) {
					world.setBlock(BlockPos.containing(x - 1, y - 2, z + 0),
							(blockStateWithDirection(HospitalsModBlocks.T_CURTAINMAINSEGMENT.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 1, y, z + 0))))))), 3);
				} else {
					world.setBlock(BlockPos.containing(x - 1, y, z + 0), Blocks.AIR.defaultBlockState(), 3);
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, (x - 1), y, (z + 0), new ItemStack(HospitalsModBlocks.T_CURTAINRAILSEGMENT.get()));
						entityToSpawn.setPickUpDelay(2);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			TGoneToDownCurtainConverterProcedure.execute(world, x - 1, y, z, blockstate);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == HospitalsModBlocks.T_CURTAINRAILSEGMENTEMPTY.get()) {
			world.setBlock(BlockPos.containing(x, y, z + 1), (blockStateWithDirection(HospitalsModBlocks.T_CURTAINRAILSEGMENT.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z + 1))))))), 3);
			if (!(HospitalsModBlocks.T_CURTAINMAINSEGMENT.get() == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z + 1))).getBlock())) {
				if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z + 1))).getBlock() && Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 1, z + 1))).getBlock()) {
					world.setBlock(BlockPos.containing(x + 0, y - 2, z + 1),
							(blockStateWithDirection(HospitalsModBlocks.T_CURTAINMAINSEGMENT.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 0, y, z + 1))))))), 3);
				} else {
					world.setBlock(BlockPos.containing(x + 0, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0), y, (z + 1), new ItemStack(HospitalsModBlocks.T_CURTAINRAILSEGMENT.get()));
						entityToSpawn.setPickUpDelay(2);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			TGoneToDownCurtainConverterProcedure.execute(world, x, y, z + 1, blockstate);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == HospitalsModBlocks.T_CURTAINRAILSEGMENTEMPTY.get()) {
			world.setBlock(BlockPos.containing(x, y, z - 1), (blockStateWithDirection(HospitalsModBlocks.T_CURTAINRAILSEGMENT.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z - 1))))))), 3);
			if (!(HospitalsModBlocks.T_CURTAINMAINSEGMENT.get() == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z - 1))).getBlock())) {
				if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z - 1))).getBlock() && Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 1, z - 1))).getBlock()) {
					world.setBlock(BlockPos.containing(x + 0, y - 2, z - 1),
							(blockStateWithDirection(HospitalsModBlocks.T_CURTAINMAINSEGMENT.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 0, y, z - 1))))))), 3);
				} else {
					world.setBlock(BlockPos.containing(x + 0, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0), y, (z - 1), new ItemStack(HospitalsModBlocks.T_CURTAINRAILSEGMENT.get()));
						entityToSpawn.setPickUpDelay(2);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			TGoneToDownCurtainConverterProcedure.execute(world, x, y, z - 1, blockstate);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == HospitalsModBlocks.T_CURTAINRAILSEGMENTEMPTY.get()) {
			world.setBlock(BlockPos.containing(x, y, z), (blockStateWithDirection(HospitalsModBlocks.T_CURTAINRAILSEGMENT.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z))))))), 3);
			if (!(HospitalsModBlocks.T_CURTAINMAINSEGMENT.get() == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z + 0))).getBlock())) {
				if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z + 0))).getBlock() && Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 1, z + 0))).getBlock()) {
					world.setBlock(BlockPos.containing(x + 0, y - 2, z + 0),
							(blockStateWithDirection(HospitalsModBlocks.T_CURTAINMAINSEGMENT.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 0, y, z + 0))))))), 3);
				} else {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(HospitalsModBlocks.T_CURTAINRAILSEGMENT.get()));
						entityToSpawn.setPickUpDelay(2);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
		}
		if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == HospitalsModBlocks.T_CURTAINRAILSSEGMENTEMPTY_CORNER.get()) {
			world.setBlock(BlockPos.containing(x + 1, y, z + 0),
					(blockStateWithDirection(HospitalsModBlocks.T_CURTAINRAILSEGMENTCORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 1, y, z + 0))))))), 3);
			if (!(HospitalsModBlocks.T_CURTAINMAINSEGMENTCORNER.get() == (world.getBlockState(BlockPos.containing(x + 1, y - 2, z + 0))).getBlock())) {
				if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 1, y - 2, z + 0))).getBlock() && Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 1, y - 1, z + 0))).getBlock()) {
					world.setBlock(BlockPos.containing(x + 1, y - 2, z + 0),
							(blockStateWithDirection(HospitalsModBlocks.T_CURTAINMAINSEGMENTCORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 1, y, z + 0))))))), 3);
				} else {
					world.setBlock(BlockPos.containing(x + 1, y, z + 0), Blocks.AIR.defaultBlockState(), 3);
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, (x + 1), y, (z + 0), new ItemStack(HospitalsModBlocks.T_CURTAINRAILSEGMENTCORNER.get()));
						entityToSpawn.setPickUpDelay(2);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			TGoneToDownCurtainConverterProcedure.execute(world, x + 1, y, z, blockstate);
		}
		if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == HospitalsModBlocks.T_CURTAINRAILSSEGMENTEMPTY_CORNER.get()) {
			world.setBlock(BlockPos.containing(x - 1, y, z), (blockStateWithDirection(HospitalsModBlocks.T_CURTAINRAILSEGMENTCORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 1, y, z))))))),
					3);
			if (!(HospitalsModBlocks.T_CURTAINMAINSEGMENTCORNER.get() == (world.getBlockState(BlockPos.containing(x - 1, y - 2, z + 0))).getBlock())) {
				if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x - 1, y - 2, z + 0))).getBlock() && Blocks.AIR == (world.getBlockState(BlockPos.containing(x - 1, y - 1, z + 0))).getBlock()) {
					world.setBlock(BlockPos.containing(x - 1, y - 2, z + 0),
							(blockStateWithDirection(HospitalsModBlocks.T_CURTAINMAINSEGMENTCORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 1, y, z + 0))))))), 3);
				} else {
					world.setBlock(BlockPos.containing(x - 1, y, z + 0), Blocks.AIR.defaultBlockState(), 3);
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, (x - 1), y, (z + 0), new ItemStack(HospitalsModBlocks.T_CURTAINRAILSEGMENTCORNER.get()));
						entityToSpawn.setPickUpDelay(2);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			TGoneToDownCurtainConverterProcedure.execute(world, x - 1, y, z, blockstate);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == HospitalsModBlocks.T_CURTAINRAILSSEGMENTEMPTY_CORNER.get()) {
			world.setBlock(BlockPos.containing(x, y, z + 1), (blockStateWithDirection(HospitalsModBlocks.T_CURTAINRAILSEGMENTCORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z + 1))))))),
					3);
			if (!(HospitalsModBlocks.T_CURTAINMAINSEGMENTCORNER.get() == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z + 1))).getBlock())) {
				if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z + 1))).getBlock() && Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 1, z + 1))).getBlock()) {
					world.setBlock(BlockPos.containing(x + 0, y - 2, z + 1),
							(blockStateWithDirection(HospitalsModBlocks.T_CURTAINMAINSEGMENTCORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 0, y, z + 1))))))), 3);
				} else {
					world.setBlock(BlockPos.containing(x + 0, y, z + 1), Blocks.AIR.defaultBlockState(), 3);
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0), y, (z + 1), new ItemStack(HospitalsModBlocks.T_CURTAINRAILSEGMENTCORNER.get()));
						entityToSpawn.setPickUpDelay(2);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			TGoneToDownCurtainConverterProcedure.execute(world, x, y, z + 1, blockstate);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == HospitalsModBlocks.T_CURTAINRAILSSEGMENTEMPTY_CORNER.get()) {
			world.setBlock(BlockPos.containing(x, y, z - 1), (blockStateWithDirection(HospitalsModBlocks.T_CURTAINRAILSEGMENTCORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z - 1))))))),
					3);
			if (!(HospitalsModBlocks.T_CURTAINMAINSEGMENTCORNER.get() == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z - 1))).getBlock())) {
				if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z - 1))).getBlock() && Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 1, z - 1))).getBlock()) {
					world.setBlock(BlockPos.containing(x + 0, y - 2, z - 1),
							(blockStateWithDirection(HospitalsModBlocks.T_CURTAINMAINSEGMENTCORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 0, y, z - 1))))))), 3);
				} else {
					world.setBlock(BlockPos.containing(x + 0, y, z - 1), Blocks.AIR.defaultBlockState(), 3);
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0), y, (z - 1), new ItemStack(HospitalsModBlocks.T_CURTAINRAILSEGMENTCORNER.get()));
						entityToSpawn.setPickUpDelay(2);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
			TGoneToDownCurtainConverterProcedure.execute(world, x, y, z - 1, blockstate);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == HospitalsModBlocks.T_CURTAINRAILSSEGMENTEMPTY_CORNER.get()) {
			world.setBlock(BlockPos.containing(x, y, z), (blockStateWithDirection(HospitalsModBlocks.T_CURTAINRAILSEGMENTCORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x, y, z))))))), 3);
			if (!(HospitalsModBlocks.T_CURTAINMAINSEGMENTCORNER.get() == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z + 0))).getBlock())) {
				if (Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 2, z + 0))).getBlock() && Blocks.AIR == (world.getBlockState(BlockPos.containing(x + 0, y - 1, z + 0))).getBlock()) {
					world.setBlock(BlockPos.containing(x + 0, y - 2, z + 0),
							(blockStateWithDirection(HospitalsModBlocks.T_CURTAINMAINSEGMENTCORNER.get().defaultBlockState(), (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 0, y, z + 0))))))), 3);
				} else {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
					if (world instanceof ServerLevel _level) {
						ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(HospitalsModBlocks.T_CURTAINRAILSEGMENTCORNER.get()));
						entityToSpawn.setPickUpDelay(2);
						_level.addFreshEntity(entityToSpawn);
					}
				}
			}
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