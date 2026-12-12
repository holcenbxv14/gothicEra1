package com.holcenbxv.arpg;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

public class Projectile {
	private float x, y, dirX, dirY, lifetime = 0f;
	private static final float SPEED = 400f, MAX_LIFETIME = 1.5f;
	public static final float SIZE = 8f;
	private Rectangle hitbox;
	private int damage;
	private boolean hostile;

	public Projectile(float x, float y, float dirX, float dirY, int damage, boolean hostile) {
		this.x = x;
		this.y = y;
		this.dirX = dirX;
		this.dirY = dirY;
		this.hitbox = new Rectangle(x, y, SIZE, SIZE);
		this.damage = damage;
		this.hostile = hostile;
	}

	public int getDamage() {
		return damage;
	}

	public void update(float dt) {
		x += dirX * SPEED * dt;
		y += dirY * SPEED * dt;
		hitbox.setPosition(x, y);
		lifetime += dt;
	}

	public boolean isExpired() {
		if (lifetime >= MAX_LIFETIME) {
			return true;
		}
		return false;
	}

	public Rectangle getHitbox() {
		return hitbox;
	}

	public void draw(ShapeRenderer shapes) {
		if (hostile) {
			shapes.setColor(1f, 0.2f, 0.6f, 1f);
		} else {
			shapes.setColor(1f, 0.9f, 0.2f, 1f);
		}
		shapes.rect(x, y, SIZE, SIZE);
	}

	public void destroy() {
		lifetime = MAX_LIFETIME;
	}

}
