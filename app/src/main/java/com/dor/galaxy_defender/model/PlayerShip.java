package com.dor.galaxy_defender.model;



import android.graphics.Bitmap;

public class PlayerShip extends GameObject {
    private int speed;
    private int lives;
    private int weaponDamage;
    private boolean shieldActive;
    private int screenWidth;

    public PlayerShip(float x, float y, Bitmap bitmap, int screenWidth, int lives, int weaponDamage, boolean hasShield) {
        super(x, y, bitmap);
        this.screenWidth = screenWidth;
        this.speed = 25;
        this.lives = lives;
        this.weaponDamage = weaponDamage;
        this.shieldActive = hasShield;
    }

    @Override
    public void update() {
        updateHitBox();
    }

    public void moveLeft() {
        x -= speed;
        if (x < 0) x = 0;
        updateHitBox();
    }

    public void moveRight() {
        x += speed;
        if (x + width > screenWidth) x = screenWidth - width;
        updateHitBox();
    }

    public void takeDamage() {
        if (shieldActive) {
            shieldActive = false; // המגן סופג את הפגיעה הראשונה
        } else {
            lives--;
        }
    }

    public PlayerShip(float x, float y, Bitmap bitmap) {
        super(x, y, bitmap);
    }

    public int getLives() { return lives; }
    public int getWeaponDamage() { return weaponDamage; }
    public boolean isShieldActive() { return shieldActive; }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public void setWeaponDamage(int weaponDamage) {
        this.weaponDamage = weaponDamage;
    }

    public void setShieldActive(boolean shieldActive) {
        this.shieldActive = shieldActive;
    }

    public int getScreenWidth() {
        return screenWidth;
    }

    public void setScreenWidth(int screenWidth) {
        this.screenWidth = screenWidth;
    }
}
