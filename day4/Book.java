package day4;

public class Book {
    private int regNo;
    private String title;
    private String author;
    public Book(int regNo, String title, String author) {
        this.regNo = regNo;
        this.title = title;
        this.author = author;
    }
    public int getRegNo() {
        return regNo;
    }
    public void setRegNo(int regNo) {
        this.regNo = regNo;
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
    @Override
    public String toString() {
        return "Book [regNo=" + regNo + ", title=" + title + ", author=" + author + "]";
    }

    
}
