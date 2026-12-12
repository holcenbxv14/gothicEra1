package com.holcenbxv.arpg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AffixPool {
	private final List<AffixDefinition> prefixes = new ArrayList<AffixDefinition>();
	private final List<AffixDefinition> suffixes = new ArrayList<AffixDefinition>();

	public AffixPool() {
		// El nombre del afijo es el de su estadística. Porcentual (true) multiplica;
		// plano (false) suma.
		prefixes.add(new AffixDefinition(StatType.MAX_HEALTH.getDisplayName(), ModifierType.PREFIX, StatType.MAX_HEALTH,
				false, 10f, 30f));
		prefixes.add(new AffixDefinition(StatType.MAX_HEALTH.getDisplayName(), ModifierType.PREFIX, StatType.MAX_HEALTH,
				true, 0.04f, 0.1f));
		prefixes.add(new AffixDefinition(StatType.MAX_ENERGY_SHIELD.getDisplayName(), ModifierType.PREFIX,
				StatType.MAX_ENERGY_SHIELD, false, 10f, 25f));
		prefixes.add(new AffixDefinition(StatType.MAX_ENERGY_SHIELD.getDisplayName(), ModifierType.PREFIX,
				StatType.MAX_ENERGY_SHIELD, true, 0.05f, 0.15f));
		prefixes.add(new AffixDefinition(StatType.EVASION.getDisplayName(), ModifierType.PREFIX, StatType.EVASION,
				false, 5f, 15f));
		prefixes.add(new AffixDefinition(StatType.EVASION.getDisplayName(), ModifierType.PREFIX, StatType.EVASION, true,
				0.05f, 0.15f));
		prefixes.add(new AffixDefinition(StatType.ARMOR.getDisplayName(), ModifierType.PREFIX, StatType.ARMOR, false,
				5f, 15f));
		prefixes.add(new AffixDefinition(StatType.BONUS_DAMAGE.getDisplayName(), ModifierType.PREFIX,
				StatType.BONUS_DAMAGE, false, 2f, 6f));
		prefixes.add(new AffixDefinition(StatType.DAMAGE.getDisplayName(), ModifierType.PREFIX, StatType.DAMAGE, true,
				0.05f, 0.15f));
		prefixes.add(new AffixDefinition(StatType.SKILL_DAMAGE.getDisplayName(), ModifierType.PREFIX,
				StatType.SKILL_DAMAGE, true, 0.08f, 0.2f));
		prefixes.add(new AffixDefinition(StatType.DAMAGE_PER_MINION.getDisplayName(), ModifierType.PREFIX,
				StatType.DAMAGE_PER_MINION, false, 0.01f, 0.03f));
		prefixes.add(new AffixDefinition(StatType.PHYSICAL_DAMAGE.getDisplayName(), ModifierType.PREFIX,
				StatType.PHYSICAL_DAMAGE, true, 0.05f, 0.15f));
		prefixes.add(new AffixDefinition(StatType.FIRE_DAMAGE.getDisplayName(), ModifierType.PREFIX,
				StatType.FIRE_DAMAGE, true, 0.05f, 0.15f));
		prefixes.add(new AffixDefinition(StatType.COLD_DAMAGE.getDisplayName(), ModifierType.PREFIX,
				StatType.COLD_DAMAGE, true, 0.05f, 0.15f));
		prefixes.add(new AffixDefinition(StatType.LIGHTNING_DAMAGE.getDisplayName(), ModifierType.PREFIX,
				StatType.LIGHTNING_DAMAGE, true, 0.05f, 0.15f));
		prefixes.add(new AffixDefinition(StatType.CHAOS_DAMAGE.getDisplayName(), ModifierType.PREFIX,
				StatType.CHAOS_DAMAGE, true, 0.05f, 0.15f));

		suffixes.add(new AffixDefinition(StatType.ATTACK_SPEED.getDisplayName(), ModifierType.SUFFIX,
				StatType.ATTACK_SPEED, true, 0.04f, 0.12f));
		suffixes.add(new AffixDefinition(StatType.CRITICAL_CHANCE.getDisplayName(), ModifierType.SUFFIX,
				StatType.CRITICAL_CHANCE, false, 0.02f, 0.06f));
		suffixes.add(new AffixDefinition(StatType.CRITICAL_DAMAGE.getDisplayName(), ModifierType.SUFFIX,
				StatType.CRITICAL_DAMAGE, true, 0.03f, 0.1f));
		suffixes.add(new AffixDefinition(StatType.LIFE_LEECH.getDisplayName(), ModifierType.SUFFIX, StatType.LIFE_LEECH,
				false, 0.01f, 0.03f));
		suffixes.add(new AffixDefinition(StatType.MOVE_SPEED.getDisplayName(), ModifierType.SUFFIX, StatType.MOVE_SPEED,
				true, 0.03f, 0.08f));
		suffixes.add(new AffixDefinition(StatType.DODGE_CHANCE.getDisplayName(), ModifierType.SUFFIX,
				StatType.DODGE_CHANCE, false, 0.02f, 0.05f));
		suffixes.add(new AffixDefinition(StatType.BLOCK_CHANCE.getDisplayName(), ModifierType.SUFFIX,
				StatType.BLOCK_CHANCE, false, 0.02f, 0.05f));
		suffixes.add(new AffixDefinition(StatType.DAMAGE_REDUCTION.getDisplayName(), ModifierType.SUFFIX,
				StatType.DAMAGE_REDUCTION, false, 0.01f, 0.03f));
		suffixes.add(new AffixDefinition(StatType.HEALTH_REGENERATION.getDisplayName(), ModifierType.SUFFIX,
				StatType.HEALTH_REGENERATION, false, 0.3f, 1f));
		suffixes.add(new AffixDefinition(StatType.EXPERIENCE_GAIN.getDisplayName(), ModifierType.SUFFIX,
				StatType.EXPERIENCE_GAIN, true, 0.05f, 0.15f));
		suffixes.add(new AffixDefinition(StatType.COOLDOWN_REDUCTION.getDisplayName(), ModifierType.SUFFIX,
				StatType.COOLDOWN_REDUCTION, false, 0.03f, 0.08f));
		suffixes.add(new AffixDefinition(StatType.ENERGY_SHIELD_RECHARGE.getDisplayName(), ModifierType.SUFFIX,
				StatType.ENERGY_SHIELD_RECHARGE, false, 1f, 3f));
		suffixes.add(new AffixDefinition(StatType.HEALING_EFFECTIVENESS.getDisplayName(), ModifierType.SUFFIX,
				StatType.HEALING_EFFECTIVENESS, true, 0.05f, 0.15f));
	}

	/**
	 * Devuelve count afijos distintos del tipo indicado (PREFIX o SUFFIX), ya
	 * tirados. Si slot.isOffensiveOnly(), solo vale una estadística con categoría
	 * OFFENSIVE.
	 */
	public List<Modifier> roll(ModifierType type, int count, ItemSlot slot) {
		List<AffixDefinition> l1;
		if (type.equals(ModifierType.PREFIX)) {
			l1 = prefixes;
		} else if (type.equals(ModifierType.SUFFIX)) {
			l1 = suffixes;
		} else {
			l1 = new ArrayList<AffixDefinition>();
		}
		List<AffixDefinition> copia = new ArrayList<AffixDefinition>();
		for (AffixDefinition affixDefinition : l1) {
			if (!slot.isOffensiveOnly() || affixDefinition.getStat().getCategory().equals(StatCategory.OFFENSIVE)) {
				copia.add(affixDefinition);
			}
		}
		Collections.shuffle(copia);
		int n = Math.min(count, copia.size());
		List<Modifier> ans = new ArrayList<Modifier>();
		for (int i = 0; i < n; i++) {
			ans.add(copia.get(i).roll());
		}
		return ans;
	}
}