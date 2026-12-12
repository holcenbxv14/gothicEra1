package com.holcenbxv.arpg;

/**
 * Todas las estadísticas con su valor base. Los porcentajes van en tanto por
 * uno (0.05f = 5 %).
 */
public enum StatType {
	// Atributos
	STRENGTH(0f, "Fuerza", StatCategory.UTILITY), DEXTERITY(0f, "Destreza", StatCategory.UTILITY),
	INTELLIGENCE(0f, "Inteligencia", StatCategory.UTILITY),

	// Ofensivas
	DAMAGE(1f, "Daño", StatCategory.OFFENSIVE), BONUS_DAMAGE(0f, "Daño base", StatCategory.OFFENSIVE),
	ATTACK_SPEED(1f, "Velocidad de ataque", StatCategory.OFFENSIVE),
	CAST_SPEED(1f, "Velocidad de lanzamiento", StatCategory.OFFENSIVE),
	CRITICAL_CHANCE(0.05f, "Probabilidad de crítico", StatCategory.OFFENSIVE),
	CRITICAL_DAMAGE(1.45f, "Daño crítico", StatCategory.OFFENSIVE),
	AREA_DAMAGE(1f, "Daño en área", StatCategory.OFFENSIVE),
	PROJECTILE_SPEED(1f, "Velocidad de proyectiles", StatCategory.OFFENSIVE),
	PROJECTILE_COUNT(1f, "Cantidad de proyectiles", StatCategory.OFFENSIVE),
	ATTACK_RANGE(1f, "Alcance de ataque", StatCategory.OFFENSIVE),
	PENETRATION(0f, "Penetración", StatCategory.OFFENSIVE),
	DAMAGE_OVER_TIME_MULTIPLIER(1f, "Daño con el tiempo", StatCategory.OFFENSIVE),
	DAMAGE_PER_MINION(0f, "Daño por minion activo", StatCategory.OFFENSIVE),
	PHYSICAL_DAMAGE(1f, "Daño físico", StatCategory.OFFENSIVE),
	FIRE_DAMAGE(1f, "Daño de fuego", StatCategory.OFFENSIVE), COLD_DAMAGE(1f, "Daño de frío", StatCategory.OFFENSIVE),
	LIGHTNING_DAMAGE(1f, "Daño de rayo", StatCategory.OFFENSIVE),
	CHAOS_DAMAGE(1f, "Daño de caos", StatCategory.OFFENSIVE),

	// Defensivas
	MAX_HEALTH(100f, "Vida máxima", StatCategory.DEFENSIVE), ARMOR(0f, "Armadura", StatCategory.DEFENSIVE),
	EVASION(0f, "Evasión", StatCategory.DEFENSIVE),
	MAX_ENERGY_SHIELD(0f, "Escudo de energía máximo", StatCategory.DEFENSIVE),
	BLOCK_CHANCE(0f, "Probabilidad de bloqueo", StatCategory.DEFENSIVE),
	DAMAGE_REDUCTION(0f, "Reducción de daño", StatCategory.DEFENSIVE),
	DODGE_CHANCE(0f, "Probabilidad de esquiva", StatCategory.DEFENSIVE), THORNS(0f, "Espinas", StatCategory.DEFENSIVE),

	// Resistencias
	FIRE_RESISTANCE(0f, "Resistencia al fuego", StatCategory.DEFENSIVE),
	COLD_RESISTANCE(0f, "Resistencia al frío", StatCategory.DEFENSIVE),
	LIGHTNING_RESISTANCE(0f, "Resistencia al rayo", StatCategory.DEFENSIVE),
	CHAOS_RESISTANCE(0f, "Resistencia al caos", StatCategory.DEFENSIVE),
	STATUS_EFFECT_RESISTANCE(0f, "Resistencia a estados", StatCategory.DEFENSIVE),

	// Recuperación
	HEALTH_REGENERATION(0f, "Regeneración de vida", StatCategory.DEFENSIVE),
	LIFE_LEECH(0f, "Robo de vida", StatCategory.OFFENSIVE),
	LIFE_RECOUP(0f, "Recuperación de vida", StatCategory.DEFENSIVE),
	ENERGY_SHIELD_RECHARGE(0f, "Recarga de escudo", StatCategory.DEFENSIVE),
	ENERGY_SHIELD_RECHARGE_DELAY(2f, "Retraso de recarga del escudo", StatCategory.DEFENSIVE),
	HEALING_EFFECTIVENESS(1f, "Efectividad de curación", StatCategory.DEFENSIVE),

	// Habilidades y efectos
	COOLDOWN_REDUCTION(0f, "Reducción de enfriamiento", StatCategory.UTILITY),
	SKILL_DAMAGE(1f, "Daño de habilidad", StatCategory.OFFENSIVE),
	SKILL_DURATION(1f, "Duración de habilidad", StatCategory.UTILITY),
	SKILL_AREA(1f, "Área de habilidad", StatCategory.OFFENSIVE),
	SKILL_RANGE(1f, "Alcance de habilidad", StatCategory.UTILITY),
	BUFF_DURATION(1f, "Duración de mejoras", StatCategory.UTILITY),
	AILMENT_CHANCE(0f, "Probabilidad de estados", StatCategory.OFFENSIVE),
	AILMENT_MAGNITUDE(1f, "Potencia de estados", StatCategory.OFFENSIVE),
	AILMENT_DURATION(1f, "Duración de estados", StatCategory.OFFENSIVE),
	AILMENT_RESISTANCE(0f, "Resistencia a efectos", StatCategory.DEFENSIVE),
	STUN_CHANCE(0f, "Probabilidad de aturdir", StatCategory.OFFENSIVE),

	// Progresión y botín
	EXPERIENCE_GAIN(1f, "Experiencia ganada", StatCategory.UTILITY),
	PICKUP_RADIUS(80f, "Radio de recogida", StatCategory.UTILITY), LUCK(0f, "Suerte", StatCategory.UTILITY),
	GOLD_GAIN(1f, "Oro ganado", StatCategory.UTILITY), ITEM_RARITY(1f, "Rareza de objetos", StatCategory.UTILITY),
	DROP_CHANCE(1f, "Probabilidad de botín", StatCategory.UTILITY),

	// Recursos especiales y movimiento
	MAX_SPIRIT(0f, "Espíritu máximo", StatCategory.UTILITY),
	MOVE_SPEED(425f, "Velocidad de movimiento", StatCategory.UTILITY);

	private final float base;
	private final String displayName;
	private final StatCategory category;

	StatType(float base, String displayName, StatCategory category) {
		this.base = base;
		this.displayName = displayName;
		this.category = category;
	}

	public float getBase() {
		return base;
	}

	public String getDisplayName() {
		return displayName;
	}

	public StatCategory getCategory() {
		return category;
	}
}