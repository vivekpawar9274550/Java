package assignment4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BookCRUDOperations {

    public static void selectData(Connection con, String query) {
        try {
            Statement st = con.createStatement();
            ResultSet records = st.executeQuery(query);
            while (records.next()) {
                System.out.println(records.getInt(1) +  ", " + records.getString(2) + ", " + records.getString(3) 
                    + ", " + records.getFloat(4));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void insertData(Connection con, String query, Book book) {
        try {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, book.getId());
            pst.setString(2, book.getTitle());
            pst.setString(3, book.getAuthor());
            pst.setFloat(4, book.getPrice());
            int count = pst.executeUpdate();
            System.out.println(count + "row(s) affected");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateData(Connection con, String query, Book book) {
        try {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(2, book.getId());
            pst.setFloat(1, book.getPrice());
            int count = pst.executeUpdate();
            System.out.println(count + "row(s) affected");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteData(Connection con, String query, Book book) {
        try {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, book.getId());
            int count = pst.executeUpdate();
            System.out.println(count + "row(s) affected");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/javaDB";
        String qselect = "Select * from book";
        String qinsert = "INSERT into book VALUES (?,?,?,?)";
        String uquery = "UPDATE book SET price = ? WHERE id =?";
        String dquery = "DELETE from book WHERE id = ?";

        Book book1 = new Book(6, "Akanda-Bharat", "Ashoka", 2300);
        Book book2 = new Book();
        book2.setPrice(2850);
        book2.setId(6);

        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try {
                con = DriverManager.getConnection(url, "root", "bda123");
                // insertData(con, qinsert, user1);
                System.out.println("--------Select----------");
                selectData(con, qselect);
                System.out.println("--------Insert----------");
                insertData(con, qinsert, book1);
                selectData(con, qselect);
                System.out.println("--------Update----------");
                updateData(con, uquery, book2);
                selectData(con, qselect);
                System.out.println("--------Delete------------");
                deleteData(con, dquery, book1);
                selectData(con, qselect);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

    }

}
