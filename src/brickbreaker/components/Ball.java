package brickbreaker.components;

import java.awt.Graphics;

import brickbreaker.interfaces.*;

public class Ball implements Drawable, Movable {
    public int x, y, diameter;
    public double xDirection, yDirection;

    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        diameter = 15;
        xDirection = 1;
        yDirection = -1;

        double magnitude = Math.sqrt(xDirection * xDirection + yDirection * yDirection);
        xDirection /= magnitude;
        yDirection /= magnitude;
    }

    public void draw(Graphics g) {
        g.fillOval(x, y, diameter, diameter);
    }

    @Override
    public void move(double dx, double dy) {
        x += dx;
        y += dy;
    }
}