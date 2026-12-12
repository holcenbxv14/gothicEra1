package com.holcenbxv.arpg;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Equipment {
	private final Player player;
	private final Map<ItemSlot, List<Item>> equipped = new EnumMap<>(ItemSlot.class);

	public Equipment(Player player) {
		this.player = player;

		for (ItemSlot slot : ItemSlot.values()) {
			equipped.put(slot, new ArrayList<Item>());
		}
	}

	public Item equip(Item item) {
		List<Item> list = equipped.get(item.getSlot());
		Item replaced = null;
		if (item.getSlot().getMaxEquipped() <= list.size()) {
			replaced = list.remove(0);
			replaced.remove(player);
		}
		list.add(item);
		item.apply(player);
		return replaced;
	}

	public Item unequip(ItemSlot slot, int index) {
		List<Item> list = equipped.get(slot);
		Item replaced = null;
		if (index < 0 || index <= list.size()) {
			return replaced;
		} else {
			replaced = list.remove(index);
			replaced.remove(player);
			return replaced;
		}
	}

	public List<Item> getEquipped(ItemSlot slot) {
		return new ArrayList<Item>(equipped.get(slot));
	}
}
