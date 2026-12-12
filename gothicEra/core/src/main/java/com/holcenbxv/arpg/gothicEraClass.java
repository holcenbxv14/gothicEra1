package com.holcenbxv.arpg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.Align;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all
 * platforms.
 */
public class gothicEraClass extends ApplicationAdapter {
	private static final int ENEMY_DAMAGE = 10;
	private static final float SHOOT_COOLDOWN = 0.3f;
	private static final int PROJECTILE_DAMAGE = 25;
	private static final float SPAWN_INTERVAL = 0.95f;
	private static final int MAX_ENEMIES = 100;
	private static final float SPAWN_DISTANCE = 700f;
	private static final float SKILL_COOLDOWN = 5f;
	private static final int SKILL_PROJECTILES = 12;
	private static final int SKILL_DAMAGE = 15;
	private static final float DROP_CHANCE = 0.15f;
	private static final int INVENTORY_CAPACITY = 20;
	private static final float PICKUP_RANGE = 40f;
	private static final float INV_PANEL_RATIO = 0.33f;
	private static final float INV_PAD = 12f;
	private static final float INV_GAP = 6f;
	private static final float INV_TITLE_H = 28f;
	private static final float EQUIP_CELL_H = 44f;
	private static final int EQUIP_COLUMNS = 3;
	private static final int INV_COLUMNS = 5;
	private static final float INV_FONT_SCALE = 0.75f;
	private final List<Rectangle> invRects = new ArrayList<Rectangle>();
	private float invGridTop;

	private ShapeRenderer shapes;
	private OrthographicCamera camera;
	private Player player;
	private List<Rectangle> walls;
	private List<Enemy> enemies;
	private List<Projectile> projectiles;
	private List<Projectile> enemyProjectiles;
	private float shootTimer = 0f;
	private float spawnTimer = 0f;
	private float skillTimer = 0f;
	private UpgradePool upgradePool;
	private SpriteBatch batch;
	private BitmapFont font;
	private OrthographicCamera uiCamera;
	private boolean choosingUpgrade;
	private List<Upgrade> options;
	private Equipment equipment;
	private List<GroundItem> groundItems;
	private ItemGenerator itemGenerator;
	private Inventory inventory;
	private boolean showInventory = false;

	@Override
	public void create() {
		walls = new ArrayList<Rectangle>();
		walls.add(new Rectangle(45, 45, 90, 485));
		walls.add(new Rectangle(150, 30, 50, 485));
		walls.add(new Rectangle(1200, 90, 800, 700));
		walls.add(new Rectangle(20, 400, 9, 89));
		enemies = new ArrayList<Enemy>();
		projectiles = new ArrayList<Projectile>();
		enemyProjectiles = new ArrayList<Projectile>();
		upgradePool = new UpgradePool();
		itemGenerator = new ItemGenerator();
		groundItems = new ArrayList<GroundItem>();
		batch = new SpriteBatch();
		font = new BitmapFont();
		shapes = new ShapeRenderer();
		camera = new OrthographicCamera();
		camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		uiCamera = new OrthographicCamera();
		uiCamera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		restart();
		buildInvRects();
	}

	@Override
	public void render() {
		float dt = Gdx.graphics.getDeltaTime();
		update(dt);
		draw();
	}

	@Override
	public void dispose() {
		shapes.dispose();
		batch.dispose();
		font.dispose();
	}

