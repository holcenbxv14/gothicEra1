package com.holcenbxv.arpg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UpgradePool {
	private final List<Upgrade> all = new ArrayList<Upgrade>();

	public UpgradePool() {
		// Porcentual (true): multiplica la base. Plano (false): suma a la base.
		all.add(new StatUpgrade("+15 vida máxima", StatType.MAX_HEALTH, 15f, false));
		all.add(new StatUpgrade("+10 % daño", StatType.DAMAGE, 0.1f, true));
		all.add(new StatUpgrade("+3 daño base", StatType.BONUS_DAMAGE, 3f, false));
		all.add(new StatUpgrade("+8 % velocidad de ataque", StatType.ATTACK_SPEED, 0.08f, true));
		all.add(new StatUpgrade("+6 % velocidad de movimiento", StatType.MOVE_SPEED, 0.06f, true));
		all.add(new StatUpgrade("+3 % probabilidad de crítico", StatType.CRITICAL_CHANCE, 0.03f, false));
		all.add(new StatUpgrade("+5 % daño crítico", StatType.CRITICAL_DAMAGE, 0.05f, true));
		all.add(new StatUpgrade("+15 % daño de habilidad", StatType.SKILL_DAMAGE, 0.15f, true));
		all.add(new StatUpgrade("+5 % reducción de enfriamiento", StatType.COOLDOWN_REDUCTION, 0.05f, false));
		all.add(new StatUpgrade("+8 armadura", StatType.ARMOR, 8f, false));
		all.add(new StatUpgrade("+8 evasión", StatType.EVASION, 8f, false));
		all.add(new StatUpgrade("+3 % esquiva", StatType.DODGE_CHANCE, 0.03f, false));
		all.add(new StatUpgrade("+3 % bloqueo", StatType.BLOCK_CHANCE, 0.03f, false));
		all.add(new StatUpgrade("+2 % reducción de daño", StatType.DAMAGE_REDUCTION, 0.02f, false));
		all.add(new StatUpgrade("+15 escudo de energía máximo", StatType.MAX_ENERGY_SHIELD, 15f, false));
		all.add(new StatUpgrade("+2 recarga de escudo por segundo", StatType.ENERGY_SHIELD_RECHARGE, 2f, false));
		all.add(new StatUpgrade("+0.5 regeneración de vida por segundo", StatType.HEALTH_REGENERATION, 0.5f, false));
		all.add(new StatUpgrade("+2 % robo de vida", StatType.LIFE_LEECH, 0.02f, false));
		all.add(new StatUpgrade("+10 % efectividad de curación", StatType.HEALING_EFFECTIVENESS, 0.1f, true));
		all.add(new StatUpgrade("+10 % experiencia ganada", StatType.EXPERIENCE_GAIN, 0.1f, true));
	}

	public List<Upgrade> pickRandom(int count) {
		List<Upgrade> all2 = new ArrayList<Upgrade>(all);
		Collections.shuffle(all2);
		return new ArrayList<Upgrade>(all2.subList(0, count));
	}
}
