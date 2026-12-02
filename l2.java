import java.util.*;
class Book{
    static int count;
    String Title,Author;
    float price;
    int BookID;
    public Book(String Title,String Author,float price,int BookID){
        this.BookID=BookID;
        this.Title=Title;
        this.Author=Author;
        this.price=price;
        count++;
    }
    public void display(){
        System.out.println("Book Details:");
        System.out.println("Book ID:"+BookID);
        System.out.println("Title: "+Title);
        System.out.println("Author: "+Author);
        System.out.println("Price: "+price);
    }
    public void search(int bid){
        if(bid==this.BookID){
            System.out.println("Found!! "+this.Title);
        }
        else{
            System.out.println("Not Found!!");
        }
    }
    public void search(String t){
        if(t.equals(this.Title)){
            System.out.println("Found!!! "+this.Title);
        }
        else{
            System.out.println("Not found!!");
        }
    }
    public Book compare(Book other){
        if(this.price>other.price){
            return this;
        }
        else if(other.price>this.price){
            return other;
        }
        else{
            System.out.println("Both have same price");
            return this;
        }
    }
    public static void TotalBooks(){
        System.out.println("Total Books:"+count);
    }
}

public class l2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Book[] b=new Book[3];
        for(int i=0;i<b.length;i++){
            System.out.println("Enter details of book "+(i+1)+":");
            System.out.println("Book ID:");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println("Title:");
            String title=sc.nextLine();
            System.out.println("Author:");
            String author=sc.nextLine();
            System.out.println("Price:");
            float price=sc.nextFloat();
            b[i]=new Book(title,author,price,id);
        }

        System.out.println("--- Book Details ---");
        for(int i=0;i<b.length;i++){
            b[i].display();
            System.out.println();
        }

        System.out.println("Enter a Book ID to search:");
        int sid=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<b.length;i++){
            b[i].search(sid);
        }
        System.out.println("Enter a Title to search:");
        String st=sc.nextLine();
        for(int i=0;i<b.length;i++){
            b[i].search(st);
        }
        Book c=b[0].compare(b[1]);
        System.out.println("Costlier of book 1 and book 2: "+c.Title);
        Book.TotalBooks();
        System.out.println();
        System.out.println("Submitted by: Yash Chandra");
        System.out.println("USN: 1BM25CS318");
    }
}