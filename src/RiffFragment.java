package src;

import java.awt.*;
import java.util.*;

public class RiffFragment extends GameEntity {
    public enum RiffState { LED_ZEPPELIN, BLACK_SABBATH, BIRTH_CONTROL, THUNDER_STATUE }

    private RiffState trueState;
    private boolean isObserved;

    public RiffFragment(int x, int y) {
        super(x, y);
        this.isObserved = false;
        this.trueState = RiffState.values()[new Random().nextInt(RiffState.values().length)];
    }

    public void observe() {
        this.isObserved = true;
    }

    public RiffState getTrueState() {
        return trueState;
    }

    public boolean isObserved() {
        return isObserved;
    }

    @Override
    public void draw(Graphics2D g2d, int cellSize) {
        if (!isObserved) {
            g2d.setColor(new Color(255, 165, 0));
            g2d.fillRoundRect(x * cellSize + 10, y * cellSize + 10, cellSize - 20, cellSize - 20, 10, 10);
            g2d.setColor(Color.CYAN);
            g2d.drawRoundRect(x * cellSize + 10, y * cellSize + 10, cellSize - 20, cellSize - 20, 10, 10);
            g2d.setColor(Color.BLACK);
            g2d.drawString("?", x * cellSize + cellSize / 2 - 5, y * cellSize + cellSize / 2 + 5);
        } else {
            Color stateColor = switch (trueState) {
                case LED_ZEPPELIN -> new Color(0, 150, 255);
                case BLACK_SABBATH -> Color.BLACK;
                case BIRTH_CONTROL -> new Color(150, 0, 0);
                case THUNDER_STATUE -> new Color(0, 100, 0);
            };
            g2d.setColor(stateColor);
            g2d.fillRect(x * cellSize + 8, y * cellSize + 8, cellSize - 16, cellSize - 16);
            g2d.setColor(Color.WHITE);
            String label = switch (trueState) {
                case LED_ZEPPELIN -> "LZ";
                case BLACK_SABBATH -> "BS";
                case BIRTH_CONTROL -> "BC";
                case THUNDER_STATUE -> "TS";
            };
            g2d.drawString(label, x * cellSize + cellSize / 2 - 8, y * cellSize + cellSize / 2 + 5);
        }
    }
}