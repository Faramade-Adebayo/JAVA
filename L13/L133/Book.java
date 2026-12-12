package L13.L133;

public class Book {
    private String title;
    private String author;
    private int numPage;
     public Book(String t, String a , int np){
        title=t;
        author=a;
        numPage=np;
     }
     public String getTitle(){
        return title;
     }
     public String getAuthor(){
        return author;
     }
     public int getnumPage(){
        return numPage;
     }
    
}
