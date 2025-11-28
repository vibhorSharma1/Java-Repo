package Object;

import main.GamePannel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class ObjectDoor extends SuperObject{
    public ObjectDoor(GamePannel gp){
        this.objectSolidArea=new Rectangle(this.objX,this.objY,gp.tileSize,gp.tileSize);
        objName="Door";
        try{
            image= ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("objImages/door.png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
