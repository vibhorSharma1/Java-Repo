package Object;

import main.GamePannel;

import java.awt.*;
import java.awt.image.BufferedImage;

public class SuperObject {
    public BufferedImage image;
    public String objName;
    public int objX;
    public int objY;
    public boolean CollisionWithObj=true;
    public Rectangle objectSolidArea;

    public void draw(Graphics2D g2, GamePannel gp){
        if(CollisionWithObj){
            g2.drawImage(image,objX,objY,gp.tileSize,gp.tileSize,null);
        }
    }
}
