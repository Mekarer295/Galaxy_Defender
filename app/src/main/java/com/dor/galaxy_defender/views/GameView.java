package com.dor.galaxy_defender.views;



import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.SurfaceHolder;
import android.view.SurfaceView;


import com.dor.galaxy_defender.R;
import com.dor.galaxy_defender.model.Asteroid;
import com.dor.galaxy_defender.model.Laser;
import com.dor.galaxy_defender.model.PlayerShip;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class GameView extends SurfaceView  implements Runnable {

    private Thread gameThread;
    private boolean isPlaying;
    private SurfaceHolder surfaceHolder;

    private PlayerShip player;
    private ArrayList<Asteroid> asteroids;
    private ArrayList<Laser> lasers;

    private Bitmap shipBitmap, asteroidBitmap, laserBitmap;
    private int screenWidth, screenHeight;
    private int score = 0;
    private long lastAsteroidSpawnTime = 0;
    private long lastShotTime = 0;
    private long fireCooldown = 300; // השהיית ירי במילישניות

    private Random random;
    private GameEventListener eventListener;

    public interface GameEventListener {
        void onScoreUpdated(int score);
        void onLivesUpdated(int lives);
        void onGameOver(int finalScore);
    }

    public GameView(Context context, int screenWidth, int screenHeight, GameEventListener listener) {
        super(context);
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.eventListener = listener;
        this.surfaceHolder = getHolder();
        this.random = new Random();

        // טעינת גרפיקה מתיקיית res/drawable
        shipBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.coin);
        asteroidBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.coin);
        laserBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.coin);

        player = new PlayerShip(screenWidth / 2f - shipBitmap.getWidth() / 2f,
                screenHeight - shipBitmap.getHeight() - 250,
                shipBitmap, screenWidth, 3, 1, false);

        asteroids = new ArrayList<>();
        lasers = new ArrayList<>();
    }

    @Override
    public void run() {
        while (isPlaying) {
            update();
            draw();
            sleep();
        }
    }

    private void update() {
        long currentTime = System.currentTimeMillis();

        // יצירת אסטרואידים כל שנייה
        if (currentTime - lastAsteroidSpawnTime > 1000) {
            int spawnX = random.nextInt(Math.max(1, screenWidth - asteroidBitmap.getWidth()));
            asteroids.add(new Asteroid(spawnX, -asteroidBitmap.getHeight(), asteroidBitmap, 12, 1, 50));
            lastAsteroidSpawnTime = currentTime;
        }

        // עדכון מיקום לייזרים
        Iterator<Laser> laserIterator = lasers.iterator();
        while (laserIterator.hasNext()) {
            Laser laser = laserIterator.next();
            laser.update();
            if (laser.isOffScreen()) {
                laserIterator.remove();
            }
        }

        // עדכון אסטרואידים ובדיקת התנגשויות
        Iterator<Asteroid> asteroidIterator = asteroids.iterator();
        while (asteroidIterator.hasNext()) {
            Asteroid asteroid = asteroidIterator.next();
            asteroid.update();

            // התנגשות אסטרואיד בחללית
            if (Rect.intersects(asteroid.getHitBox(), player.getHitBox())) {
                asteroidIterator.remove();
                player.takeDamage();
                if (eventListener != null) eventListener.onLivesUpdated(player.getLives());

                if (player.getLives() <= 0) {
                    isPlaying = false;
                    if (eventListener != null) eventListener.onGameOver(score);
                    return;
                }
                continue;
            }

            // בדיקת פגיעת לייזר באסטרואיד
            Iterator<Laser> lIter = lasers.iterator();
            while (lIter.hasNext()) {
                Laser laser = lIter.next();
                if (Rect.intersects(asteroid.getHitBox(), laser.getHitBox())) {
                    lIter.remove();
                    if (asteroid.hit(laser.getDamage())) {
                        score += asteroid.getScoreValue();
                        asteroidIterator.remove();
                        if (eventListener != null) eventListener.onScoreUpdated(score);
                    }
                    break;
                }
            }

            // הסרת אסטרואיד שיצא מתחתית המסך
            if (asteroid.getY() > screenHeight) {
                asteroidIterator.remove();
            }
        }
    }

    private void draw() {
        if (surfaceHolder.getSurface().isValid()) {
            Canvas canvas = surfaceHolder.lockCanvas();
            canvas.drawColor(Color.BLACK); // ניתן להחליף לרקע חלל

            player.draw(canvas);
            for (Laser laser : lasers) laser.draw(canvas);
            for (Asteroid asteroid : asteroids) asteroid.draw(canvas);

            surfaceHolder.unlockCanvasAndPost(canvas);
        }
    }

    private void sleep() {
        try {
            Thread.sleep(17); // ~60 FPS
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // פעולות שליטה מהכפתורים במסך
    public void movePlayerLeft() { player.moveLeft(); }
    public void movePlayerRight() { player.moveRight(); }

    public void shoot() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastShotTime >= fireCooldown) {
            float laserX = player.getX() + player.getWidth() / 2f - laserBitmap.getWidth() / 2f;
            lasers.add(new Laser(laserX, player.getY(), laserBitmap, player.getWeaponDamage()));
            lastShotTime = currentTime;
        }
    }

    public void resume() {
        isPlaying = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void pause() {
        try {
            isPlaying = false;
            if (gameThread != null) gameThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}