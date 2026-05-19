package objects;

import java.awt.Graphics;
import java.awt.Color;

public class Goal {

    private int x;
    private int y;

    private int width;
    private int height;

    public Goal(int x, int y, int width, int height) {

        this.x = x;
        this.y = y;

        this.width = width;
        this.height = height;
    }

    // dibujar meta
    public void draw(Graphics g) {

        g.setColor(Color.GREEN);

        g.fillRect(x, y, width, height);
    }

    // ===== GETTERS =====

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}