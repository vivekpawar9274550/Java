package day4;

import java.util.Arrays;

public class DemoString {
    public static void main(String[] args) {
        String s1 = "welcome";
        String s2 = "welcome";
        System.out.println(s1==s2); //true - because comparing references 

        String n1 = new String("welcome");
        String n2 = new String("welcome");
        System.out.println(n1==n2); // false
        System.out.println(n1.equals(n2)); //true - compares teh values not references.

        //intern()
        String n3 = n1.intern();
        System.out.println(s1==n3); //true
        System.out.println(n1==n3); //false - n1 is reference to heap and n3 is poniting to the string literal pool

        String sentence = "hello how are you";
        String [] words = sentence.split(" ");
        System.out.println(Arrays.toString(words));

        sentence = String.join("-", words);
        System.out.println(sentence);
    }
}