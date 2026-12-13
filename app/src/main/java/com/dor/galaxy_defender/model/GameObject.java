package com.dor.galaxy_defender.model;



import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;

public abstract class GameObject {
    protected float x, y;
    protected int width, height;
    protected Bitmap bitmap;
    protected Rect hitBox;

    public GameObject(float x, float y, Bitmap bitmap) {
        this.x = x;
        this.y = y;
        this.bitmap = bitmap;
        this.width = bitmap.getWidth();
        this.height = bitmap.getHeight();
        this.hitBox = new Rect((int) x, (int) y, (int) x + width, (int) y + height);
    }

    public abstract void update();

    public void draw(Canvas canvas) {
        canvas.drawBitmap(bitmap, x, y, null);
    }

    protected void updateHitBox() {
        hitBox.set((int) x, (int) y, (int) x + width, (int) y + height);
    }

    public Rect getHitBox() {
        return hitBox;
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}