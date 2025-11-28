package main;
import Object.*;
import Tiles.TileManager;
import entity.Player;
import Object.SuperObject;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GamePannel extends JPanel implements Runnable{
    final int OriginalSize = 16; //Our character Size
    final int scale = 3;      //Scale to set the tile size
    public  final int tileSize=OriginalSize*scale;  //Tile size
   public final int maxScreenCol=16;
   public final int MaxScreenRow=12;
    final int screenWidth=tileSize*maxScreenCol;
    final int screenHeight=tileSize*MaxScreenRow;
    Thread gameThread;
    final int FPS=60;


   public TileManager tileManager=new TileManager(this);
    KeyHandler keyH=new KeyHandler();
    Player naruto=new Player(this,keyH);
    public CollisionChecker collisionChecker=new CollisionChecker(this);
    public List<SuperObject> obj=new ArrayList<SuperObject>();
    public AssertSetter assertSetter=new AssertSetter(this);
    //Constructor of Panel

    public GamePannel() {
        this.setPreferredSize(new Dimension(screenWidth,screenHeight));
        this.setBackground(Color.BLACK);
        this.isDoubleBuffered();
        this.addKeyListener(keyH);
        this.setFocusable(true);
        startGameThread();
    }

    public void setUpGame(){
        assertSetter.setObj();
    }

    public void startGameThread(){
        gameThread =new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        
        while (gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;
            
            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }

    public void update() {
        naruto.update();
    }

    protected void paintComponent(Graphics g){

        super.paintComponent(g);
        Graphics2D g2=(Graphics2D) g;
        //To draw the tiles
        tileManager.draw(g2);
        //To draw the objects
        for(int i=0;i<obj.size();i++){
            if(obj.get(i)!=null){
                obj.get(i).draw(g2,this);
            }
        }
        //to draw our character
        naruto.draw(g2);
    }
}
