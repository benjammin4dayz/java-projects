package components;

import java.awt.Graphics;

public class Brick {
    public int x, y, width, height;
    public boolean isVisible;

    public Brick(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 60;
        this.height = 20;
        this.isVisible = true;
    }

    public void draw(Graphics g) {
        if (isVisible)
            g.fillRect(x, y, width, height);
    }

    public boolean getIsVisible() {
        return isVisible;
    }

    public void setIsVisible(boolean value) {
        isVisible = value;
    }
}