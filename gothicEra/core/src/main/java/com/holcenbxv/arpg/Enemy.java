package com.holcenbxv.arpg;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

public class Enemy {
	protected float x;
	protected float y;
	private static final float SPEED = 400f;
	protected static final float SIZE = 28f;
	protected Rectangle hitbox;
	private static final int MAX_HEALTH = 50;
	private int health = MAX_HEALTH;

	protected final int XP_REWARD = 10;

	public Enemy(float x, float y) {
		this.x = x;
		this.y = y;
		this.hitbox = new Rectangle(x, y, SIZE, SIZE);
	}

	public Rectangle getHitbox() {
		return hitbox;
	}

	public void update(float dt, float targetX, float targetY) {
		float dx = targetX - x;
		float dy = targetY - y;
		float len = (float) Math.sqrt(dx * dx + dy * dy);
		if (len > (SPEED * dt)) {
			dx = dx / len;
			dy = dy / len;
			x += (dx * SPEED * dt);
			y += (dy * SPEED * dt);
			hitbox.setPosition(x, y);
		}
	}

	public void draw(ShapeRenderer shapes) {
		shapes.setColor(0.8f, 0.1f, 0.1f, 1f);
		shapes.rect(x, y, SIZE, SIZE);
	}

	public void takeDamage(int amount) {
		health -= amount;
	}

	public boolean isDead() {
		return health <= 0;
	}

	public Projectile tryShoot() {
		return null;
	}

	public int getXpReward() {
		return XP_REWARD;
	}

	public float getCenterX() {
		return this.x + SIZE / 2;
	}

	public float getCenterY() {
		return this.y + SIZE / 2;
	}

}
