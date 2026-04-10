package day4;

import java.util.Arrays;

public class StringDemo {
    public static void main(String[] args) {

        System.out.println("Q1. ");
        // a. check if two string are anagram
        String s1 = "listen";
        String s2 = "silent";

        if (s1.length() != s2.length()) {
            System.out.println(s1 + " and " + s2 + " are not anagram");
        } else {
            char[] charArr1 = s1.toCharArray();
            char[] charArr2 = s2.toCharArray();

            Arrays.sort(charArr1);
            Arrays.sort(charArr2);

            if (Arrays.equals(charArr1, charArr2)) {
                System.out.println(s1 + " and " + s2 + " are anagram");
            } else {
                System.out.println(s1 + " and " + s2 + " are not anagram");
            }
        }

        // b. count number of uppercase , lowercase, digits and special case char in
        // string
        System.out.println("Q2. ");
        String s3 = "Hello, Welcome!! to CDac BDA course. PRN : 260240125023.";
        int upperCount = 0, lowerCount = 0, specialCount = 0, digitCount = 0;

        for (int i = 0; i < s3.length(); i++) {
            if (Character.isUpperCase(s3.charAt(i))) {
                upperCount++;
            } else if (Character.isLowerCase(s3.charAt(i))) {
                lowerCount++;
            } else if (Character.isDigit(s3.charAt(i))) {
                digitCount++;
            } else {
                specialCount++;
            }
        }

        System.out.println("Uppercase count : " + upperCount + "\nLowercase count : " + lowerCount + "\nDigit count : "
                + digitCount + "\nSpecial case count : " + specialCount);


               
        // c. Check if string is upper case
        System.out.println("Q3. "); 
        String s4 = "ABCDE";
        boolean flag = false;
        for (int i = 0; i < s4.length(); i++) {
            if (!Character.isUpperCase(s4.charAt(i))) {
                flag = true;
            }
        }
        if (flag == false) {
            System.out.println(s4 + " is in upper case");
        } else {
            System.out.println(s4 + " is Not in upper case");
        }

        // d. shift charchers of the string to left by 2
        System.out.println("Q4. ");
        String s5 = "ABCDEF";
        int n = 2;
        if (s5 == null || s5.isEmpty()) {
            System.out.println(s5);
        }
        int len = s5.length();
        n = n % len;
        System.out.println(s5.substring(n) + s5.substring(0, n));

        // e. Implement equals and equalsIgnoreCase methods[do not use in-built methods
        // of string
        System.out.println("Q5. ");
        String s6 = "digvijay";
        String s7 = "Digvijay";
        boolean flag1 = false;
        // equal
        if (s6.length() != s7.length()) {
            System.out.println("Not equal");
        } else {
            for (int i = 0; i < s6.length(); i++) {
                if (s6.charAt(i) != s7.charAt(i)) {
                    flag1 = false;
                }
            }
            if (flag1 == false) {
                System.out.println(s6 + " and "+ s7 + " are equal(using toLowerCase() method)");
            } else {
                System.out.println(s6 + " and "+ s7 + " are not equal(using toLowerCase() method)");
            }
        }

        // equalsIgnoreCase
        String s8 = "Hello";
        String s9 = "hello";
        boolean flag2 = false;
        String s8Lower = s8.toLowerCase();
        String s9Lower = s9.toLowerCase();

        for (int i = 0; i < s8Lower.length(); i++) {
            if (s8Lower.charAt(i) != s9Lower.charAt(i)) {
                System.out.println("Not equal");
                flag2 = true;
            }
        }
        if (flag2 == false) {
            System.out.println(s8 + " and " + s9 + " are equal(using toLowerCase() method)");
        } else {
            System.out.println(s8 + " and " + s9 + " are not equal(using toLowerCase() method)");
        }
    }
}
