package com.holcenbxv.arpg;

public class Stat {
	private final float base;
	private float flat = 0f;
	private float percent = 0f;

	public Stat(float base) {
		this.base = base;
	}

	public void addFlat(float amount) {
		flat += amount;
	}

	public void addPercent(float amount) {
		percent += amount;
	}

	public float getValue() {
		return (base + flat) * (1 + percent);
	}
}
