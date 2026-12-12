package com.holcenbxv.arpg;

public enum DamageType {
	PHYSICAL, FIRE, COLD, LIGHTNING, CHAOS;

	public boolean isMagic() {
		return this != PHYSICAL;
	}
}
