package net.derpymeow.hospitals.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.items.ItemHandlerHelper;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.NonNullList;

import net.derpymeow.hospitals.network.HospitalsModVariables;
import net.derpymeow.hospitals.init.HospitalsModItems;

import java.util.List;

public class IVKitRightclickedProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		boolean foundbag = false;
		boolean matched = false;
		ItemStack chosenBag = ItemStack.EMPTY;
		double matchTier = 0;
		String tRaw = "";
		String tABO = "";
		String tRh = "";
		String tRh_written = "";
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) < (entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1)) {
			tRaw = (entity.getCapability(HospitalsModVariables.PLAYER_VARIABLES).orElseGet(HospitalsModVariables.PlayerVariables::new).blood_type).toUpperCase();
			if (tRaw.contains("AB")) {
				tABO = "AB";
			} else if (tRaw.contains("A")) {
				tABO = "A";
			} else if (tRaw.contains("B")) {
				tABO = "B";
			} else {
				tABO = "O";
			}
			if (tRaw.contains("+")) {
				tRh = "+";
				tRh_written = "positive";
			} else {
				tRh = "-";
				tRh_written = "negative";
			}
			foundbag = false;
			matched = false;
			matchTier = 0;
			chosenBag = new ItemStack(Blocks.AIR).copy();
			if (!foundbag && hasEntityInInventory(entity, new ItemStack(ForgeRegistries.ITEMS.getValue(new ResourceLocation((("hospitals:bloodbag" + (tABO).toLowerCase() + (tRh_written).toLowerCase())).toLowerCase(java.util.Locale.ENGLISH)))))) {
				foundbag = true;
				matchTier = 2;
				chosenBag = new ItemStack(ForgeRegistries.ITEMS.getValue(new ResourceLocation((("hospitals:bloodbag" + (tABO).toLowerCase() + (tRh_written).toLowerCase())).toLowerCase(java.util.Locale.ENGLISH)))).copy();
			} else if (!foundbag && hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGONEGATIVE.get())) && DonationLogicProcedure.execute("O-", tRaw)) {
				foundbag = true;
				matchTier = 1;
				chosenBag = new ItemStack(HospitalsModItems.BLOODBAGONEGATIVE.get()).copy();
			} else if (!foundbag && hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGOPOSITIVE.get())) && DonationLogicProcedure.execute("O+", tRaw)) {
				foundbag = true;
				matchTier = 1;
				chosenBag = new ItemStack(HospitalsModItems.BLOODBAGOPOSITIVE.get()).copy();
			} else if (!foundbag && hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGANEGATIVE.get())) && DonationLogicProcedure.execute("A-", tRaw)) {
				foundbag = true;
				matchTier = 1;
				chosenBag = new ItemStack(HospitalsModItems.BLOODBAGANEGATIVE.get()).copy();
			} else if (!foundbag && hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGAPOSITIVE.get())) && DonationLogicProcedure.execute("A+", tRaw)) {
				foundbag = true;
				matchTier = 1;
				chosenBag = new ItemStack(HospitalsModItems.BLOODBAGAPOSITIVE.get()).copy();
			} else if (!foundbag && hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGBNEGATIVE.get())) && DonationLogicProcedure.execute("B-", tRaw)) {
				foundbag = true;
				matchTier = 1;
				chosenBag = new ItemStack(HospitalsModItems.BLOODBAGBNEGATIVE.get()).copy();
			} else if (!foundbag && hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGBPOSITIVE.get())) && DonationLogicProcedure.execute("B+", tRaw)) {
				foundbag = true;
				matchTier = 1;
				chosenBag = new ItemStack(HospitalsModItems.BLOODBAGBPOSITIVE.get()).copy();
			} else if (!foundbag && hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGABNEGATIVE.get())) && DonationLogicProcedure.execute("AB-", tRaw)) {
				foundbag = true;
				matchTier = 1;
				chosenBag = new ItemStack(HospitalsModItems.BLOODBAGABNEGATIVE.get()).copy();
			} else if (!foundbag && hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGABPOSITIVE.get())) && DonationLogicProcedure.execute("AB+", tRaw)) {
				foundbag = true;
				matchTier = 1;
				chosenBag = new ItemStack(HospitalsModItems.BLOODBAGABPOSITIVE.get()).copy();
			} else if (!foundbag && (hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGONEGATIVE.get())) || hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGOPOSITIVE.get()))
					|| hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGBNEGATIVE.get())) || hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGBPOSITIVE.get()))
					|| hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGANEGATIVE.get())) || hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGAPOSITIVE.get()))
					|| hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGABNEGATIVE.get())) || hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGABPOSITIVE.get())))) {
				foundbag = true;
				matchTier = -1;
				if (hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGONEGATIVE.get()))) {
					chosenBag = new ItemStack(HospitalsModItems.BLOODBAGONEGATIVE.get()).copy();
				} else if (hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGOPOSITIVE.get()))) {
					chosenBag = new ItemStack(HospitalsModItems.BLOODBAGOPOSITIVE.get()).copy();
				} else if (hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGANEGATIVE.get()))) {
					chosenBag = new ItemStack(HospitalsModItems.BLOODBAGANEGATIVE.get()).copy();
				} else if (hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGAPOSITIVE.get()))) {
					chosenBag = new ItemStack(HospitalsModItems.BLOODBAGAPOSITIVE.get()).copy();
				} else if (hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGBNEGATIVE.get()))) {
					chosenBag = new ItemStack(HospitalsModItems.BLOODBAGBNEGATIVE.get()).copy();
				} else if (hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGBPOSITIVE.get()))) {
					chosenBag = new ItemStack(HospitalsModItems.BLOODBAGBPOSITIVE.get()).copy();
				} else if (hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGABNEGATIVE.get()))) {
					chosenBag = new ItemStack(HospitalsModItems.BLOODBAGABNEGATIVE.get()).copy();
				} else if (hasEntityInInventory(entity, new ItemStack(HospitalsModItems.BLOODBAGABPOSITIVE.get()))) {
					chosenBag = new ItemStack(HospitalsModItems.BLOODBAGABPOSITIVE.get()).copy();
				}
			}
			if (foundbag) {
				if (entity instanceof Player _player) {
					ItemStack _stktoremove = chosenBag;
					_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
				}
				if (entity instanceof Player _player) {
					ItemStack _setstack = new ItemStack(HospitalsModItems.BLOODBAGUSED.get()).copy();
					_setstack.setCount(1);
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
				if (matchTier == 2) {
					if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 10 < (entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1)) {
						if (entity instanceof LivingEntity _entity)
							_entity.setHealth((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 10);
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 2400, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 2400, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.SATURATION, 80, 1, false, false));
					} else {
						if (entity instanceof LivingEntity _entity)
							_entity.setHealth(entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1);
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 2400, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 2400, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.SATURATION, 80, 1, false, false));
					}
				} else if (matchTier == 1) {
					if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 4 < (entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1)) {
						if (entity instanceof LivingEntity _entity)
							_entity.setHealth((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 4);
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 1200, 1, false, false));
					} else {
						if (entity instanceof LivingEntity _entity)
							_entity.setHealth(entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1);
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 1200, 1, false, false));
					}
				} else {
					if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) - 2 >= 1) {
						if (entity instanceof LivingEntity _entity)
							_entity.setHealth((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) - 2);
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 1200, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1200, 1, false, false));
					} else {
						if (entity instanceof LivingEntity _entity)
							_entity.setHealth(1);
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1200, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 1200, 1, false, false));
					}
				}
			} else {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("You have No Blood Bags"), true);
			}
			{
				ItemStack _ist = itemstack;
				if (_ist.hurt(1, RandomSource.create(), null)) {
					_ist.shrink(1);
					_ist.setDamageValue(0);
				}
			}
		} else {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("You're Already Full Health"), true);
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player) {
			Inventory inventory = player.getInventory();
			List<NonNullList<ItemStack>> compartments = com.google.common.collect.ImmutableList.of(inventory.items, inventory.armor, inventory.offhand);
			for (List<ItemStack> list : compartments) {
				for (ItemStack itemstack2 : list) {
					if (!itemstack2.isEmpty() && ItemStack.isSameItem(itemstack2, itemstack)) {
						return true;
					}
				}
			}
		}
		return false;
	}
}