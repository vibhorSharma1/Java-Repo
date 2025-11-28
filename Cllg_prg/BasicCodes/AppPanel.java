
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.*;
import java.io.IOException;

import javax.imageio.*;

import javax.swing.*;


public class AppPanel extends JPanel {
    BufferedImage bufferImage;
    Timer timer;
    int xAxis= 0;
    int yAxis= 0;
    int a,b=0;
    AppPanel() {
        setSize(570, 570);
        // setBackground(Color.GREEN);
        showBg();
        loopPaint();
        // keyboard();
        
    }

    void showBg() {
        try {
            bufferImage = ImageIO.read(AppPanel.class.getResource("obito.jpg"));
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        g.drawImage(bufferImage, xAxis,yAxis,50,50, null);

    }


    void loopPaint(){
      timer = new Timer(50, (abcd)->{
       
        // if(b<=410 ){
        //     yAxis= yAxis + 12;
        //     b= b + 12;
        // }
        // else if(b<=820 ){
        //     yAxis= yAxis - 12;
        //     b= b + 12;
        // }
        // if(a<=410 ){
        //     xAxis= xAxis + 5;
        //     a= a + 5;
        // }
        // else if(a<=820 ){
        //     xAxis= xAxis - 5;
        //     a= a + 5;
        // }
        // if(a>=820){
        //     a=0;
        // }
        // if(b>=820){
        //     b=0;
        // }
        if(b<=480){
            yAxis= yAxis + 12;
            b= b + 12;
        }
        else if(b<=960 ){
            yAxis= yAxis - 12;
            b= b + 12;
        }
        if(a<=500 ){
            xAxis= xAxis + 5;
            a= a + 5;
        }
        else if(a<=1000 ){
            xAxis= xAxis - 5;
            a= a + 5;
        }
        if(a>=1000){
            a=0;
            xAxis=0;
        }
        if(b>=960){
          b=0;
          yAxis=0;
        }
       repaint();
      });  
      timer.start();
    }
//     public void keyboard(){
//         addKeyListener(new KeyListener() {

//             @Override
//             public void keyTyped(KeyEvent e) {
//                 System.out.println("aa liya key");
//                 // TODO Auto-generated method stub
//                 throw new UnsupportedOperationException("Unimplemented method 'keyTyped'");
//             }

//             @Override
//             public void keyPressed(KeyEvent e) {
//                 // TODO Auto-generated method stub
//                 if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
//                     System.out.println("aa liya");
//                     if(xAxis<570){
//                         xAxis=xAxis+5;
//                         System.out.println(xAxis);
//                     }
//                     repaint();
//                 }
//                 // throw new UnsupportedOperationException("Unimplemented method 'keyPressed'");
//             }

//             @Override
//             public void keyReleased(KeyEvent e) {
//                 // TODO Auto-generated method stub
//                   xAxis=xAxis+0;
//                 throw new UnsupportedOperationException("Unimplemented method 'keyReleased'");
//             }
            
//         });
//         setFocusable(true);
//         requestFocusInWindow();
//     }
 }
