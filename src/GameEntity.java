package src;

import java.awt.Graphics2D;

public abstract class GameEntity {
    protected int x, y;
    protected final int size = 40;

    public GameEntity(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }

    public int getY() { return y; }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract void draw(Graphics2D g2d, int cellSize);

    public boolean collidesWith(GameEntity other) {
        return this.x == other.x && this.y == other.y;
    }
}