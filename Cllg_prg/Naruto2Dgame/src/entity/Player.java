package entity;

import main.GamePannel;
import main.KeyHandler;
import Object.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;

public class Player extends Entity {

    GamePannel gp;
    KeyHandler keyH;
    int i = 0;
    List<BufferedImage> narutoImage = new ArrayList<>();

     int health = 1000; // Player's health

    public Player(GamePannel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;
        this.setDefault();
        this.getPlayer();
    }

    public void setDefault() {
        x = 50;
        y = 100;
        speed = 2;
        direction = "down";
        spriteCounter = 0;
        SpriteNum = 1;
    }

    public void getPlayer() {
        try {
            narutoImage.add(ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("childNaruto/right1.png"))));
            narutoImage.add(ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("childNaruto/right2.png"))));
            narutoImage.add(ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("childNaruto/down1.png"))));
            narutoImage.add(ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("childNaruto/down2.png"))));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update() {
        if (keyH.upPressed) {
            direction = "up";
        }
        if (keyH.rightPressed) {
            direction = "right";
        }
        if (keyH.downPressed) {
            direction = "down";
        }
        if (keyH.leftPressed) {
            direction = "left";
        }

        collision = false;
        gp.collisionChecker.checkTile(this);

        if (!collision) {
            switch (direction) {
                case "up":
                    y -= speed;
                    break;
                case "right":
                    x += speed;
                    break;
                case "down":
                    y += speed;
                    break;
                case "left":
                    x -= speed;
                    break;
            }

            if (collisionWithWallOrTree()) {
                health -= 50;
            } else if (collisionWithWater()) {
                health -= 100;
            }
        }

        for(SuperObject obj :gp.obj){
            System.out.println(obj.CollisionWithObj);
            System.out.println(solidArea.intersects(obj.objectSolidArea));
            System.out.println("----------------------------------------------");
            if(!obj.CollisionWithObj && solidArea.intersects(obj.objectSolidArea)){
                obj.CollisionWithObj=true;
            }
        }

        spriteCounter++;
        if (spriteCounter > 10) {
            if (SpriteNum == 1) {
                SpriteNum = 2;
            } else if (SpriteNum == 2) {
                SpriteNum = 1;
            }
            spriteCounter = 0;
        }
    }

    private boolean collisionWithWallOrTree() {
        int tileX = x / gp.tileSize;
        int tileY = y / gp.tileSize;
        int[][] tileMap = gp.tileManager.TileNum;

        int tileType = tileMap[tileX][tileY];
        return tileType == 1 || tileType == 3;
    }

    private boolean collisionWithWater() {
        int tileX = x / gp.tileSize;
        int tileY = y / gp.tileSize;
        int[][] tileMap = gp.tileManager.TileNum;
        int tileType = tileMap[tileX][tileY];
        return tileType == 2;
    }

    public void draw(Graphics2D g2) {
        BufferedImage image = null;
        switch (direction) {
            case "up":
                image = (SpriteNum == 1) ? narutoImage.get(2) : narutoImage.get(3);
                image = flipImageVertically(image);
                break;
            case "right":
                image = (SpriteNum == 1) ? narutoImage.get(0) : narutoImage.get(1);
                break;
            case "down":
                image = (SpriteNum == 1) ? narutoImage.get(2) : narutoImage.get(3);
                break;
            case "left":
                image = (SpriteNum == 1) ? narutoImage.get(0) : narutoImage.get(1);
                image = flipImageHorizontally(image);
                break;
        }
        g2.drawImage(image, x, y, gp.tileSize, gp.tileSize, null);
    }

    private BufferedImage flipImageHorizontally(BufferedImage image) {
        AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
        tx.translate(-image.getWidth(), 0);
        AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
        return op.filter(image, null);
    }

    private BufferedImage flipImageVertically(BufferedImage image) {
        AffineTransform tx = AffineTransform.getScaleInstance(1, -1);
        tx.translate(0, -image.getHeight());
        AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
        return op.filter(image, null);
    }
}
