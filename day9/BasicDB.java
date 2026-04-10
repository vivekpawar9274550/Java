package day9;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class BasicDB {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/javaDB";
        String query = "Select * from user";
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try {
                con = DriverManager.getConnection(url,"root", "bda123");
                Statement st = con.createStatement();
                ResultSet records = st.executeQuery(query);
                while (records.next()) {
                    System.out.println(records.getInt(1) +  ", " + records.getString(2) 
                    + ", " + records.getInt(3) + ", " + records.getString(4) + ", " + records.getString(5));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            finally{
                try {
                    con.close();
                } 
                catch (SQLException e) {
                    System.out.println(e);
                }
            }
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        
    }
}
