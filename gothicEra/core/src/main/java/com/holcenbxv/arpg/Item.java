package com.holcenbxv.arpg;

import java.util.List;

public class Item {
	private final ItemBase itemBase;
	private final Rarity rarity;
	private final Modifier base;
	private final List<Modifier> affixes;

	public Item(ItemBase itemBase, Rarity rarity, Modifier base, List<Modifier> affixes) {
		this.itemBase = itemBase;
		this.rarity = rarity;
		this.base = base;
		this.affixes = affixes;
	}

	public ItemBase getItemBase() {
		return itemBase;
	}

	public Rarity getRarity() {
		return rarity;
	}

	public Modifier getBase() {
		return base;
	}

	public List<Modifier> getAffixes() {
		return affixes;
	}

	public ItemSlot getSlot() {
		return itemBase.getSlot();
	}

	public int getSockets() {
		return itemBase.getSlot().getSockets();
	}

	public void apply(Player player) {
		base.apply(player);
		for (Modifier modifier : affixes) {
			modifier.apply(player);
		}
	}

	public void remove(Player player) {
		base.remove(player);
		for (Modifier modifier : affixes) {
			modifier.remove(player);
		}
	}

	public String getName() {
		return itemBase.getDisplayName();
	}
}
