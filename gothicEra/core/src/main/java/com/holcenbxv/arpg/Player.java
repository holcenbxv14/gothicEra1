package com.holcenbxv.arpg;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

public class Player {
	public static final float SIZE = 32f;
	private static final float INVULN_TIME = 1f;
	private static final float DASH_SPEED = 600f;
	private static final float DASH_DURATION = 0.2f;
	private static final float DASH_COOLDOWN = 1f;
	private static final float ARMOR_CONSTANT = 100f;
	private static final float EVASION_CONSTANT = 100f;
	private static final float SHIELD_MAGIC_BONUS = 1.5f;
	private static final float LUCK_TO_DROP_CHANCE = 0.1f;

	private float x;
	private float y;
	private final Map<StatType, Stat> stats = new EnumMap<>(StatType.class);

	private int health;
	private int energyShield = 0;
	private int spirit = 0;
	private float healPool = 0f;
	private float shieldPool = 0f;
	private float shieldDelayTimer = 0f;
	private float damageTimer = 0f;
	private float dashTimer = 0f;
	private float dashCooldownTimer = 0f;
	private float dashDirX = 0f, dashDirY = 0f;
	private Rectangle hitbox;
	private int level = 1;
	private int exp = 0;

	public Player(float x, float y) {
		for (StatType type : StatType.values()) {
			stats.put(type, new Stat(type.getBase()));

		}
		this.health = getMaxHealth();
		this.energyShield = getMaxEnergyShield();
		this.x = x;
		this.y = y;
		this.hitbox = new Rectangle(x, y, SIZE, SIZE);
	}

	private float getStat(StatType type) {
		return stats.get(type).getValue();
	}

	public void addFlat(StatType type, float amount) {
		int oldHealth = getMaxHealth();
		int oldShield = getMaxEnergyShield();
		stats.get(type).addFlat(amount);
		health += getMaxHealth() - oldHealth;
		energyShield += getMaxEnergyShield() - oldShield;
	}

	public void addPercent(StatType type, float amount) {
		int oldHealth = getMaxHealth();
		int oldShield = getMaxEnergyShield();
		stats.get(type).addPercent(amount);
		health += getMaxHealth() - oldHealth;
		energyShield += getMaxEnergyShield() - oldShield;
	}

	// ---------- Cálculos ----------

	public int scaleDamage(int baseDamage) {
		return Math.round((baseDamage + getBonusDamage()) * getDamage());
	}

	/** Daño de un ataque básico, con posible crítico. */
	public int rollDamage(int baseDamage) {
		return applyCritical(scaleDamage(baseDamage));
	}

	/** Daño de una habilidad, con posible crítico. */
	public int rollSkillDamage(int baseDamage) {
		return applyCritical(scaleDamage(baseDamage) * getSkillDamage());
	}

	private int applyCritical(float damage) {
		if (MathUtils.randomBoolean(getCriticalChance())) {
			damage *= getCriticalDamage();
		}
		return Math.round(damage);
	}

	public float applyCooldown(float baseCooldown) {
		return baseCooldown * Math.max(0f, 1f - getCooldownReduction());
	}

	public float getItemRarity() {
		return getStat(StatType.ITEM_RARITY) + getLuck();
	}

	public float getDropChance() {
		return getStat(StatType.DROP_CHANCE) + getLuck() * LUCK_TO_DROP_CHANCE;
	}

	public float getResistance(DamageType type) {
		switch (type) {
		case FIRE:
			return getFireResistance();
		case COLD:
			return getColdResistance();
		case LIGHTNING:
			return getLightningResistance();
		case CHAOS:
			return getChaosResistance();
		default:
			return 0f;
		}
	}

	// ---------- Recuperación ----------

	public void heal(float amount) {
		healPool += amount * getHealingEffectiveness();
		int whole = (int) healPool;
		healPool -= whole;
		health = Math.min(getMaxHealth(), health + whole);
	}

	public void leech(int damageDealt) {
		heal(damageDealt * getLifeLeech());
	}

	private void recover(float dt) {
		heal(getHealthRegeneration() * dt);
		if (shieldDelayTimer > 0) {
			shieldDelayTimer -= dt;
			return;
		}
		shieldPool += getEnergyShieldRecharge() * dt;
		int whole = (int) shieldPool;
		shieldPool -= whole;
		energyShield = Math.min(getMaxEnergyShield(), energyShield + whole);
	}

	// ---------- Getters ----------

	public float getStrength() {
		return getStat(StatType.STRENGTH);
	}

	public float getDexterity() {
		return getStat(StatType.DEXTERITY);
	}

	public float getIntelligence() {
		return getStat(StatType.INTELLIGENCE);
	}

	public float getDamage() {
		return getStat(StatType.DAMAGE);
	}

