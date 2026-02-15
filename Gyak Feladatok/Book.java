class Book_data{
    public String title;
    public String author;
    public int pages;
}

public class Book{
    public static void main(String[] args) {

        Book_data book1 = new Book_data();
        book1.title = "Dune";
        book1.author = "Frank Herbert";
        book1.pages = 412;
        System.out.println(book1.title);
        
    }
}