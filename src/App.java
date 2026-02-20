import javax.swing.JFrame;

public class App {
       public static void main(String[] args) throws Exception {
        int width=360;
        int height=640;
        JFrame frame=new JFrame("Flappy Bird");
        frame.setResizable(false);
        frame.setLocation(500,120);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(width,height);

        GamePanel gp=new GamePanel();
        frame.add(gp);
        frame.pack();



        frame.setVisible(true);
    }
}
