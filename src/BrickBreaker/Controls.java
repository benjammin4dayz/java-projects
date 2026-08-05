package brickbreaker;

import java.awt.event.*;

public class Controls implements KeyListener {
    private boolean isLeftInput, isRightInput;

    public Controls() {
    }

    public int getInput() {
        if (isLeftInput && isRightInput) {
            return 0;
        } else if (isLeftInput) {
            return -1;
        } else if (isRightInput) {
            return 1;
        }

        return 0;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                isLeftInput = true;
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                isRightInput = true;
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                isLeftInput = false;
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                isRightInput = false;
                break;
        }
    }
}
