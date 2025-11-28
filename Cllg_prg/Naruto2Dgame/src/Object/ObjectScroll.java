package Object;

import main.GamePannel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class ObjectScroll extends SuperObject{
    public ObjectScroll(GamePannel gp){
        objName="Scroll";
        this.objectSolidArea=new Rectangle(this.objX,this.objY,gp.tileSize,gp.tileSize);
        try{
            image= ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("objImages/Scrolls.png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
