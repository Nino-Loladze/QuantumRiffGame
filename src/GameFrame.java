package src;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameFrame extends JFrame {
    private GamePanel gamePanel;

    public GameFrame() {
        super("Quantum Rock Riff Rescue - Assignment 3");

        gamePanel = new GamePanel();
        add(gamePanel);

        setupMenuBar();

        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void setupMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu gameMenu = new JMenu("Game");

        JMenuItem restartItem = new JMenuItem("Restart Game");
        restartItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gamePanel.startGame();
            }
        });

        JMenuItem highscoresItem = new JMenuItem("High Scores");
        highscoresItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gamePanel.showHighScores();
            }
        });

        JMenuItem exitItem = new JMenuItem("Exit Game");
        exitItem.addActionListener(e -> System.exit(0));

        gameMenu.add(restartItem);
        gameMenu.add(highscoresItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");

        JMenuItem aboutItem = new JMenuItem("About Quantum Rock Riff Rescue");
        aboutItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(GameFrame.this,
                        "You play as Dr. Electra, stabilizing the Superposition Sequencer.\n" +
                                "Collect 3 unique Riff Fragments (LZ, BS, BC, TS) before the Noise Demon collapses your field.\n" +
                                "Controls: WASD to move. Score: Levels Solved.",
                        "About Game", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        helpMenu.add(aboutItem);

        menuBar.add(gameMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }
}