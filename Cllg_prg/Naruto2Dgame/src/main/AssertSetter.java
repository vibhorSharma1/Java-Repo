package main;
import Object.*;
public class AssertSetter {
    GamePannel gp;
    public AssertSetter(GamePannel gp){
        this.gp=gp;
    }
    public void setObj(){
        //Set key Object
        gp.obj.add(new ObjectKey(gp));
        gp.obj.get(0).objX=9*gp.tileSize;
        gp.obj.get(0).objY=10*gp.tileSize;

        //Set Door object
        gp.obj.add(new ObjectDoor(gp));
        gp.obj.get(1).objX=15*gp.tileSize;
        gp.obj.get(1).objY=5*gp.tileSize;

        //Set 1st Scroll
        gp.obj.add(new ObjectScroll(gp));
        gp.obj.get(2).objX=13*gp.tileSize;
        gp.obj.get(2).objY=2*gp.tileSize;

        //Set 2nd Scroll Object
        gp.obj.add(new ObjectScroll(gp));
        gp.obj.get(3).objX=3*gp.tileSize;
        gp.obj.get(3).objY=9*gp.tileSize;

        //Set 3rd scroll obj
        gp.obj.add(new ObjectScroll(gp));
        gp.obj.get(4).objX=4*gp.tileSize;
        gp.obj.get(4).objY=6*gp.tileSize;

        //Set 4th scroll obj
        gp.obj.add(new ObjectScroll(gp));
        gp.obj.get(5).objX=2*gp.tileSize;
        gp.obj.get(5).objY=7*gp.tileSize;

        //set 5th scroll obj
        gp.obj.add(new ObjectScroll(gp));
        gp.obj.get(6).objX=11*gp.tileSize;
        gp.obj.get(6).objY=8*gp.tileSize;

    }
}
