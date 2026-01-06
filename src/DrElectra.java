package src;

import java.awt.*;

public class DrElectra extends GameEntity {
    private int lives;

    public DrElectra(int x, int y) {
        super(x, y);
        this.lives = 3;
    }

    public void move(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    public void loseLife() {
        if (lives > 0) {
            lives--;
        }
    }

    public int getLives() { return lives; }

    public void resetLives() { this.lives = 3; }

    @Override
    public void draw(Graphics2D g2d, int cellSize) {
        g2d.setColor(Color.MAGENTA.darker());
        g2d.fillOval(x * cellSize + 5, y * cellSize + 5, cellSize - 10, cellSize - 10);
        g2d.setColor(Color.WHITE);
        g2d.drawString("E", x * cellSize + cellSize / 2 - 5, y * cellSize + cellSize / 2 + 5);
    }
}