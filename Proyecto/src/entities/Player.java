package entities;

import java.awt.Graphics;
import java.awt.Color;

public class Player {

    private int x;
    private int y;

    private int size = 30;

    // doble salto
    private int jumps = 0;
    private int maxJumps = 2;

    // posicion anterior
    private int prevY;

    // velocidades
    private double velX = 0;
    private double velY = 0;

    // gravedad
    private double gravity = 0.5;

    // detectar suelo
    private boolean onGround = false;

    public Player(int x, int y) {

        this.x = x;
        this.y = y;

    }

    public void update() {

        // guardar posicion anterior
        prevY = y;

        // aplicar gravedad
        velY += gravity;

        // mover jugador
        x += velX;
        y += velY;

        // por defecto esta en el aire
        onGround = false;
    }

    public void draw(Graphics g) {

        g.setColor(Color.RED);
        g.fillOval(x, y, size, size);

    }

    // ===== MOVIMIENTO =====

    public void moveRight() {
        velX = 4;
    }

    public void moveLeft() {
        velX = -4;
    }

    public void stop() {
        velX = 0;
    }

    public void jump() {

        // permitir doble salto
        if (jumps < maxJumps) {

            velY = -10 - (jumps * 2);

            jumps++;

            onGround = false;
        }
    }

    // reiniciar saltos al tocar plataforma
    public void resetJumps() {
        jumps = 0;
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

    public double getVelY() {
        return velY;
    }

    public int getPrevY() {
        return prevY;
    }

    // ===== SETTERS =====

    public void setY(int y) {
        this.y = y;
    }

    public void setVelY(double velY) {
        this.velY = velY;
    }

    public void setOnGround(boolean value) {
        this.onGround = value;
    }
}