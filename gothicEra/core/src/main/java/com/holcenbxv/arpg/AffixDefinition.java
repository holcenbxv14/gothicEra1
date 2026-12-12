package com.holcenbxv.arpg;

import com.badlogic.gdx.math.MathUtils;

public class AffixDefinition {
	private String name;
	private ModifierType type;
	private StatType stat;
	private boolean percent;
	private float min;
	private float max;

	public AffixDefinition(String name, ModifierType type, StatType stat, boolean percent, float min, float max) {
		this.name = name;
		this.type = type;
		this.stat = stat;
		this.percent = percent;
		this.min = min;
		this.max = max;
	}

	public String getName() {
		return name;
	}

	public ModifierType getType() {
		return type;
	}

	public Modifier roll() {
		return new Modifier(stat, MathUtils.random(min, max), percent, type);
	}

	public StatType getStat() {
		return stat;
	}
}
