import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //Creating a window
        JFrame frame=new JFrame();   

        //Setting the title of the window
        frame.setTitle("Flappy Bird");

        //Setting the default close operation
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        //Setting the window to be non-resizable
        frame.setResizable(false);

        //Creating a new instance of GamePannel
        GamePannel gp=new GamePannel();

        //Adding the GamePannel to the window
        frame.add(gp);

        //Packing the frame to fit the preferred size
        frame.pack();

        //Setting the window to be in the center of the screen
        frame.setLocationRelativeTo(null);

        //Making the window visible
        frame.setVisible(true);
    }
}