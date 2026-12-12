package L13.L133;

public class Principal {
    public static void main(String[] args){
        Student student =new Student("John Doe ",20, " Comptuper SCience");
        Book book=new Book("The Hobbit ","J.R.R Tolkien", 295);

        System.out.println("Student Information");
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Major: " + student.getMajor());

        System.out.println("\n Book Information");
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Pages: " + book.getnumPage());

    }
    
}
