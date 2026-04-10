package day2;

public class Book {
    private String title, author;
    private float price;
    private int bookId;
    private static int bookCount = 0;

    public Book(String title, String author, float price) {
        bookCount++;
        this.title = title;
        this.bookId = bookCount;
        this.author = author;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public float CalculateDiscount(float discountRate){
        float discountPrice = (price - price*(discountRate/100));
        return discountPrice;
    }
    
    public static void displayBookCount(){
        System.out.println("Total number of Books : " + bookCount);
    }
    public String toString() {
        return "Book Title = " + title + ", Author=" + author + ", Price=" + price + ", BookId=" + bookId ;
    }
}