package objects;

import java.awt.Graphics;
import java.awt.Color;

public class Obstacle {

    private int x;
    private int y;

    private int width;
    private int height;

    // límites de movimiento
    private int minX;
    private int maxX;

    // velocidad
    private int speed = 2;

    public Obstacle(int x, int y, int width, int height, int minX, int maxX) {

        this.x = x;
        this.y = y;

        this.width = width;
        this.height = height;

        this.minX = minX;
        this.maxX = maxX;
    }

    // mover obstáculo
    public void update() {

        x += speed;

        // cambiar dirección
        if (x <= minX || x + width >= maxX) {
            speed *= -1;
        }
    }

    // dibujar obstáculo
    public void draw(Graphics g) {

        g.setColor(Color.BLUE);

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