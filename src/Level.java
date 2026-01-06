package src;

import java.io.*;
import java.util.*;

public class Level {
    public static final int WALL = 1;
    public static final int PATH = 0;
    private static final int WIDTH = 15;
    private static final int HEIGHT = 10;

    private int[][] grid;
    private Random rand;

    public Level() {
        this.rand = new Random();
        this.grid = new int[HEIGHT][WIDTH];
        generateMaze();
    }

    private void generateMaze() {
        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                grid[i][j] = WALL;
            }
        }

        carvePath(1, 1);

        grid[0][0] = PATH;
        grid[1][0] = PATH;
        grid[0][1] = PATH;
    }

    private void carvePath(int x, int y) {
        grid[y][x] = PATH;

        List<int[]> directions = new ArrayList<>();
        directions.add(new int[]{0, -2});
        directions.add(new int[]{0, 2});
        directions.add(new int[]{-2, 0});
        directions.add(new int[]{2, 0});
        Collections.shuffle(directions);

        for (int[] dir : directions) {
            int nx = x + dir[0];
            int ny = y + dir[1];

            if (ny > 0 && ny < HEIGHT - 1 && nx > 0 && nx < WIDTH - 1 && grid[ny][nx] == WALL) {
                grid[y + dir[1]/2][x + dir[0]/2] = PATH;
                carvePath(nx, ny);
            }
        }
    }

    public void saveToFile(String fileName) {
        try (FileWriter writer = new FileWriter(new File(fileName))) {
            for (int i = 0; i < HEIGHT; i++) {
                for (int j = 0; j < WIDTH; j++) {
                    writer.write(grid[i][j] + (j < WIDTH - 1 ? "," : ""));
                }
                writer.write("\n");
            }
            System.out.println("Level saved to " + fileName);
        } catch (IOException e) {
            System.err.println("Could not save level: " + e.getMessage());
        }
    }

    public static int getWidth() { return WIDTH; }

    public static int getHeight() { return HEIGHT; }

    public int getCell(int x, int y) {
        if (x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT) {
            return WALL;
        }
        return grid[y][x];
    }
}
