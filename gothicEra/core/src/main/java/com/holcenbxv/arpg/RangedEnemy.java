package com.holcenbxv.arpg;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class RangedEnemy extends Enemy {
	private static final float PREFERRED_DISTANCE = 300f;
	private static final float RANGED_SPEED = 250f;
	private static final float SHOOT_COOLDOWN = 2.5f;
	private static final float CHARGE_TIME = 0.7f;
	private static final int PROJECTILE_DAMAGE = 8;
	private float cooldownTimer = SHOOT_COOLDOWN;
	private float chargeTimer = 0f;
	private boolean charging = false;
	private float lockedDirX = 0;
	private float lockedDirY = 0;

	public RangedEnemy(float x, float y) {
		super(x, y);
	}

	@Override
	public void update(float dt, float targetX, float targetY) {
		if (charging) {
			chargeTimer -= dt;
			return;
		}
		if (cooldownTimer > 0) {
			cooldownTimer -= dt;
		}
		float dx = targetX - x;
		float dy = targetY - y;
		float len = (float) Math.sqrt(dx * dx + dy * dy);
		if (len > 0) {
			dx = dx / len;
			dy = dy / len;
		}
		if (len > PREFERRED_DISTANCE) {
			x += (dx * RANGED_SPEED * dt);
			y += (dy * RANGED_SPEED * dt);
			hitbox.setPosition(x, y);
		}
		if (cooldownTimer <= 0 && len <= PREFERRED_DISTANCE + 50) {
			charging = true;
			chargeTimer = CHARGE_TIME;
			lockedDirX = dx;
			lockedDirY = dy;
		}
	}

	@Override
	public Projectile tryShoot() {
		if (charging && chargeTimer <= 0) {
			charging = false;
			cooldownTimer = SHOOT_COOLDOWN;
			return new Projectile(x + SIZE / 2 - Projectile.SIZE / 2, y + SIZE / 2 - Projectile.SIZE / 2, lockedDirX,
					lockedDirY, PROJECTILE_DAMAGE, true);
		} else {
			return null;
		}
	}

	@Override
	public void draw(ShapeRenderer shapes) {
		if (charging) {
			shapes.setColor(1f, 1f, 1f, 1f);
		} else {
			shapes.setColor(0.6f, 0.2f, 0.8f, 1f);
		}
		shapes.rect(x, y, SIZE, SIZE);
	}

	@Override
	public int getXpReward() {
		return XP_REWARD + 10;
	}
}
