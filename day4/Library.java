package day4;

import java.util.ArrayList;
import java.util.List;

public class Library {
    public static void addBook(List<Book> books, Book book) throws DuplicateBookException{
        for(Book b : books){
            if(b.getRegNo() == book.getRegNo()){
                throw new DuplicateBookException("Book with given regno already exits");
            }
        }
    }
    public static void main(String[] args) {
        List<Book> books = new ArrayList<Book>();
        books.add(new Book(1, "ABC", "DS"));
        books.add(new Book(2, "PQR", "DS"));
        books.add(new Book(3, "XYZ", "DS"));
        books.add(new Book(4, "MNO", "DS"));

        System.out.println(books);
        try{
            addBook(books, new Book(2, "PQR", "DS"));
        }
        catch (DuplicateBookException e){
            System.out.println(e);
        }
        
    }
}
