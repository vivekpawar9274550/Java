package day8;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class DemoByteStreams {

    public static void writeFile(File f){
        try(BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(f))){
            String s = "This is using byte stream.";
            byte [] data = s.getBytes();
            out.write(data);
            out.flush();
        }
        catch(IOException e){
            System.out.println(e);
        }
    }

    public static void readFile(File f){
        try(BufferedInputStream in = new BufferedInputStream(new FileInputStream(f))){
            byte [] data = new byte[in.available()];            
            // while (in.read(data) != -1) {
            //     System.out.println(new String(data));
            // }

            /*
            If the last chunk of data read doesn't fill the entire data byte array,
            new String(data) will print the new data plus whatever was left in the array from the previous loop.
            */
            int bytesRead;
            while ((bytesRead = in.read(data)) != -1) {
                System.out.print(new String(data, 0, bytesRead)); 
            }
        }
        catch(IOException e){
            System.out.println(e);
        }
    }

    
    public static void main(String[] args) {
        File f = new File("two.txt");
        writeFile(f);
        readFile(f);
    }
}
