package net.derpymeow.hospitals.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

import net.derpymeow.hospitals.network.HospitalsModVariables;

public class RandomBloodTypeOnFirstJoinProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		double random_number_local = 0;
		random_number_local = Mth.nextInt(RandomSource.create(), 1, 8);
		if (random_number_local == 1) {
			{
				entity.getCapability(HospitalsModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.blood_type = "O-";
					capability.markSyncDirty();
				});
			}
		} else if (random_number_local == 2) {
			{
				entity.getCapability(HospitalsModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.blood_type = "O+";
					capability.markSyncDirty();
				});
			}
		} else if (random_number_local == 3) {
			{
				entity.getCapability(HospitalsModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.blood_type = "B-";
					capability.markSyncDirty();
				});
			}
		} else if (random_number_local == 4) {
			{
				entity.getCapability(HospitalsModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.blood_type = "B+";
					capability.markSyncDirty();
				});
			}
		} else if (random_number_local == 5) {
			{
				entity.getCapability(HospitalsModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.blood_type = "A-";
					capability.markSyncDirty();
				});
			}
		} else if (random_number_local == 6) {
			{
				entity.getCapability(HospitalsModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.blood_type = "A+";
					capability.markSyncDirty();
				});
			}
		} else if (random_number_local == 7) {
			{
				entity.getCapability(HospitalsModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.blood_type = "AB-";
					capability.markSyncDirty();
				});
			}
		} else if (random_number_local == 8) {
			{
				entity.getCapability(HospitalsModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.blood_type = "AB+";
					capability.markSyncDirty();
				});
			}
		}
		random_number_local = 0;
	}
}