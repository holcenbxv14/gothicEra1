package com.holcenbxv.arpg;

public class Modifier {
	private final StatType stat;
	private final float value;
	private final boolean percent;
	private final ModifierType type;

	public Modifier(StatType stat, float value, boolean percent, ModifierType type) {
		this.stat = stat;
		this.value = value;
		this.percent = percent;
		this.type = type;
	}

	public ModifierType getType() {
		return type;
	}

	public StatType getStat() {
		return stat;
	}

	public float getValue() {
		return value;
	}

	public boolean isPercent() {
		return percent;
	}

	public void apply(Player player) {
		if (percent) {
			player.addPercent(stat, value);
		} else {
			player.addFlat(stat, value);
		}
	}

	public void remove(Player player) {
		if (percent) {
			player.addPercent(stat, -value);
		} else {
			player.addFlat(stat, -value);
		}
	}
}
