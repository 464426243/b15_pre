import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GameFrame extends JFrame {
    private BlackJack game;
    private GamePanel gamePanel;
    private JPanel buttonPanel;
    private JButton hitButton;
    private JButton stayButton;
    
    private int boardWidth = 600;
    private int boardHeight = 600;

    public GameFrame(BlackJack game) {
        super("Black Jack");
        this.game = game;
        initComponents();
        setupLayout();
        setupEventListeners();
        setupFrame();
    }

    private void initComponents() {
        gamePanel = new GamePanel(game, this);
        buttonPanel = new JPanel();
        hitButton = new JButton("Hit");
        stayButton = new JButton("Stay");
    }

    private void setupLayout() {
        add(gamePanel);
        
        hitButton.setFocusable(false);
        buttonPanel.add(hitButton);
        stayButton.setFocusable(false);
        buttonPanel.add(stayButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void setupEventListeners() {
        hitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                game.playerHit();
                if (game.isPlayerBusted()) {
                    endGame();
                } else {
                    gamePanel.repaint();
                }
            }
        });

        stayButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                endGame();
            }
        });
    }

    private void setupFrame() {
        setVisible(true);
        setSize(boardWidth, boardHeight);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gamePanel.repaint();
    }

    private void endGame() {
        hitButton.setEnabled(false);
        stayButton.setEnabled(false);
        game.dealerPlay();
        gamePanel.repaint();
        gamePanel.startEndGameSequence();
    }

    public void refreshDisplay() {
        gamePanel.repaint();
    }

    public void restartGame() {
        game.restartGame();
        hitButton.setEnabled(true);
        stayButton.setEnabled(true);
        gamePanel.repaint();
    }
}