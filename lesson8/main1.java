abstract class Object{
    abstract void showShape();
    public void shape(){
        System.out.println("I'm form abstract class");
    }
}
class Sphere extends Object{
    void showShape(){
        System.out.println("Object type is sphere.");
    }
}
class Cuboid extends Object{
    void showShape(){
        System.out.println("Object type is cuboid.");
    }
}
class Prism extends Object{
    void showShape(){
        System.out.println("Object type is prism");
    }
}
public class main1{
    public static void main(String args[]){
        Object obj = new Sphere();
        obj.showShape();
        obj = new Cuboid();
        obj.showShape();
        obj = new Prism();
        obj.showShape();
        obj.shape();

    }
}