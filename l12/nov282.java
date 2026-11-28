package l12;
import java.util.scanner
public class nov282 {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
    try{
        System.out.println("Enter two numbers:");
        int x=sc.nextInt();
        int y=sc.nextInt();
        int z= x/y;
        System.out.println(x+"/"+y+"="+z);
}
catch(ArithmeticException ex){
    System.out.println("---Cath block----");
    System.out.println("ex.toString()");
}
finally {
    System.out.println("DINALLYBLOCK----");
    System.out.println("aPPLICATION DESIGNED SN D DEVELOPED BY");
    System.out.println("Team@gdl");

}
System.out.println("_------done...");
    }
}
