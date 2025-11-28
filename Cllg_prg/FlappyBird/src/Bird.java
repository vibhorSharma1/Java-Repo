import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class Bird {
    
    ResourceGetter rg=new ResourceGetter();
    public int xAxis=Integer.parseInt(rg.getConstant("Bird.xAxis"));
    public int yAxis=Integer.parseInt(rg.getConstant("Bird.yAxis"));
    private int count;
    private double gravity = 0.25;
    private double velocity = 0;
    private BufferedImage spriteImage;
    private BufferedImage[] spriteArray = new BufferedImage[7];
    GamePannel gp;
    Rectangle birdSolidArea;
    KeyHandler keyH;
    
    public Bird(GamePannel gp) {
        this.gp = gp;
        this.keyH = gp.keyH;
        birdSolidArea = new Rectangle(new Dimension(80, 55));
        birdSolidArea.x = 15;
        birdSolidArea.y = 10;
        // setDefault();
        getBirdImage();
    }
    
    // public void setDefault() {
    //     xAxis = 50;
    //     yAxis = 250;
        
    // }
    
    public void getBirdImage() {
        try {
           spriteImage=ImageIO.read(new File("V:\\Programs\\JAVA\\Cllg_prg\\FlappyBird\\src\\resources\\SpriteSheet.png"));
           makeSprites(spriteImage);

        } catch (Exception e) {
            System.err.println("Error loading bird image: " + e.getMessage());
            e.printStackTrace();
        }
    }
    private void makeSprites(BufferedImage img){
        spriteArray[0]=img.getSubimage(64, 40, 96, 64);
        spriteArray[1]=img.getSubimage(296, 40, 96, 64);
        spriteArray[2]=img.getSubimage(64, 224, 96, 64);
        spriteArray[3]=img.getSubimage(296, 224, 96, 64);
        spriteArray[4]=img.getSubimage(64, 400, 96, 64);
        spriteArray[5]=img.getSubimage(296, 400, 96, 64);
        spriteArray[6]=img.getSubimage(64, 500, 96, 64);
    }
    
    public void draw(Graphics2D g2) {
        g2.drawImage(spriteArray[count++%spriteArray.length],xAxis,yAxis, null);
        
        // Uncomment these lines temporarily to see the collision box
        g2.setColor(Color.RED);
        Rectangle collisionBox = getCollisionBox();
        g2.drawRect(collisionBox.x, collisionBox.y, collisionBox.width, collisionBox.height);
    }
    
    public void update() {
        if(keyH.upPressed) {
            velocity = -4;
        }
        
        velocity += gravity;
        
        if(velocity > 4) {
            velocity = 4;
        }
        
        yAxis += velocity;
        
        // Basic boundary checking
        if(yAxis < 0) {
            yAxis = 0;
            velocity = 0;
        }
        if(yAxis > gp.getHeight() - 50) {
            yAxis = gp.getHeight() - 50;
            velocity = 0;
        }
    }
    
    public Rectangle getCollisionBox() {
        return new Rectangle(
            xAxis + birdSolidArea.x, 
            yAxis + birdSolidArea.y, 
            birdSolidArea.width, 
            birdSolidArea.height
        );
    }
    
    public void setY(int y) {
        this.yAxis = y;
    }
}
