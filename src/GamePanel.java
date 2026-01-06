package src;

import db.HighScoreManager;
import db.HighScoreEntry;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Collections;
import java.util.stream.Collectors;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private static final int TILE_SIZE = 40;
    private static final int GAME_DELAY = 100;

    private Timer gameTimer;
    private long startTime;
    private int levelsSolved;
    private boolean isRunning;
    private HighScoreManager highscoreManager;
    private Random rand;

    private Level currentLevel;
    private DrElectra player;
    private NoiseDemon demon;
    private List<RiffFragment> fragments;

    public GamePanel() {
        this.rand = new Random();
        this.highscoreManager = new HighScoreManager();

        setPreferredSize(new Dimension(Level.getWidth() * TILE_SIZE, Level.getHeight() * TILE_SIZE + 50));
        setBackground(new Color(10, 0, 30));
        setFocusable(true);
        addKeyListener(this);

        startGame();
    }

    public void startGame() {
        levelsSolved = 0;
        isRunning = true;

        if (gameTimer != null) {
            gameTimer.stop();
        }
        gameTimer = new Timer(GAME_DELAY, this);
        gameTimer.start();

        loadNextLevel();
    }

    private void loadNextLevel() {
        levelsSolved++;
        currentLevel = new Level();

        player = new DrElectra(0, 0);
        player.resetLives();

        placeEntities();

        startTime = System.currentTimeMillis();

        repaint();
    }

    private void placeEntities() {
        fragments = new ArrayList<>();
        List<Point> safeTiles = getSafeTiles();
        Collections.shuffle(safeTiles, rand);

        Point demonPos = safeTiles.remove(0);
        demon = new NoiseDemon(demonPos.x, demonPos.y);

        for (int i = 0; i < 3 && !safeTiles.isEmpty(); i++) {
            Point fragmentPos = safeTiles.remove(0);
            fragments.add(new RiffFragment(fragmentPos.x, fragmentPos.y));
        }
    }

    private List<Point> getSafeTiles() {
        List<Point> safeTiles = new ArrayList<>();
        for (int y = 0; y < Level.getHeight(); y++) {
            for (int x = 0; x < Level.getWidth(); x++) {
                if (currentLevel.getCell(x, y) == Level.PATH && (x != 0 || y != 0)) {
                    safeTiles.add(new Point(x, y));
                }
            }
        }
        return safeTiles;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!isRunning) return;

        moveDemonRandomly();

        checkCollisions();

        repaint();
    }

    private void moveDemonRandomly() {
        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        if (rand.nextInt(10) < 3) {
            int dir = rand.nextInt(4);
            int nx = demon.getX() + dx[dir];
            int ny = demon.getY() + dy[dir];

            if (currentLevel.getCell(nx, ny) == Level.PATH) {
                demon.setPosition(nx, ny);
            }
        } else {
            int dir = rand.nextInt(4);
            int nx = demon.getX() + dx[dir];
            int ny = demon.getY() + dy[dir];

            if (currentLevel.getCell(nx, ny) == Level.PATH) {
                demon.setPosition(nx, ny);
            }
        }
    }

    private void checkCollisions() {
        int distSq = (player.getX() - demon.getX()) * (player.getX() - demon.getX()) +
                (player.getY() - demon.getY()) * (player.getY() - demon.getY());

        if (distSq <= 1) {
            player.loseLife();

            if (player.getLives() <= 0) {
                endGame(false, "Quantum Field Collapse! The Noise Demon has silenced your riff.");
            } else {
                player.setPosition(0, 0);
            }
        }

        for (int i = 0; i < fragments.size(); i++) {
            RiffFragment fragment = fragments.get(i);
            if (!fragment.isObserved() && player.collidesWith(fragment)) {
                fragment.observe();

                if (fragments.stream().allMatch(RiffFragment::isObserved)) {
                    attemptEntanglement();
                }
            }
        }
    }

    private void attemptEntanglement() {
        List<RiffFragment.RiffState> collectedStates = fragments.stream()
                .map(RiffFragment::getTrueState)
                .distinct()
                .collect(Collectors.toList());

        if (collectedStates.size() == 3) {
            JOptionPane.showMessageDialog(this,
                    String.format("Entanglement Stabilized! Levels Solved: %d\n\nCollected: %s", levelsSolved, collectedStates),
                    "RIFF SUCCESS!", JOptionPane.INFORMATION_MESSAGE);
            loadNextLevel();
        } else {
            player.loseLife();

            if (player.getLives() <= 0) {
                endGame(false, "Sequencer Overload! Incompatible Riffs Collapsed.");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Sequencer Overload! Incompatible Riffs Collapsed. Lost 1 Life.",
                        "ENTANGLEMENT FAILURE", JOptionPane.ERROR_MESSAGE);
                player.setPosition(0, 0);
                loadNextLevel();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2));

        drawMaze(g2d);

        fragments.forEach(f -> f.draw(g2d, TILE_SIZE));

        demon.draw(g2d, TILE_SIZE);

        player.draw(g2d, TILE_SIZE);

        drawHUD(g2d);
    }

    private void drawMaze(Graphics2D g2d) {
        for (int y = 0; y < Level.getHeight(); y++) {
            for (int x = 0; x < Level.getWidth(); x++) {
                if (currentLevel.getCell(x, y) == Level.WALL) {
                    g2d.setColor(new Color(50, 200, 150));
                    g2d.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                    g2d.setColor(Color.BLACK);
                    g2d.drawRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                } else {
                    g2d.setColor(new Color(10, 0, 30));
                    g2d.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
            }
        }
    }

    private void drawHUD(Graphics2D g2d) {
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.setColor(Color.CYAN);

        String lives = "Lives: " + player.getLives();
        String score = "Levels Solved (Score): " + (levelsSolved - 1);
        long elapsedTime = (System.currentTimeMillis() - startTime) / 1000;
        String timer = String.format("Time: %d s", elapsedTime);

        int hudY = Level.getHeight() * TILE_SIZE + 20;
        g2d.drawString(lives, 10, hudY);
        g2d.drawString(score, 180, hudY);
        g2d.drawString(timer, 450, hudY);

        g2d.setColor(Color.YELLOW);
        g2d.drawString("Collected Riffs:", 10, hudY + 20);
        List<String> collectedLabels = fragments.stream()
                .filter(RiffFragment::isObserved)
                .map(f -> f.getTrueState().toString().substring(0, 2))
                .collect(Collectors.toList());
        g2d.drawString(String.join(", ", collectedLabels), 150, hudY + 20);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (!isRunning) return;

        int dx = 0;
        int dy = 0;

        switch (e.getKeyCode()) {
            case KeyEvent.VK_W:
                dy = -1;
                break;
            case KeyEvent.VK_S:
                dy = 1;
                break;
            case KeyEvent.VK_A:
                dx = -1;
                break;
            case KeyEvent.VK_D:
                dx = 1;
                break;
            default:
                return;
        }

        int newX = player.getX() + dx;
        int newY = player.getY() + dy;

        if (currentLevel.getCell(newX, newY) == Level.PATH) {
            player.move(dx, dy);
            actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, null));
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

    public void endGame(boolean won, String message) {
        isRunning = false;
        gameTimer.stop();

        int finalScore = levelsSolved - 1;
        long totalTimeMs = System.currentTimeMillis() - startTime;
        double totalTimeSec = totalTimeMs / 1000.0;

        String playerName = (String) JOptionPane.showInputDialog(
                this,
                message + "\n\nFinal Score: " + finalScore + " Levels Solved.\n\nEnter your name for the High Score Table:",
                "GAME OVER - Riff Silenced!",
                JOptionPane.PLAIN_MESSAGE,
                null,
                null,
                "Dr. Electra"
        );

        if (playerName != null && !playerName.trim().isEmpty()) {
            highscoreManager.saveHighScore(playerName.trim(), finalScore, totalTimeSec);
        }

        int choice = JOptionPane.showConfirmDialog(this,
                "Game Over. Do you want to restart?",
                "Restart Game?",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            startGame();
        }
    }

    public void showHighScores() {
        List<HighScoreEntry> topScores = highscoreManager.getTopScores();

        StringBuilder sb = new StringBuilder("--- Quantum Rock Riff Rescue Top 10 Scores ---\n\n");
        if (topScores.isEmpty()) {
            sb.append("No high scores recorded yet. Play a level!");
        } else {
            for (int i = 0; i < topScores.size(); i++) {
                sb.append(String.format("%d. %s\n", i + 1, topScores.get(i).toString()));
            }
        }

        JOptionPane.showMessageDialog(this, sb.toString(), "High Scores Table", JOptionPane.PLAIN_MESSAGE);
    }
}