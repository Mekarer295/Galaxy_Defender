package com.dor.galaxy_defender.model;



import android.graphics.Bitmap;

public class Laser extends GameObject {
    private int speedY = 35;
    private int damage;

    public Laser(float x, float y, Bitmap bitmap, int damage) {
        super(x, y, bitmap);
        this.damage = damage;
    }

    public Laser(float x, float y, Bitmap bitmap) {
        super(x, y, bitmap);
    }

    @Override
    public void update() {
        y -= speedY;
        updateHitBox();
    }

    public boolean isOffScreen() {
        return y + height < 0;
    }

    public int getSpeedY() {
        return speedY;
    }

    public void setSpeedY(int speedY) {
        this.speedY = speedY;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getDamage() { return damage; }
}
