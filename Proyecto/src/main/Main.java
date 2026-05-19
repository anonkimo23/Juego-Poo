package main;

import javax.swing.JFrame;

import game.GamePanel;

public class Main {

    public static void main(String[] args) {

        // crear ventana
        JFrame window = new JFrame("Proyecto de Isa");

        // crear panel del juego
        GamePanel panel = new GamePanel();

        // configuraciones de ventana
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        window.setResizable(false);

        // agregar panel
        window.add(panel);

        // ajustar tamaño automáticamente
        window.pack();

        // centrar ventana
        window.setLocationRelativeTo(null);

        // mostrar ventana
        window.setVisible(true);

        // iniciar juego
        panel.startGame();
    }
}