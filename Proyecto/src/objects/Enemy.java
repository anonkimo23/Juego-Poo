package objects;

import java.awt.Graphics;
import java.awt.Color;

public class Enemy {

    private int x;
    private int y;

    private int size = 30;

    private double speed = 1.0;

    public Enemy(int x, int y) {

        this.x = x;
        this.y = y;
    }

    // seguir al jugador
    public void update(int playerX, int playerY) {

        // movimiento horizontal
        if (playerX > x) {
            x += speed;
        } else {
            x -= speed;
        }

        // movimiento vertical
        if (playerY > y) {
            y += speed;
        } else {
            y -= speed;
        }
    }

    // dibujar enemigo
    public void draw(Graphics g) {

        g.setColor(Color.ORANGE);

        g.fillRect(x, y, size, size);
    }

    // ===== GETTERS =====

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getSize() {
        return size;
    }
}