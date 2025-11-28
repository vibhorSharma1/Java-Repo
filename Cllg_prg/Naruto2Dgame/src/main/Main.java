package main;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame window=new JFrame();
        window.setDefaultCloseOperation(window.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("106");
        GamePannel gp=new GamePannel();
        window.add(gp);
        window.pack();
        window.setLocationRelativeTo(null);
        gp.setUpGame();
        window.setVisible(true);

    }
}


