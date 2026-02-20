
import java.awt.*;
import java.awt.event.*;

import javax.swing.*;



public class GamePanel extends JPanel implements ActionListener,KeyListener{
    int width=360;
    int height=640;
    int birdheight=26;
    int birdwidth=32;

    Timer gametimer;
    int score;
    boolean gameover;
    boolean onpause;

    int birdx;
    int birdy;
    int boost;
    
    FBpipe[] p=new FBpipe[3];
    int gap=120;
    Image birdimg= new ImageIcon(getClass().getResource("./pictures/flappybird.png")).getImage();
    Image bgimg= new ImageIcon(getClass().getResource("./pictures/flappybirdbg.png")).getImage();
    Image toppipeimg =new ImageIcon(getClass().getResource("./pictures/toppipe.png")).getImage();;
    Image btmpipeimg= new ImageIcon(getClass().getResource("./pictures/bottompipe.png")).getImage();;

    GamePanel(){
        setPreferredSize(new Dimension(width,height));
        setFocusable(true);
        addKeyListener(this);
        intial();
        
    }


    public void paint(Graphics g){
        super.paint(g);   
        draw(g);
    }

    public void draw(Graphics g) {
        g.drawImage(bgimg, 0, 0, this.width, this.height, null);
        g.drawImage(birdimg, birdx,birdy, birdwidth+2,birdheight+2,null);
        for(int i=0;i<3;i++){
            g.drawImage(toppipeimg, p[i].x, p[i].y, FBpipe.width , FBpipe.height , null);
            g.drawImage(btmpipeimg, p[i].x, p[i].y+FBpipe.height+gap, FBpipe.width , FBpipe.height , null);
        }
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 32));
        g.drawString("Score: "+score,10,35);
        g.setColor(Color.red);
        if(gameover){
            g.drawString("Game Over !!",80,300);
        }
    }

    public void move(){
        birdy +=-boost+4;
        boost--;
        if(birdy>height || collision()){
            gameover=true;
            gametimer.stop();
        }
        for(int i=0;i<3;i++){
            p[i].x-=3;
            if((!p[i].passed) && birdx>p[i].x+birdwidth){
                p[i].passed=true;
                score++;
            }
        }
        if(p[0].x<-FBpipe.width){
            p[0]=p[1];
            p[1]=p[2];
            p[2]=new FBpipe(p[1].x+width*2/3,p[1].y);}
        
    }


    private boolean collision() {
        for (int i =0;i<3;i++){
            if(birdx < p[i].x + FBpipe.width && birdx + birdwidth > p[i].x && birdy < p[i].y + FBpipe.height && birdy + birdheight > p[i].y )
            {return true;}
            if(birdx < p[i].x + FBpipe.width && birdx + birdwidth > p[i].x && birdy < p[i].y+2*FBpipe.height+gap && birdy + birdheight > p[i].y+FBpipe.height+gap )
            {return true;}
        }
        return false;
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
    }


    


    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_SPACE){
            
            boost =12;}
        
        if(e.getKeyCode() == KeyEvent.VK_ENTER){
            intial();
        }
        if(e.getKeyCode() == KeyEvent.VK_F1){
            pause();
        }
    }


    private void pause() {
        if(onpause && !gameover){
            gametimer.start();
            onpause=false;
        }
        else{
            gametimer.stop();
            onpause=true;
        }
    }


    @Override
    public void keyReleased(KeyEvent e) {
    }
    @Override
    public void keyTyped(KeyEvent e) {
    }

    public void intial(){
    score=0;
    gameover=false;
    onpause=false;

    birdx=width/8;
    birdy=height/2;
    boost=0;
    
    p[0]=new FBpipe(width,height/2-FBpipe.height);
    p[1]=new FBpipe(width*5/3,height/2-FBpipe.height);
    p[2]=new FBpipe(width*7/3,height/2-FBpipe.height);
    gametimer= new Timer(1000/60,this);
    
    gametimer.start();

    }
}