	public float getBonusDamage() {
		return getStat(StatType.BONUS_DAMAGE);
	}

	public float getAttackSpeed() {
		return getStat(StatType.ATTACK_SPEED);
	}

	public float getCastSpeed() {
		return getStat(StatType.CAST_SPEED);
	}

	public float getCriticalChance() {
		return getStat(StatType.CRITICAL_CHANCE);
	}

	public float getCriticalDamage() {
		return getStat(StatType.CRITICAL_DAMAGE);
	}

	public float getAreaDamage() {
		return getStat(StatType.AREA_DAMAGE);
	}

	public float getProjectileSpeed() {
		return getStat(StatType.PROJECTILE_SPEED);
	}

	public int getProjectileCount() {
		return Math.round(getStat(StatType.PROJECTILE_COUNT));
	}

	public float getAttackRange() {
		return getStat(StatType.ATTACK_RANGE);
	}

	public float getPenetration() {
		return getStat(StatType.PENETRATION);
	}

	public float getDamageOverTimeMultiplier() {
		return getStat(StatType.DAMAGE_OVER_TIME_MULTIPLIER);
	}

	public int getMaxHealth() {
		return Math.round(getStat(StatType.MAX_HEALTH));
	}

	public float getArmor() {
		return getStat(StatType.ARMOR);
	}

	public float getEvasion() {
		return getStat(StatType.EVASION);
	}

	public int getMaxEnergyShield() {
		return Math.round(getStat(StatType.MAX_ENERGY_SHIELD));
	}

	public float getBlockChance() {
		return getStat(StatType.BLOCK_CHANCE);
	}

	public float getDamageReduction() {
		return getStat(StatType.DAMAGE_REDUCTION);
	}

	public float getDodgeChance() {
		return getStat(StatType.DODGE_CHANCE);
	}

	public float getThorns() {
		return getStat(StatType.THORNS);
	}

	public float getFireResistance() {
		return getStat(StatType.FIRE_RESISTANCE);
	}

	public float getColdResistance() {
		return getStat(StatType.COLD_RESISTANCE);
	}

	public float getLightningResistance() {
		return getStat(StatType.LIGHTNING_RESISTANCE);
	}

	public float getChaosResistance() {
		return getStat(StatType.CHAOS_RESISTANCE);
	}

	public float getStatusEffectResistance() {
		return getStat(StatType.STATUS_EFFECT_RESISTANCE);
	}

	public float getHealthRegeneration() {
		return getStat(StatType.HEALTH_REGENERATION);
	}

	public float getLifeLeech() {
		return getStat(StatType.LIFE_LEECH);
	}

	public float getLifeRecoup() {
		return getStat(StatType.LIFE_RECOUP);
	}

	public float getEnergyShieldRecharge() {
		return getStat(StatType.ENERGY_SHIELD_RECHARGE);
	}

	public float getEnergyShieldRechargeDelay() {
		return getStat(StatType.ENERGY_SHIELD_RECHARGE_DELAY);
	}

	public float getHealingEffectiveness() {
		return getStat(StatType.HEALING_EFFECTIVENESS);
	}

	public float getCooldownReduction() {
		return getStat(StatType.COOLDOWN_REDUCTION);
	}

	public float getSkillDamage() {
		return getStat(StatType.SKILL_DAMAGE);
	}

	public float getSkillDuration() {
		return getStat(StatType.SKILL_DURATION);
	}

	public float getSkillArea() {
		return getStat(StatType.SKILL_AREA);
	}

	public float getSkillRange() {
		return getStat(StatType.SKILL_RANGE);
	}

	public float getBuffDuration() {
		return getStat(StatType.BUFF_DURATION);
	}

	public float getAilmentChance() {
		return getStat(StatType.AILMENT_CHANCE);
	}

	public float getAilmentMagnitude() {
		return getStat(StatType.AILMENT_MAGNITUDE);
	}

	public float getAilmentDuration() {
		return getStat(StatType.AILMENT_DURATION);
	}

	public float getAilmentResistance() {
		return getStat(StatType.AILMENT_RESISTANCE);
	}

	public float getStunChance() {
		return getStat(StatType.STUN_CHANCE);
	}

	public float getExperienceGain() {
		return getStat(StatType.EXPERIENCE_GAIN);
	}

	public float getPickupRadius() {
		return getStat(StatType.PICKUP_RADIUS);
	}

	public float getLuck() {
		return getStat(StatType.LUCK);
	}

	public float getGoldGain() {
		return getStat(StatType.GOLD_GAIN);
	}

	public int getMaxSpirit() {
		return Math.round(getStat(StatType.MAX_SPIRIT));
	}

	public float getMoveSpeed() {
		return getStat(StatType.MOVE_SPEED);
	}

	public int getEnergyShield() {
		return energyShield;
	}

