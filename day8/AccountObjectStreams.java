package day8;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class AccountObjectStreams {

    public static void main(String[] args) {
        File f = new File("account.txt");

        List<Account> accounts = new ArrayList<Account>();
        accounts.add(new Account(123, "aaa", 50000));
        accounts.add(new Account(456, "bbb", 60000));
        accounts.add(new Account(789, "ccc", 70000));
        accounts.add(new Account(987, "ddd", 80000));
        System.out.println("Writing to account.txt");
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(f))) {
            for (Account account : accounts) {
                out.writeObject(account);
            }
        } catch (IOException e) {
            System.out.println(e);
        }

        System.out.println("Reading from account.txt and writing to balance.txt");
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f));
                DataOutputStream out = new DataOutputStream(new FileOutputStream(new File("balance.txt")))) {

            while (true) {
                try {
                    Account account = (Account) in.readObject();
                    out.writeDouble(account.getBalance());
                } catch (EOFException e) {
                    break;
                }
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        System.out.println("Reading from balance.txt");
        try (DataInputStream in = new DataInputStream(new FileInputStream("balance.txt"))) {
            while (in.available() > 0) {
                double bal = in.readDouble();
                System.out.println(bal);
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
