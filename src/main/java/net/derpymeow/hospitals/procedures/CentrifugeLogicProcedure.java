package net.derpymeow.hospitals.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;

import net.derpymeow.hospitals.init.HospitalsModMenus;
import net.derpymeow.hospitals.init.HospitalsModItems;

public class CentrifugeLogicProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (getAmountInGUISlot(entity, 2) == 0 && getAmountInGUISlot(entity, 3) == 0) {
			if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof HospitalsModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(0).getItem() : ItemStack.EMPTY)
					.is(ItemTags.create(new ResourceLocation("hospitals:blood_bags")))
					&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof HospitalsModMenus.MenuAccessor _menu4 ? _menu4.getSlots().get(1).getItem() : ItemStack.EMPTY).getItem() == HospitalsModItems.EMPTY_SYRINGE.get()
					&& getAmountInGUISlot(entity, 1) >= 4) {
				if (entity instanceof Player _player && _player.containerMenu instanceof HospitalsModMenus.MenuAccessor _menu) {
					ItemStack _setstack7 = new ItemStack(HospitalsModItems.BLOODBAGEMPTY.get()).copy();
					_setstack7.setCount(1);
					_menu.getSlots().get(2).set(_setstack7);
					ItemStack _setstack9 = BloodBagItemToSyringeItemProcedure
							.execute(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof HospitalsModMenus.MenuAccessor _menu8 ? _menu8.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
					_setstack9.setCount(4);
					_menu.getSlots().get(3).set(_setstack9);
					_menu.getSlots().get(0).remove(1);
					_menu.getSlots().get(1).remove(4);
					_player.containerMenu.broadcastChanges();
				}
			} else if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof HospitalsModMenus.MenuAccessor _menu12 ? _menu12.getSlots().get(0).getItem() : ItemStack.EMPTY)
					.is(ItemTags.create(new ResourceLocation("hospitals:syringes_excluding_mixed")))
					&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof HospitalsModMenus.MenuAccessor _menu14 ? _menu14.getSlots().get(1).getItem() : ItemStack.EMPTY).getItem() == HospitalsModItems.BLOODBAGEMPTY.get()
					&& getAmountInGUISlot(entity, 0) >= 4) {
				if (entity instanceof Player _player && _player.containerMenu instanceof HospitalsModMenus.MenuAccessor _menu) {
					ItemStack _setstack17 = new ItemStack(HospitalsModItems.EMPTY_SYRINGE.get()).copy();
					_setstack17.setCount(4);
					_menu.getSlots().get(2).set(_setstack17);
					ItemStack _setstack19 = SyringeItemToBloodBagItemProcedure
							.execute(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof HospitalsModMenus.MenuAccessor _menu18 ? _menu18.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
					_setstack19.setCount(1);
					_menu.getSlots().get(3).set(_setstack19);
					_menu.getSlots().get(1).remove(1);
					_menu.getSlots().get(0).remove(4);
					_player.containerMenu.broadcastChanges();
				}
			}
		}
	}

	private static int getAmountInGUISlot(Entity entity, int sltid) {
		if (entity instanceof Player player && player.containerMenu instanceof HospitalsModMenus.MenuAccessor menuAccessor) {
			ItemStack stack = menuAccessor.getSlots().get(sltid).getItem();
			if (stack != null)
				return stack.getCount();
		}
		return 0;
	}
}