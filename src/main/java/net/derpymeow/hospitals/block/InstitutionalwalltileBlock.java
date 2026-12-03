package net.derpymeow.hospitals.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class InstitutionalwalltileBlock extends Block {
	public InstitutionalwalltileBlock() {
		super(BlockBehaviour.Properties.of().strength(1f, 10f));
	}
}