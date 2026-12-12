package com.holcenbxv.arpg;

/**
 * Tipo de pieza de equipo. maxEquipped: cuántas se pueden llevar a la vez.
 * sockets: huecos para gemas (aún sin usar). offensiveOnly: solo admite afijos
 * ofensivos.
 */
public enum ItemSlot {
	WEAPON("Arma", 1, 1, true), OFFHAND("Arma secundaria", 1, 1, false), HEAD("Casco", 1, 1, false),
	BODY("Pecho", 1, 4, false), LEGS("Pantalones", 1, 2, false), FEET("Botas", 1, 1, false),
	BELT("Cinturón", 1, 3, false), RING("Anillo", 2, 0, false), AMULET("Amuleto", 2, 0, false);

	private final String displayName;
	private final int maxEquipped;
	private final int sockets;
	private final boolean offensiveOnly;

	ItemSlot(String displayName, int maxEquipped, int sockets, boolean offensiveOnly) {
		this.displayName = displayName;
		this.maxEquipped = maxEquipped;
		this.sockets = sockets;
		this.offensiveOnly = offensiveOnly;
	}

	public String getDisplayName() {
		return displayName;
	}

	public int getMaxEquipped() {
		return maxEquipped;
	}

	public int getSockets() {
		return sockets;
	}

	public boolean isOffensiveOnly() {
		return offensiveOnly;
	}
}
