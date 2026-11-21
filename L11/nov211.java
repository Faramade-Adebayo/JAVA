abstract class Objects{
    abstract void showShape();
    public void shape(){
        System.out.println("I am form the abstarct class");

    } 
}
class Sphere extends Objects{
    void showShape(){
        System.out.println("Object type is shere");
    }
}
class Cuboid extends Objects{
    void showShape(){
        System.out.println("Object type is a cubpoid");
    }
}
class Prism extends Objects{
    void showShape(){
        System.out.println("Object type is a [prsism");
    }
}
public class nov211 {
    public static void main(String[] args){
        Objects obj=new Sphere();
        obj.showShape();
        obj=new Cuboid();
        obj.showShape();
        obj=new Prism();
        obj.showShape();
    }
}
