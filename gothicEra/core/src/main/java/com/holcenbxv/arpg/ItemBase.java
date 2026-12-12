package com.holcenbxv.arpg;

import com.badlogic.gdx.math.MathUtils;

/**
 * Tipo concreto de objeto: varias bases por ranura, con más o menos stat base.
 */
public enum ItemBase {
	DAGGER("Daga", ItemSlot.WEAPON, StatType.BONUS_DAMAGE, false, 2f, 4f),
	SWORD("Espada", ItemSlot.WEAPON, StatType.BONUS_DAMAGE, false, 4f, 7f),
	AXE("Hacha", ItemSlot.WEAPON, StatType.BONUS_DAMAGE, false, 7f, 11f),
	SHIELD("Escudo", ItemSlot.OFFHAND, StatType.ARMOR, false, 8f, 14f),
	FOCUS("Foco", ItemSlot.OFFHAND, StatType.MAX_ENERGY_SHIELD, false, 12f, 20f),
	HELMET("Casco", ItemSlot.HEAD, StatType.ARMOR, false, 5f, 10f),
	HOOD("Capucha", ItemSlot.HEAD, StatType.EVASION, false, 6f, 12f),
	PLATE("Coraza", ItemSlot.BODY, StatType.ARMOR, false, 12f, 20f),
	ROBE("Túnica", ItemSlot.BODY, StatType.MAX_ENERGY_SHIELD, false, 15f, 25f),
	VEST("Chaleco", ItemSlot.BODY, StatType.MAX_HEALTH, false, 20f, 40f),
	GREAVES("Grebas", ItemSlot.LEGS, StatType.ARMOR, false, 6f, 12f),
	TROUSERS("Pantalones", ItemSlot.LEGS, StatType.MAX_HEALTH, false, 10f, 25f),
	BOOTS("Botas", ItemSlot.FEET, StatType.MOVE_SPEED, true, 0.05f, 0.1f),
	HEAVY_BOOTS("Botas pesadas", ItemSlot.FEET, StatType.ARMOR, false, 4f, 8f),
	LEATHER_BELT("Cinturón de cuero", ItemSlot.BELT, StatType.MAX_HEALTH, false, 10f, 20f),
	SASH("Faja", ItemSlot.BELT, StatType.HEALTH_REGENERATION, false, 0.3f, 0.8f),
	RING("Anillo", ItemSlot.RING, StatType.CRITICAL_CHANCE, false, 0.01f, 0.03f),
	SIGNET("Sortija", ItemSlot.RING, StatType.MAX_HEALTH, false, 5f, 15f),
	AMULET("Amuleto", ItemSlot.AMULET, StatType.MAX_ENERGY_SHIELD, false, 10f, 20f),
	TALISMAN("Talismán", ItemSlot.AMULET, StatType.BONUS_DAMAGE, false, 2f, 5f);

	private final String displayName;
	private final ItemSlot slot;
	private final StatType baseStat;
	private final boolean basePercent;
	private final float baseMin;
	private final float baseMax;

	ItemBase(String displayName, ItemSlot slot, StatType baseStat, boolean basePercent, float baseMin, float baseMax) {
		this.displayName = displayName;
		this.slot = slot;
		this.baseStat = baseStat;
		this.basePercent = basePercent;
		this.baseMin = baseMin;
		this.baseMax = baseMax;
	}

	public String getDisplayName() {
		return displayName;
	}

	public ItemSlot getSlot() {
		return slot;
	}

	/** Tira el stat base de un objeto de este tipo. */
	public Modifier rollBase() {
		return new Modifier(baseStat, MathUtils.random(baseMin, baseMax), basePercent, ModifierType.BASE);
	}
}