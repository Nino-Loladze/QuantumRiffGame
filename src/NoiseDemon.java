package src;

import java.awt.*;

public class NoiseDemon extends GameEntity {
    public NoiseDemon(int x, int y) {
        super(x, y);
    }

    @Override
    public void draw(Graphics2D g2d, int cellSize) {
        g2d.setColor(new Color(50, 0, 100));
        g2d.fillOval(x * cellSize + 8, y * cellSize + 8, cellSize - 16, cellSize - 16);
        g2d.setColor(Color.RED);
        g2d.drawString("D", x * cellSize + cellSize / 2 - 5, y * cellSize + cellSize / 2 + 5);
    }
}