package day8;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class DemoObjectStreams {
    public static void main(String[] args) {
        File f = new File("employee.txt");

        List<Employee> employees = new ArrayList<Employee>();
        employees.add(new Employee(1, "DS", 10000, "IT"));
        employees.add(new Employee(3, "AS", 20000, "IT"));
        employees.add(new Employee(2, "ABC", 30000, "ITS"));
        employees.add(new Employee(4, "PQR", 40000, "ITS"));
        employees.add(new Employee(5, "MNO", 50000, "IT"));
        
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(f))){
            for(Employee employee:employees){
                out.writeObject(employee);
            }
        } catch (IOException e) {
            System.out.println(e);
        }

        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))){
            while (true) {
                try {
                    Employee employee = (Employee) in.readObject();
                    System.out.println(employee);
                } catch (EOFException e) {
                    break;
                }
            }
        }
        catch(ClassNotFoundException | IOException e){
            System.out.println(e);
        }
    }
}
