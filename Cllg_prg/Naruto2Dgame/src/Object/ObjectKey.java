package Object;

import main.GamePannel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class ObjectKey extends SuperObject {

    public ObjectKey(GamePannel gp){

        this.objectSolidArea=new Rectangle(this.objX,this.objY,gp.tileSize,gp.tileSize);
        objName="key";
        try{
            image= ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("objImages/key.png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
