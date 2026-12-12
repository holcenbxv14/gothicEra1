package com.holcenbxv.arpg;

public class StatUpgrade implements Upgrade {
	private final String name;
	private final StatType stat;
	private final float value;
	private final boolean percent;

	public StatUpgrade(String name, StatType stat, float value, boolean percent) {
		this.name = name;
		this.stat = stat;
		this.value = value;
		this.percent = percent;
	}

	public String getName() {
		return name;
	}

	public void apply(Player player) {
		if (percent) {
			player.addPercent(stat, value);
		} else {
			player.addFlat(stat, value);
		}
	}
}