	private void update(float dt) {
		if (choosingUpgrade) {
			if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)) {
				options.get(0).apply(player);
				choosingUpgrade = false;
				options = null;
			} else if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)) {
				options.get(1).apply(player);
				choosingUpgrade = false;
				options = null;
			} else if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_3)) {
				options.get(2).apply(player);
				choosingUpgrade = false;
				options = null;
			}
			return;
		}

		if (skillTimer > 0) {
			skillTimer -= dt;
		}
		if (Gdx.input.isKeyJustPressed(Input.Keys.E) && skillTimer <= 0) {
			useSkill();
		}
		player.update(dt, walls);
		if (spawnTimer > 0) {
			spawnTimer -= dt;
		}
		if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)) {
			Iterator<GroundItem> it = groundItems.iterator();
			while (it.hasNext()) {
				GroundItem groundItem = it.next();
				if (groundItem.isInRange(player.getCenterX(), player.getCenterY(), PICKUP_RANGE)
						&& inventory.add(groundItem.getItem())) {
					it.remove();
					break;
				}
			}
		}
		if (Gdx.input.isKeyJustPressed(Input.Keys.G)) {
			if (!inventory.getItems().isEmpty()) {
				Item item = inventory.getItems().get(0);
				inventory.remove(item);
				Item replaced = equipment.equip(item);
				if (replaced != null) {
					inventory.add(replaced);
				}
			}
		}
		if (Gdx.input.isKeyJustPressed(Input.Keys.I)) {
			showInventory = !showInventory;
		}
		if (showInventory) {
			if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
				float mx = Gdx.input.getX();
				float my = Gdx.graphics.getHeight() - Gdx.input.getY();
				for (int i = 0; i < invRects.size(); i++) {
					if (invRects.get(i).contains(mx, my) && i < inventory.getItems().size()) {
						Item item = inventory.getItems().get(0);
						inventory.remove(item);
						Item replaced = equipment.equip(item);
						if (replaced != null) {
							inventory.add(replaced);
							break;
						}
					}
				}
			}
		}
		if (spawnTimer <= 0 && enemies.size() < MAX_ENEMIES) {
			spawnEnemy();
			spawnTimer = SPAWN_INTERVAL;
		}
		for (Enemy enemy : enemies) {
			if (player.getHitbox().overlaps(enemy.getHitbox())) {
				player.takeDamage(ENEMY_DAMAGE, DamageType.PHYSICAL);
			}
		}
		for (Projectile eProjectile : enemyProjectiles) {
			eProjectile.update(dt);
			if (eProjectile.getHitbox().overlaps(player.getHitbox())
					&& player.takeDamage(eProjectile.getDamage(), DamageType.PHYSICAL)) {
				eProjectile.destroy();
			}
		}
		enemyProjectiles.removeIf(eProjectile -> eProjectile.isExpired());
		if (player.isDead()) {
			restart();
			return;
		}
		for (Enemy enemy : enemies) {
			enemy.update(dt, player.getX(), player.getY());
			Projectile p = enemy.tryShoot();
			if (p != null) {
				enemyProjectiles.add(p);
			}
		}
		camera.position.set(player.getCenterX(), player.getCenterY(), 0);
		camera.update();
		if (shootTimer > 0) {
			shootTimer -= dt;
		}
		if (Gdx.input.isButtonPressed(Input.Buttons.LEFT) && shootTimer <= 0 && !showInventory
				&& (Gdx.input.getX() < Gdx.graphics.getWidth() * INV_PANEL_RATIO)) {
			Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
			camera.unproject(mouse);
			float dirX = mouse.x - player.getCenterX();
			float dirY = mouse.y - player.getCenterY();
			float len = (float) Math.sqrt(dirX * dirX + dirY * dirY);
			if (len > 0) {
				dirX = dirX / len;
				dirY = dirY / len;
				spawnProjectile(dirX, dirY, calculateProjectileDamage());
				shootTimer = SHOOT_COOLDOWN / player.getAttackSpeed();
			}
		}
		for (Projectile projectile : projectiles) {
			projectile.update(dt);
		}
		for (Projectile projectile : projectiles) {
			for (Enemy enemy : enemies) {
				if (projectile.getHitbox().overlaps(enemy.getHitbox())) {
					enemy.takeDamage(projectile.getDamage());
					player.leech(projectile.getDamage());
					projectile.destroy();
					break;
				}
			}
		}
		for (Enemy enemy : enemies) {
			if (enemy.isDead()) {
				float aux = Math.min(1f, DROP_CHANCE * player.getDropChance());
				if (MathUtils.randomBoolean(aux)) {
					groundItems.add(new GroundItem(itemGenerator.generateRandom(player.getItemRarity()),
							enemy.getCenterX(), enemy.getCenterY()));
				}
				if (player.addExperience(enemy.getXpReward())) {
					options = upgradePool.pickRandom(3);
					choosingUpgrade = true;
				}
			}
		}

		enemies.removeIf(e -> e.isDead());
		projectiles.removeIf(p -> p.isExpired());

	}

	private void draw() {
		float w = Gdx.graphics.getWidth();
		float h = Gdx.graphics.getHeight();
		ScreenUtils.clear(0.5f, 0.5f, 0.5f, 1f);
		shapes.setProjectionMatrix(camera.combined);
		shapes.begin(ShapeRenderer.ShapeType.Filled);
		for (Rectangle wall : walls) {
			shapes.setColor(0.35f, 0.35f, 0.4f, 1f);
			shapes.rect(wall.getX(), wall.getY(), wall.getWidth(), wall.getHeight());
		}
		for (GroundItem groundItem : groundItems) {
			groundItem.draw(shapes);
		}
		for (Enemy enemy : enemies) {
			enemy.draw(shapes);
		}
		for (Projectile projectile : projectiles) {
			projectile.draw(shapes);
		}
		for (Projectile eProjectile : enemyProjectiles) {
			eProjectile.draw(shapes);
		}
		player.draw(shapes);
		drawPlayerBars();
		shapes.end();
		drawHud();
		if (showInventory) {
			drawInventoryPanel();
		}
		if (choosingUpgrade) {
			shapes.setProjectionMatrix(uiCamera.combined);
			shapes.begin(ShapeType.Filled);
			float panelX = w / 2 - 250;
			float panelY = h / 2 - 165;
			shapes.setColor(0.1f, 0.1f, 0.15f, 1f);
			shapes.rect(panelX, panelY, 500, 330);
			shapes.setColor(0.22f, 0.24f, 0.35f, 1f);
			shapes.rect(panelX + 20, panelY + 190, 460, 60);
			shapes.setColor(0.22f, 0.24f, 0.35f, 1f);
			shapes.rect(panelX + 20, panelY + 110, 460, 60);
			shapes.setColor(0.22f, 0.24f, 0.35f, 1f);
			shapes.rect(panelX + 20, panelY + 30, 460, 60);
			shapes.end();
			batch.setProjectionMatrix(uiCamera.combined);
			batch.begin();
			font.draw(batch, "Nivel " + player.getLevel() + ": elige una mejora", panelX + 20, panelY + 305);
			for (int i = 0; i < 3; i++) {
				font.draw(batch, (i + 1) + ". " + options.get(i).getName(), panelX + 40,
						panelY + 30 + (2 - i) * 80 + 38);
			}
			batch.end();
		}
	}

	private void drawPlayerBars() {
		float x = player.getX();
		float y = player.getY();
		shapes.setColor(0.2f, 0.2f, 0.2f, 1f);
		shapes.rect(x, y - 10, Player.SIZE, 4);
		shapes.setColor(0.3f, 0.5f, 1f, 1f);
		shapes.rect(x, y - 10, Player.SIZE * (1 - skillTimer / player.applyCooldown(SKILL_COOLDOWN)), 4);
	}

	private void drawHud() {
		float w = Gdx.graphics.getWidth();
		float h = Gdx.graphics.getHeight();
		shapes.setProjectionMatrix(uiCamera.combined);
		shapes.begin(ShapeType.Filled);
		shapes.setColor(0.2f, 0.2f, 0.2f, 1f);
		shapes.rect(20, h - 40, 250, 20);
		shapes.setColor(0.75f, 0.15f, 0.15f, 1f);
		shapes.rect(20, h - 40, 250 * player.getHealth() / player.getMaxHealth(), 20);
		shapes.setColor(0.2f, 0.2f, 0.2f, 1f);
		shapes.rect(20, h - 56, 250, 8);
		if (player.getMaxEnergyShield() > 0) {
			shapes.setColor(0.3f, 0.6f, 1f, 1f);
			shapes.rect(20, h - 56, 250 * player.getEnergyShield() / player.getMaxEnergyShield(), 8);
		}
		shapes.setColor(0.2f, 0.2f, 0.2f, 1f);
		shapes.rect(0, 0, w, 10);
		shapes.setColor(0.2f, 0.8f, 0.9f, 1f);
		shapes.rect(0, 0, w * player.getExp() / player.getExperienceToNext(), 10);
		shapes.end();
		batch.setProjectionMatrix(uiCamera.combined);
		batch.begin();
		font.draw(batch, player.getHealth() + " / " + player.getMaxHealth(), 28, h - 40 + 17);
		font.draw(batch, "Nivel " + player.getLevel(), 10, 28);
		batch.end();

	}

	private void drawInventoryPanel() {
		float w = Gdx.graphics.getWidth();
		float h = Gdx.graphics.getHeight();
		float panelW = w * INV_PANEL_RATIO;
		float contentW = panelW - 2 * INV_PAD;

		// Celdas de equipamiento: una por hueco, en el orden de ItemSlot
		List<Rectangle> equipRects = new ArrayList<Rectangle>();
		List<Item> equipItems = new ArrayList<Item>();
		List<String> equipLabels = new ArrayList<String>();
		float equipCellW = (contentW - (EQUIP_COLUMNS - 1) * INV_GAP) / EQUIP_COLUMNS;
		float equipTop = h - INV_PAD - INV_TITLE_H;
		int n = 0;
		for (ItemSlot slot : ItemSlot.values()) {
			List<Item> worn = equipment.getEquipped(slot);
			for (int i = 0; i < slot.getMaxEquipped(); i++) {
				int col = n % EQUIP_COLUMNS;
				int row = n / EQUIP_COLUMNS;
				float x = INV_PAD + col * (equipCellW + INV_GAP);
				float y = equipTop - (row + 1) * EQUIP_CELL_H - row * INV_GAP;
				equipRects.add(new Rectangle(x, y, equipCellW, EQUIP_CELL_H));
				equipItems.add(i < worn.size() ? worn.get(i) : null);
				equipLabels.add(slot.getDisplayName());
				n++;
			}
		}

		// Celdas de la mochila, pegadas abajo

		List<Item> invItems = new ArrayList<Item>();
		List<Item> stored = inventory.getItems();
		for (int i = 0; i < INVENTORY_CAPACITY; i++) {
			invItems.add(i < stored.size() ? stored.get(i) : null);
		}

		// Pasada 1: formas
		shapes.setProjectionMatrix(uiCamera.combined);
		shapes.begin(ShapeType.Filled);
		shapes.setColor(0.08f, 0.09f, 0.13f, 1f);
		shapes.rect(0, 0, panelW, h);
		for (int i = 0; i < equipRects.size(); i++) {
			drawCellShape(equipRects.get(i), equipItems.get(i));
		}
		for (int i = 0; i < invRects.size(); i++) {
			drawCellShape(invRects.get(i), invItems.get(i));
		}
		shapes.end();

		// Pasada 2: textos
		batch.setProjectionMatrix(uiCamera.combined);
		batch.begin();
		font.setColor(Color.WHITE);
		font.draw(batch, "Equipamiento", INV_PAD, h - INV_PAD);
		font.draw(batch, "Mochila " + stored.size() + "/" + INVENTORY_CAPACITY, INV_PAD, invGridTop + INV_TITLE_H - 4f);
		font.getData().setScale(INV_FONT_SCALE);
		for (int i = 0; i < equipRects.size(); i++) {
			Rectangle r = equipRects.get(i);
			Item item = equipItems.get(i);
			if (item != null) {
				font.setColor(Color.WHITE);
				font.draw(batch, item.getName(), r.x + 4, r.y + r.height - 6, r.width - 8, Align.center, true);
			} else {
				font.setColor(0.55f, 0.57f, 0.65f, 1f);
				font.draw(batch, equipLabels.get(i), r.x + 4, r.y + r.height - 6, r.width - 8, Align.center, true);
			}
		}
		font.setColor(Color.WHITE);
		for (int i = 0; i < invRects.size(); i++) {
			Item item = invItems.get(i);
			if (item != null) {
				Rectangle r = invRects.get(i);
				font.draw(batch, item.getName(), r.x + 4, r.y + r.height - 6, r.width - 8, Align.center, true);
			}
		}
		font.getData().setScale(1f);
		batch.end();
	}

	private void buildInvRects() {
		float contentW = Gdx.graphics.getWidth() * INV_PANEL_RATIO - 2 * INV_PAD;
		float invCell = (contentW - (INV_COLUMNS - 1) * INV_GAP) / INV_COLUMNS;
		int invRows = (INVENTORY_CAPACITY + INV_COLUMNS - 1) / INV_COLUMNS;
		invGridTop = INV_PAD + invRows * invCell + (invRows - 1) * INV_GAP;
		invRects.clear();
		for (int i = 0; i < INVENTORY_CAPACITY; i++) {
			int col = i % INV_COLUMNS;
			int row = i / INV_COLUMNS;
			float x = INV_PAD + col * (invCell + INV_GAP);
			float y = invGridTop - (row + 1) * invCell - row * INV_GAP;
			invRects.add(new Rectangle(x, y, invCell, invCell));
		}
	}

	private void drawCellShape(Rectangle r, Item item) {
		if (item != null) {
			Rarity rarity = item.getRarity();
			shapes.setColor(rarity.getR(), rarity.getG(), rarity.getB(), 1f);
		} else {
			shapes.setColor(0.3f, 0.32f, 0.42f, 1f);
		}
		shapes.rect(r.x, r.y, r.width, r.height);
		shapes.setColor(0.14f, 0.15f, 0.2f, 1f);
		shapes.rect(r.x + 2, r.y + 2, r.width - 4, r.height - 4);
	}

	@Override
	public void resize(int width, int height) {
		camera.setToOrtho(false, width, height);
		uiCamera.setToOrtho(false, width, height);
		buildInvRects();
	}

	private void restart() {
		player = new Player(300f, 300f);
		equipment = new Equipment(player);
		inventory = new Inventory(INVENTORY_CAPACITY);
		enemies.clear();
		projectiles.clear();
		enemyProjectiles.clear();
		groundItems.clear();
		shootTimer = 0;
		spawnTimer = 0;
		skillTimer = 0;
		choosingUpgrade = false;
	}

	private int calculateProjectileDamage() {
		return player.rollDamage(PROJECTILE_DAMAGE);
	}

	private void spawnEnemy() {
		float angle = MathUtils.random(0f, 360f);
		float spawnX = player.getCenterX() + SPAWN_DISTANCE * MathUtils.cosDeg(angle);
		float spawnY = player.getCenterY() + SPAWN_DISTANCE * MathUtils.sinDeg(angle);
		if (MathUtils.randomBoolean(0.3f)) {
			enemies.add(new RangedEnemy(spawnX, spawnY));
		} else {
			enemies.add(new Enemy(spawnX, spawnY));
		}
	}

	private void spawnProjectile(float dirX, float dirY, int damage) {
		float startX = player.getCenterX() - Projectile.SIZE / 2;
		float startY = player.getCenterY() - Projectile.SIZE / 2;
		projectiles.add(new Projectile(startX, startY, dirX, dirY, damage, false));
	}

	private void useSkill() {
		for (int i = 0; i < SKILL_PROJECTILES; i++) {
			float angle = i * 360f / SKILL_PROJECTILES;
			float dirX = MathUtils.cosDeg(angle);
			float dirY = MathUtils.sinDeg(angle);
			spawnProjectile(dirX, dirY, player.rollSkillDamage(SKILL_DAMAGE));
		}
		skillTimer = player.applyCooldown(SKILL_COOLDOWN);
	}
}
//cd C:\Users\jorge\OneDrive\Desktop\dev\gothicEra1\gothicEra
//.\gradlew.bat lwjgl3:run
//C:\Users\Jorge.Perez\Desktop\dev\gothicEra