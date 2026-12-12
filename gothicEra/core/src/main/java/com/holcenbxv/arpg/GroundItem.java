package com.holcenbxv.arpg;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class GroundItem {
	private final Item item;
	private final float x;
	private final float y;
	private static final float SIZE = 14f;

	public GroundItem(Item item, float x, float y) {
		this.item = item;
		this.x = x;
		this.y = y;
	}

	public void draw(ShapeRenderer shapes) {
		shapes.setColor(item.getRarity().getR(), item.getRarity().getG(), item.getRarity().getB(), 1f);
		shapes.rect(x - SIZE / 2, y - SIZE / 2, SIZE, SIZE);
	}

	public boolean isInRange(float px, float py, float radius) {
		float dx = x - px;
		float dy = y - py;
		return dx * dx + dy * dy <= radius * radius;
	}

	public Item getItem() {
		return item;
	}
}
