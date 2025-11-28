import java.awt.*;
// import javax.swing.ImageIcon;

public class Pipe {
    private int x;
    private int topHeight; // height of the top pipe
    private int bottomHeight; // height of the bottom pipe
    private final int WIDTH = 80; // width of the pipe
    private final int GAP = 150; // gap between the top and bottom pipe
    // private Image pipeTopImage;
    // private Image pipeBottomImage;
    public Rectangle topPipeArea; // area of the top pipe
    public Rectangle bottomPipeArea; // area of the bottom pipe
    
    public Pipe(int x) {
        this.x = x;
        topHeight = (int)(Math.random() * 200) + 50;
        bottomHeight = 500 - topHeight - GAP;
        
        topPipeArea = new Rectangle(x, 0, WIDTH, topHeight);
        bottomPipeArea = new Rectangle(x, 500-bottomHeight, WIDTH, bottomHeight);
        
        // loadImages();
    }
    
    // private void loadImages() {
    //     try {
    //         // Add pipe images here
    //         // pipeTopImage = new ImageIcon(getClass().getResource("resources/pipe-top.png")).getImage();
    //         // pipeBottomImage = new ImageIcon(getClass().getResource("resources/pipe-bottom.png")).getImage();
    //     } catch (Exception e) {
    //         System.err.println("Error loading pipe images: " + e.getMessage());
    //     }
    // }
    
    public void update() {
        x -= 3;
        topPipeArea.x = x;
        bottomPipeArea.x = x;
    }
    
    public void draw(Graphics2D g2) {
        // Temporary rectangles until images are added
        g2.setColor(Color.GREEN);
        g2.fillRect(x, 0, WIDTH, topHeight);
        g2.fillRect(x, 500-bottomHeight, WIDTH, bottomHeight);
    }
    
    public boolean isOffscreen() {
        return x + WIDTH < 0;
    }
    
    public boolean intersects(Rectangle bird) {
        return bird.intersects(topPipeArea) || bird.intersects(bottomPipeArea);
    }
} 