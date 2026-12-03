package net.derpymeow.hospitals.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import net.derpymeow.hospitals.network.HospitalsModVariables;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;

public class BtypesetProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		{
			(commandParameterEntity(arguments, "pname")).getCapability(HospitalsModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
				capability.blood_type = (((StringArgumentType.getString(arguments, "set_type")).replace("]", "")).replace(" ", "")).toUpperCase();
				capability.markSyncDirty();
			});
		}
		if (entity instanceof Player _player && !_player.level().isClientSide())
			_player.displayClientMessage(
					Component.literal(("Set blood type of " + (commandParameterEntity(arguments, "pname")).getDisplayName().getString() + " to "
							+ (((commandParameterEntity(arguments, "pname")).getCapability(HospitalsModVariables.PLAYER_VARIABLES).orElseGet(HospitalsModVariables.PlayerVariables::new).blood_type.replace("]", "")).replace(" ", "")).toUpperCase())),
					false);
	}

	private static Entity commandParameterEntity(CommandContext<CommandSourceStack> arguments, String parameter) {
		try {
			return EntityArgument.getEntity(arguments, parameter);
		} catch (CommandSyntaxException e) {
			e.printStackTrace();
			return null;
		}
	}
}