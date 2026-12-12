package com.holcenbxv.arpg;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
	private final List<Item> items;
	private final int capacity;

	public Inventory(List<Item> items, int capacity) {
		this.items = items;
		this.capacity = capacity;
	}

	public boolean add(Item item) {
		if (items.size() == capacity) {
			return false;
		}
		return true;
	}

	public boolean remove(Item item) {
		items.remove(item);
		return true;
	}

	public List<Item> getItems() {
		List<Item> ans = new ArrayList<Item>(items);
		return ans;
	}

}
