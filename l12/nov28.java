package l12;
interface MyInterface{
    public void method1();
    public void method2();
}
class Main implements MyInterface{
    public void method1(){
        System.out.println("Implementation of method 1:");
    }
    public void method2(){
        System.out.println("iMPLEMETATION OF mehtod2:");
    }
    public static void main(String[] args){
        MyInterface obj=new Main();
        obj.method1();
        obj.method2();
    }
}

