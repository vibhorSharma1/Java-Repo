package Tiles;

import main.GamePannel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Objects;

public class TileManager {
    GamePannel gp;
   public Tile[] tile;
    public int TileNum[][];

    public TileManager(GamePannel gp){
        this.gp=gp;
        tile=new Tile[10];
        getTileImage();
        TileNum=new int[gp.maxScreenCol][gp.MaxScreenRow];
        getTileImage();
        loadMap();
    }
    public void getTileImage(){
        try{
            tile[0]=new Tile();
            tile[0].image= ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("tileImages/grass01.png")));
            tile[1]=new Tile();
            tile[1].image= ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("tileImages/wall.png")));
            tile[1].collision=true;
            tile[2]=new Tile();
            tile[2].image= ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("tileImages/water00.png")));
            tile[2].collision=true;
            tile[3]=new Tile();
            tile[3].image= ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("tileImages/tree.png")));
            tile[3].collision=true;
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void loadMap(){
        try{
            InputStream in=getClass().getResourceAsStream("tileStructure.txt");
            assert in != null;
            BufferedReader br=new BufferedReader(new InputStreamReader(in));
            int col=0;
            int row=0;

            while(col<gp.maxScreenCol && row<gp.MaxScreenRow){
                String line= br.readLine();
                while (col<gp.maxScreenCol){
                    String number[]=line.split(" ");
                    int num=Integer.parseInt(number[col]);
                    TileNum[col][row]=num;
                    col++;

                }
                if(col==gp.maxScreenCol){
                    col=0;
                    row++;
                }
            }
            br.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void draw(Graphics2D g2){
        int col=0;
        int row=0;
        int x=0;
        int y=0;
        while (col<gp.maxScreenCol && row<gp.MaxScreenRow){
            int tileNum=TileNum[col][row];
            g2.drawImage(tile[tileNum].image,x,y,gp.tileSize,gp.tileSize,null);
            col++;
            x+=gp.tileSize;
            if(col==gp.maxScreenCol){
                col=0;
                x=0;
                row++;
                y+=gp.tileSize;
            }
        }
    }
}
