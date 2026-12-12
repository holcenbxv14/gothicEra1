package com.holcenbxv.arpg;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.math.MathUtils;

public class ItemGenerator {
	private final AffixPool pool = new AffixPool();

	public Item generate(ItemBase itemBase, Rarity rarity) {
		Modifier base = itemBase.rollBase();
		List<Modifier> affixes = new ArrayList<Modifier>();
		affixes.addAll(pool.roll(ModifierType.PREFIX, rarity.getMaxPrefixes(), itemBase.getSlot()));
		affixes.addAll(pool.roll(ModifierType.SUFFIX, rarity.getMaxSuffixes(), itemBase.getSlot()));
		return new Item(itemBase, rarity, base, affixes);
	}
	private static final float[] RARITY_WEIGHTS = { 50f, 30f, 14f, 5f, 1f };

	public Item generateRandom(float itemRarity) {
		ItemBase[] bases = ItemBase.values();
		ItemBase itemBase = bases[MathUtils.random(0, bases.length - 1)];
		return generate(itemBase, rollRarity(itemRarity));
	}

	private Rarity rollRarity(float itemRarity) {
		Rarity[] rarities = Rarity.values();
		float[] weights = new float[RARITY_WEIGHTS.length];
		float total = 0f;
		for (int i = 0; i < weights.length; i++) {
			if (rarities[i] == Rarity.NORMAL) {
				weights[i] = RARITY_WEIGHTS[i];
			} else {
				weights[i] = RARITY_WEIGHTS[i] * itemRarity;
			}
			total += weights[i];
		}
		float r = MathUtils.random(total);
		for (int i = 0; i < weights.length; i++) {
			r -= weights[i];
			if (r < 0) {
				return rarities[i];
			}
		}
		return Rarity.NORMAL;
	}
}
