package ui;

import logic.GameEngine;
import logic.GameListener;
import model.Difficulty;
import model.GameState;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main window: title, timer, score, difficulty selector ar start button.
 */
public class GameFrame extends JFrame implements GameListener {
    private final GameEngine engine = new GameEngine();
    private final GamePanel gamePanel = new GamePanel(engine);

    private final JLabel timeLabel = createLabel("Time: 0");
    private final JLabel scoreLabel = createLabel("Score: 0");
    private final JLabel bestLabel = createLabel("Best: 0");
    private final JComboBox<Difficulty> difficultyBox = new JComboBox<>(Difficulty.values());
    private final JButton startButton = new JButton("Start Game");

    private int bestScore = 0;

    public GameFrame() {
        super("Whack-A-Mole");
        engine.setListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);
        add(gamePanel, BorderLayout.CENTER);
        add(buildControls(), BorderLayout.SOUTH);

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new GridLayout(1, 3));
        header.setBackground(new Color(40, 40, 60));
        header.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        header.add(timeLabel);
        header.add(scoreLabel);
        header.add(bestLabel);
        return header;
    }

    private JPanel buildControls() {
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        controls.add(new JLabel("Difficulty:"));
        controls.add(difficultyBox);
        controls.add(startButton);

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startGame();
            }
        });
        return controls;
    }

    private void startGame() {
        engine.setDifficulty((Difficulty) difficultyBox.getSelectedItem());
        startButton.setEnabled(false);
        difficultyBox.setEnabled(false);
        engine.start();
    }

    private static JLabel createLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", Font.BOLD, 22));
        return label;
    }

    // ---------- GameListener ----------

    @Override
    public void onStateChanged() {
        GameState s = engine.getState();
        timeLabel.setText("Time: " + s.getTimeLeft());
        scoreLabel.setText("Score: " + s.getScore());
        gamePanel.repaint();
    }

    @Override
    public void onGameOver(int finalScore) {
        startButton.setEnabled(true);
        difficultyBox.setEnabled(true);
        startButton.setText("Play Again");

        boolean newBest = finalScore > bestScore;
        if (newBest) {
            bestScore = finalScore;
            bestLabel.setText("Best: " + bestScore);
        }
        JOptionPane.showMessageDialog(this,
                "Game Over!\nTomar score: " + finalScore + (newBest ? "\nNew best score!" : ""),
                "Game Over", JOptionPane.INFORMATION_MESSAGE);
    }
}
