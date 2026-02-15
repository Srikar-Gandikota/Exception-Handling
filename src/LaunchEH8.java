class Alien{
    public void Alpha(){
        beta();
    }
    public void beta(){
        Alpha();
    }
}
public class LaunchEH8 {
    public static void main(String[] args) {
        Alien a=new Alien();
    }
}
