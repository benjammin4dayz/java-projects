package BrickBreaker;

import java.awt.Graphics;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

import BrickBreaker.components.*;

public class GamePanel extends JPanel {
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 20;
    private static final int BRICK_WIDTH = 30;
    private static final int BRICK_HEIGHT = 10;
    private static final int BRICK_GAP = 20;
    private static final int PADDLE_SPEED = 5;
    private static final int BALL_SPEED = 5;

    private Controls controls;
    private Ball ball;
    private Paddle paddle;
    private List<Brick> bricks;

    public GamePanel() {
        bricks = new ArrayList<>();
        initializeGame();

        setFocusable(true);

        controls = new Controls();
        addKeyListener(controls);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                // fired during initial layout
                paddle.setBounds(getWidth(), getHeight());
            }
        });

        new Timer(20, taskPerformer).start();
    }

    private ActionListener taskPerformer = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            switch (controls.getInput()) {
                case 1:
                    paddle.move(PADDLE_SPEED, 0);
                    break;
                case -1:
                    paddle.move(-PADDLE_SPEED, 0);
                    break;
            }

            ball.move(ball.xDirection * BALL_SPEED, ball.yDirection * BALL_SPEED);

            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (!brick.getIsVisible()) {
                    continue;
                }

                if (ball.x + ball.diameter >= brick.x &&
                        ball.x <= brick.x + brick.width &&
                        ball.y + ball.diameter >= brick.y &&
                        ball.y <= brick.y + brick.height) {

                    brick.setIsVisible(false);
                    ball.yDirection *= -1;
                    break;
                }
            }

            if (ball.x <= 0 || ball.x + ball.diameter >= getWidth()) {
                ball.xDirection *= -1;
            }
            if (ball.y <= 0) {
                ball.yDirection *= -1;
            } else if (ball.y + ball.diameter >= getHeight()) {
                System.out.println("Game over!");
                restartGame();
                return;
            }

            if (ball.x + ball.diameter >= paddle.x
                    && ball.x <= paddle.x + paddle.width
                    && ball.y + ball.diameter >= paddle.y) {
                ball.yDirection *= -1;
            }

            repaint();
        }
    };

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ball.draw(g);
        paddle.draw(g);
        bricks.forEach(brick -> brick.draw(g));
    }

    private void initializeGame() {
        ball = new Ball(100, 600);
        paddle = new Paddle(300, 625);

        bricks.clear();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                int x = col * (BRICK_WIDTH + BRICK_GAP);
                int y = row * (BRICK_HEIGHT + BRICK_GAP);

                bricks.add(new Brick(x, y));
            }
        }
    }

    private void restartGame() {
        initializeGame();
        // resize event does not fire, so paddle bounds must be reset
        paddle.setBounds(getWidth(), getHeight());
    }
}
