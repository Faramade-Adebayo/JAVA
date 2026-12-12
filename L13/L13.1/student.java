package L13.L13.1;

public class student extends person{
    private String major;

    public student(String name,int age,String major){
        super(name,age);
        this.major=major;

    }
    public String getMajor(){
        return major;
    }
    
}
