package net.derpymeow.hospitals.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class MiniTilesBlock extends Block {
	public MiniTilesBlock() {
		super(BlockBehaviour.Properties.of().strength(1f, 10f));
	}
}