import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GamePannel extends JPanel implements Runnable {
    
    final int FPS = 60;
    Thread gameThread;
    Bird bird;
    Timer timer;
    KeyHandler keyH;
    ArrayList<Pipe> pipes;
    private int score = 0;
    private boolean gameOver = false;
    private long lastPipeTime;
    private final int PIPE_SPAWN_TIME = 2000; // 2 seconds
    private boolean dialogShown = false;
    private boolean gameStarted = false;
    
    public GamePannel() {
        this.setPreferredSize(new Dimension(500, 500));
        this.setBackground(Color.cyan);
        this.setDoubleBuffered(true);
        
        keyH = new KeyHandler();
        bird = new Bird(this);
        pipes = new ArrayList<>();
        lastPipeTime = System.currentTimeMillis();
        
        this.addKeyListener(keyH);
        this.setFocusable(true);
        
        startGameThread();
    }
    
    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }
    
    @Override
    public void run() {
        double drawInterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        
        while(gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;
            
            if(delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }
    
    public void update() {
        if (!gameOver) {
            if (!gameStarted) {
                bird.setY(getHeight() / 2);
                if (keyH.spacePressed) {
                    gameStarted = true;
                }
                return;
            }
            
            bird.update();
            
            if (gameStarted) {
                long currentTime = System.currentTimeMillis();
                if (currentTime - lastPipeTime > PIPE_SPAWN_TIME) {
                    pipes.add(new Pipe(500));
                    lastPipeTime = currentTime;
                }
                
                for (int i = pipes.size() - 1; i >= 0; i--) {
                    Pipe pipe = pipes.get(i);
                    pipe.update();
                    
                    if (pipe.intersects(bird.getCollisionBox())) {
                        gameOver = true;
                    }
                    
                    if (pipe.isOffscreen()) {
                        pipes.remove(i);
                        score++;
                    }
                }
            }
        }
    }
    
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        
        // Draw pipes
        for (Pipe pipe : pipes) {
            pipe.draw(g2);
        }
        
        // timer=new Timer(100, (e)->{
        //     bird.draw(g2);
        // });
        // timer.start();
        bird.draw(g2);
        // Draw score
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString("Score: " + score, 20, 30);
        
        if (gameOver) {
            showGameOverDialog();
        }
        
        g2.dispose();
    }
    
    private void showGameOverDialog() {
        if (dialogShown) {
            return;
        }
        
        gameThread = null;
        dialogShown = true;
        
        SwingUtilities.invokeLater(() -> {
            // Create custom dialog
            JDialog dialog = new JDialog();
            dialog.setUndecorated(true); // Remove window decorations
            
            // Create main panel with background
            JPanel panel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    
                    // Create gradient background
                    GradientPaint gp = new GradientPaint(0, 0, new Color(65, 105, 225), 
                                                        0, getHeight(), new Color(138, 43, 226));
                    g2d.setPaint(gp);
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                }
            };
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
            
            // Game Over text
            JLabel gameOverLabel = new JLabel("Game Over!");
            gameOverLabel.setFont(new Font("Arial", Font.BOLD, 28));
            gameOverLabel.setForeground(Color.WHITE);
            gameOverLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            // Score text
            JLabel scoreLabel = new JLabel("Score: " + score);
            scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
            scoreLabel.setForeground(Color.WHITE);
            scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            // Buttons panel
            JPanel buttonPanel = new JPanel();
            buttonPanel.setOpaque(false);
            buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0));
            
            // Restart button
            JButton restartButton = createStyledButton("Restart", new Color(46, 204, 113));
            restartButton.addActionListener(e -> {
                dialog.dispose();
                restart();
                startGameThread();
            });
            
            // Exit button
            JButton exitButton = createStyledButton("Exit", new Color(231, 76, 60));
            exitButton.addActionListener(e -> System.exit(0));
            
            // Add components
            panel.add(Box.createVerticalStrut(10));
            panel.add(gameOverLabel);
            panel.add(Box.createVerticalStrut(10));
            panel.add(scoreLabel);
            panel.add(Box.createVerticalStrut(20));
            buttonPanel.add(restartButton);
            buttonPanel.add(exitButton);
            panel.add(buttonPanel);
            
            dialog.add(panel);
            dialog.pack();
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
        });
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2d.setColor(color.darker());
                } else if (getModel().isRollover()) {
                    g2d.setColor(color.brighter());
                } else {
                    g2d.setColor(color);
                }
                
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                
                // Draw text
                FontMetrics metrics = g2d.getFontMetrics();
                Rectangle stringBounds = metrics.getStringBounds(text, g2d).getBounds();
                int x = (getWidth() - stringBounds.width) / 2;
                int y = ((getHeight() - stringBounds.height) / 2) + metrics.getAscent();
                
                g2d.setColor(Color.WHITE);
                g2d.drawString(text, x, y);
            }
        };
        
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(120, 40));
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        
        return button;
    }
    
    public void restart() {
        gameOver = false;
        gameStarted = false;
        dialogShown = false;
        score = 0;
        pipes.clear();
        // bird.setDefault();
        lastPipeTime = System.currentTimeMillis();
    }
}
