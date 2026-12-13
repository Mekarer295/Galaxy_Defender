package com.dor.galaxy_defender.model;



import android.graphics.Bitmap;

public class Asteroid extends GameObject {
    private int speedY;
    private int hp;
    private int scoreValue;

    public Asteroid(float x, float y, Bitmap bitmap, int speedY, int hp, int scoreValue) {
        super(x, y, bitmap);
        this.speedY = speedY;
        this.hp = hp;
        this.scoreValue = scoreValue;
    }

    public Asteroid(float x, float y, Bitmap bitmap) {
        super(x, y, bitmap);
    }

    @Override
    public void update() {
        y += speedY;
        updateHitBox();
    }

    public boolean hit(int damage) {
        hp -= damage;
        return hp <= 0; // מחזיר true אם האסטרואיד הושמד
    }

    public int getSpeedY() {
        return speedY;
    }

    public void setSpeedY(int speedY) {
        this.speedY = speedY;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setScoreValue(int scoreValue) {
        this.scoreValue = scoreValue;
    }

    public int getScoreValue() { return scoreValue; }
}
