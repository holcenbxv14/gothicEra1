package com.holcenbxv.arpg;

/**
 * Rareza de un objeto. Todos los objetos tienen su stat base (lo define el tipo
 * de objeto); la rareza solo decide cuántos afijos pueden tener.
 */
public enum Rarity {
	NORMAL(0, 0, 0.85f, 0.85f, 0.85f), COMMON(1, 1, 0.35f, 0.75f, 0.35f), MAGIC(2, 2, 0.35f, 0.55f, 1f),
	EPIC(3, 3, 0.65f, 0.35f, 0.9f), LEGENDARY(4, 4, 1f, 0.8f, 0.15f),
	// TODO: sin afijos, con stat base y pasivas propias (se diseña más adelante)
	UNIQUE(0, 0, 1f, 0.35f, 0.2f);

	private final int maxPrefixes;
	private final int maxSuffixes;
	private final float r;
	private final float g;
	private final float b;

	Rarity(int maxPrefixes, int maxSuffixes, float r, float g, float b) {
		this.maxPrefixes = maxPrefixes;
		this.maxSuffixes = maxSuffixes;
		this.r = r;
		this.g = g;
		this.b = b;
	}

	public int getMaxPrefixes() {
		return maxPrefixes;
	}

	public int getMaxSuffixes() {
		return maxSuffixes;
	}

	public int getMaxModifiers() {
		return maxPrefixes + maxSuffixes;
	}

	public float getR() {
		return r;
	}

	public float getG() {
		return g;
	}

	public float getB() {
		return b;
	}
}
