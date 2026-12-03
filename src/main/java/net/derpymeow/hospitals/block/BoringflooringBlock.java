package net.derpymeow.hospitals.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class BoringflooringBlock extends Block {
	public BoringflooringBlock() {
		super(BlockBehaviour.Properties.of().strength(1f, 10f));
	}
}