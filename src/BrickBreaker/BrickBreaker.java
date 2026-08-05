package BrickBreaker;

import javax.swing.*;

public class BrickBreaker extends JFrame {
    public BrickBreaker() {
        setTitle("Brick Breaker");
        setSize(800, 700);
        setLocationRelativeTo(null); // center window
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new GamePanel());
        setVisible(true);
    }

    public static void main(String[] args) {
        new BrickBreaker();
    }
}
