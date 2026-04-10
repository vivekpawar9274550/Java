package day2;

import java.util.Scanner;

// USING SCANNER user input
public class Store {
    public static void main(String[] args) {
        Book [] book = new Book[2];
        Scanner sc = new Scanner(System.in);

        for(int i = 0;i<book.length;i++){
            System.out.print("Enter the title of book : ");
            String title = sc.nextLine();
            System.out.print("Enter the author of book : ");
            String author = sc.nextLine();
            System.out.print("Enter the price of book : ");
            float price = sc.nextFloat();
            sc.nextLine();
            book[i] = new Book(title, author, price);
        }

        System.out.print("Enter discount : ");
        float discountRate = sc.nextFloat();
        
        System.out.println("Book Details: \n");
        for(Book b: book){
            System.out.println(b);
            System.out.println("Original Price = " + b.getPrice() + " and Discount Price = " + b.CalculateDiscount(discountRate) + "\n");
        }

        Book.displayBookCount();
        sc.close();
    }
}


/*
public class Store {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter discount : ");
        float discountRate = sc.nextFloat();
        sc.close();
        Book b1 = new Book("ABC", "DS", 1000);
        // System.out.println(b1);
        // System.out.println("Discount Price = " + b1.CalculateDiscount(discountRate));
        
        Book b2 = new Book("PQR", "AS", 2000);
        // System.out.println(b2);
        // System.out.println("Discount Price = " + b2.CalculateDiscount(discountRate));

        Book [] book = new Book[2];
        book[0] = b1;
        book[1] = b2;
        System.out.println("Book Details: \n");
        for(int i= 0 ; i < book.length; i++){
            System.out.println(book[i]);
            System.out.println("Original Price = " + book[i].getPrice() + " and Discount Price = " +book[i].CalculateDiscount(discountRate) + "\n");
        }

        Book.displayBookCount();
    }
}
*/


