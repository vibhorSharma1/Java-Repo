package entity;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class Entity {

    public int x,y;
    public int speed;
    List<BufferedImage> narutoImage=new ArrayList<>();
    public String direction;
    public int spriteCounter=0;
    public int SpriteNum =1;
    public Rectangle solidArea;
    public boolean collision=false;
}