	public int getSpirit() {
		return spirit;
	}

	public void update(float dt, List<Rectangle> walls) {
		if (dashTimer > 0) {
			dashTimer -= dt;
		}
		if (dashCooldownTimer > 0) {
			dashCooldownTimer -= dt;
		}
		if (damageTimer > 0) {
			damageTimer -= dt;
		}
		recover(dt);
		move(dt, walls);
	}

	private void move(float dt, List<Rectangle> walls) {
		float dx = 0;
		float dy = 0;
		if (Gdx.input.isKeyPressed(Input.Keys.W)) {
			dy++;
		}
		if (Gdx.input.isKeyPressed(Input.Keys.S)) {
			dy--;
		}
		if (Gdx.input.isKeyPressed(Input.Keys.D)) {
			dx++;
		}
		if (Gdx.input.isKeyPressed(Input.Keys.A)) {
			dx--;
		}
		float len = (float) Math.sqrt(dx * dx + dy * dy);
		if (len <= 0 && dashTimer <= 0) {
			return;
		}
		if (len > 0) {
			dx = dx / len;
			dy = dy / len;
		}
		if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && dashCooldownTimer <= 0 && dashTimer <= 0 && len > 0) {
			dashDirX = dx;
			dashDirY = dy;
			dashTimer = DASH_DURATION;
			dashCooldownTimer = applyCooldown(DASH_COOLDOWN);
		}
		float moveX = dx;
		float moveY = dy;
		float moveSpeed = getStat(StatType.MOVE_SPEED);
		if (dashTimer > 0) {
			moveX = dashDirX;
			moveY = dashDirY;
			moveSpeed += DASH_SPEED;
		}
		float oldX = x;
		float oldY = y;
		x += moveX * moveSpeed * dt;
		hitbox.setPosition(x, y);
		if (collidesWithWalls(walls)) {
			x = oldX;
			hitbox.setPosition(x, y);
		}
		y += moveY * moveSpeed * dt;
		hitbox.setPosition(x, y);
		if (collidesWithWalls(walls)) {
			y = oldY;
			hitbox.setPosition(x, y);
		}
	}

	private boolean collidesWithWalls(List<Rectangle> walls) {
		for (Rectangle wall : walls) {
			if (hitbox.overlaps(wall)) {
				return true;
			}
		}
		return false;
	}

	/** Devuelve true si el golpe ha llegado (aunque se esquive o se bloquee). */
	public boolean takeDamage(int amount, DamageType type) {
		if (damageTimer > 0 || dashTimer > 0) {
			return false;
		}
		damageTimer = INVULN_TIME;
		float evasion = Math.max(0f, getEvasion());
		if (MathUtils.randomBoolean(getDodgeChance()) || MathUtils.randomBoolean(evasion / (evasion + EVASION_CONSTANT))
				|| MathUtils.randomBoolean(getBlockChance())) {
			return true;
		}
		float damage = amount;
		if (type.isMagic()) {
			damage *= Math.max(0f, 1f - getResistance(type));
		} else {
			float armor = Math.max(0f, getArmor());
			damage *= 1f - armor / (armor + ARMOR_CONSTANT);
		}
		damage *= Math.max(0f, 1f - getDamageReduction());
		shieldDelayTimer = getEnergyShieldRechargeDelay();
		if (energyShield > 0) {
			float factor = type.isMagic() ? SHIELD_MAGIC_BONUS : 1f;
			float capacity = energyShield * factor;
			if (damage <= capacity) {
				energyShield -= Math.round(damage / factor);
				return true;
			}
			damage -= capacity;
			energyShield = 0;
		}
		health -= Math.round(damage);
		return true;
	}

	public boolean isDead() {
		return health <= 0;
	}

	public void draw(ShapeRenderer shapes) {
		if (dashTimer > 0) {
			shapes.setColor(1f, 0.85f, 0.5f, 1f);
		} else {
			shapes.setColor(1f, 0.5f, 0f, 1f);
		}
		shapes.rect(x, y, SIZE, SIZE);
	}

	public float getX() {
		return x;
	}

	public float getY() {
		return y;
	}

	public float getCenterX() {
		return x + SIZE / 2;
	}

	public float getCenterY() {
		return y + SIZE / 2;
	}

	public int getHealth() {
		return health;
	}

	public Rectangle getHitbox() {
		return hitbox;
	}

	public int getExperienceToNext() {
		return 50 * level;
	}

	public int getLevel() {
		return level;
	}

	public int getExp() {
		return exp;
	}

	public boolean addExperience(int amount) {
		boolean ans = false;
		exp += Math.round(amount * getStat(StatType.EXPERIENCE_GAIN));
		while (exp >= getExperienceToNext()) {
			exp -= getExperienceToNext();
			level++;
			ans = true;
		}
		return ans;
	}
}