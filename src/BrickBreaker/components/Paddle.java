package brickbreaker.components;

import java.awt.Graphics;

import brickbreaker.interfaces.*;

public class Paddle implements Drawable, Movable {
    public int x, y, width, height;
    private int areaWidth, areaHeight;

    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 100;
        this.height = 20;
    }

    public void setBounds(int x, int y) {
        if (x == 0 || y == 0) {
            throw new IllegalArgumentException("Bounds must be non-zero");
        }
        areaWidth = x;
        areaHeight = y;
    }

    public void draw(Graphics g) {
        g.fillRect(x, y, width, height);
    }

    @Override
    public void move(double dx, double dy) {
        if (areaWidth == 0 || areaHeight == 0) {
            throw new IllegalStateException("Invalid bounds");
        }

        x += dx;
        x = Math.max(0, Math.min(x, areaWidth - width));

        y += dy;
        y = Math.max(0, Math.min(y, areaHeight - height));
    }
}