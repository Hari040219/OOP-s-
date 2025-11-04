package Problems.LEVEL2;

class Book{
    int pages;
    String bookName;

    Book(int pages,String bookName){
        this.pages=pages;
        this.bookName=bookName;
    }
}

public class Bookksss {
    public static void main(String[] args) {
        Book book = new Book(100 , "Game of Thrones");
        System.out.println(book.bookName);
        System.out.println(book.pages);
    }
}
