class Hillstations {
    void location(){
        System.out.println("Locationis :");
    }
    void famousFor(){
        System.out.println("Famous for :");
    }
}
class Manali extends Hillstations {
    @Override
    void location(){
        System.out.println("Its famous for Hadimba temple and adveventure spots");
    }

   @Override
        void famousFor(){
            System.out.println("Its famous for Hadimba Pradesh");
        }
}
class Musoorie extends Hillstations {
    @Override
    void location () {
        System.out.println("Gulmarg is in Jammu and Kashmir");

    }
    @Override 
    void famousFor(){
        System.out.println("It is famous for idk");
    }
}
class Gulmarg extends Hillstations{
    @Override
    void location(){
        System.out.println("Gulmarg is in Jammu and Kashmir");

    }
    @Override 
    void famousFor(){
        System.out.println("It is famous for skiing");
    }
}
public class HillstationMain{
    public static void main(String[] args){
        Hillstations A =new Hillstations();
        Hillstations M =new Manali ();
        Hillstations Mu =new Musoorie();
        Hillstations G =new Gulmarg();

        A.location();
        A.famousFor();

        M.location();
                M.famousFor();

                Mu.location();
                        Mu.famousFor();

                        G.location();
                                G.famousFor();

    }
}