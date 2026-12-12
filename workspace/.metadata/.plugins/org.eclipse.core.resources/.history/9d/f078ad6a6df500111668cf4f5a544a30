package com.holcenbxv.arpg;

/** Todas las estadísticas con su valor base. Los porcentajes van en tanto por uno (0.05f = 5 %). */
public enum StatType {
	// Atributos
	STRENGTH(0f), DEXTERITY(0f), INTELLIGENCE(0f),

	// Ofensivas
	DAMAGE(1f), BONUS_DAMAGE(0f), ATTACK_SPEED(1f), CAST_SPEED(1f), CRITICAL_CHANCE(0.05f), CRITICAL_DAMAGE(1.45f),
	AREA_DAMAGE(1f), PROJECTILE_SPEED(1f), PROJECTILE_COUNT(1f), ATTACK_RANGE(1f), PENETRATION(0f),
	DAMAGE_OVER_TIME_MULTIPLIER(1f),

	// Defensivas
	MAX_HEALTH(100f), ARMOR(0f), EVASION(0f), MAX_ENERGY_SHIELD(0f), BLOCK_CHANCE(0f), DAMAGE_REDUCTION(0f),
	DODGE_CHANCE(0f), THORNS(0f),

	// Resistencias
	FIRE_RESISTANCE(0f), COLD_RESISTANCE(0f), LIGHTNING_RESISTANCE(0f), CHAOS_RESISTANCE(0f),
	STATUS_EFFECT_RESISTANCE(0f),

	// Recuperación
	HEALTH_REGENERATION(0f), LIFE_LEECH(0f), LIFE_RECOUP(0f), ENERGY_SHIELD_RECHARGE(0f),
	ENERGY_SHIELD_RECHARGE_DELAY(2f), HEALING_EFFECTIVENESS(1f),

	// Habilidades y efectos
	COOLDOWN_REDUCTION(0f), SKILL_DAMAGE(1f), SKILL_DURATION(1f), SKILL_AREA(1f), SKILL_RANGE(1f), BUFF_DURATION(1f),
	AILMENT_CHANCE(0f), AILMENT_MAGNITUDE(1f), AILMENT_DURATION(1f), AILMENT_RESISTANCE(0f), STUN_CHANCE(0f),

	// Progresión y botín
	EXPERIENCE_GAIN(1f), PICKUP_RADIUS(80f), LUCK(0f), GOLD_GAIN(1f), ITEM_RARITY(1f), DROP_CHANCE(1f),

	// Recursos especiales
	MAX_SPIRIT(0f),

	// Movimiento
	MOVE_SPEED(425f);

	private final float base;

	StatType(float base) {
		this.base = base;
	}

	public float getBase() {
		return base;
	}
}