import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GamePanel extends JPanel {
    private BlackJack game;
    private int cardWidth = 111;
    private int cardHeight = 155;
    
    // For end game delay/animation sequence
    private boolean isAnimating = false;
    private long animationStartTime;
    private static final int ANIMATION_DELAY_MS = 1111;
    private static final int ANIMATION_DURATION_MS = 1111;
    private static final int INITIAL_FONT_SIZE = 33;
    private static final int MAX_FONT_SIZE = 222;
    private Timer delayTimer;
    private Timer animationTimer;
    private GameFrame gameFrame;

    public GamePanel(BlackJack game, GameFrame gameFrame) {
        this.game = game;
        this.gameFrame = gameFrame;
        setLayout(new BorderLayout());
        setBackground(new Color(53, 101, 77));
        initTimers();
    }

    private void initTimers() {
        animationTimer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                repaint();
                if (System.currentTimeMillis() - animationStartTime >= ANIMATION_DURATION_MS) {
                    stopAnimation();
                }
            }
        });
        animationTimer.setRepeats(true);
        
        delayTimer = new Timer(ANIMATION_DELAY_MS, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startAnimation();
            }
        });
        delayTimer.setRepeats(false);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        try {
            //draw hidden card
            Image hiddenCardImg = new ImageIcon(getClass().getResource("./cards/BACK.png")).getImage();
            if (!game.isGameActive()) {
                hiddenCardImg = new ImageIcon(getClass().getResource(game.getHiddenCard().getImagePath())).getImage();
            }
            g.drawImage(hiddenCardImg, 20, 20, cardWidth, cardHeight, null);

            //draw dealer's hand
            ArrayList<Card> dealerHand = game.getDealerHand();
            for (int i = 0; i < dealerHand.size(); i++) {
                Card card = dealerHand.get(i);
                Image cardImg = new ImageIcon(getClass().getResource(card.getImagePath())).getImage();
                g.drawImage(cardImg, cardWidth + 25 + (cardWidth + 5)*i, 20, cardWidth, cardHeight, null);
            }

            //draw player's hand
            ArrayList<Card> playerHand = game.getPlayerHand();
            for (int i = 0; i < playerHand.size(); i++) {
                Card card = playerHand.get(i);
                Image cardImg = new ImageIcon(getClass().getResource(card.getImagePath())).getImage();
                g.drawImage(cardImg, 20 + (cardWidth + 5)*i, 320, cardWidth, cardHeight, null);
            }

            if (!game.isGameActive()) {
                int dealerSum = game.getDealerSum();
                int playerSum = game.getPlayerSum();

                String message = "";
                if (playerSum > 21) {
                    message = "You Lose!";
                } else if (dealerSum > 21) {
                    message = "You Win!";
                } else if (playerSum == dealerSum) {
                    message = "Tie!";
                } else if (playerSum > dealerSum) {
                    message = "You Win!";
                } else {
                    message = "You Lose!";
                }

                int fontSize = INITIAL_FONT_SIZE;

                // Scale font size with time during animation
                if (isAnimating) {
                    long elapsed = System.currentTimeMillis() - animationStartTime;
                    double progress = (double) elapsed / ANIMATION_DURATION_MS;
                    // Linearly interpolate font size
                    int panelMinDim = Math.min(getWidth(), getHeight());
                    int targetSize = Math.min(MAX_FONT_SIZE, (int)(panelMinDim * 0.8));
                    fontSize = (int) (INITIAL_FONT_SIZE + progress * (targetSize - INITIAL_FONT_SIZE));
                }
                g.setFont(new Font("Arial", Font.PLAIN, fontSize));
                g.setColor(Color.white);

                // Center the message dynamically based on size
                FontMetrics fm = g.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(message)) / 2;
                int y = getHeight() / 2;
                g.drawString(message, x, y);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startEndGameSequence() {
        if (!game.isGameActive() && !isAnimating) {
            delayTimer.start();
        }
    }
    
    private void startAnimation() {
        isAnimating = true;
        animationStartTime = System.currentTimeMillis();
        animationTimer.start();
    }
    
    private void stopAnimation() {
        animationTimer.stop();
        isAnimating = false;
        gameFrame.restartGame();
    }
}