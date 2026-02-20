public class FBpipe {

    int x;
    boolean passed=false;
    static int height=512;
    static int width=64;
    int y;
    public FBpipe(int x, int lasty){
        this.x=x;
        y= lasty +(int) (Math.random()*150)-75;
        if(y<-height+20){
            y=-height+20;
        }else if(y>height-140){y=height-140;}
    }
}