package StringsInJava;

import java.util.Scanner;

// how to get of the string without length() method
public class getStringLength {
    public static void main(String[] args) {

//        String str = "Vishal";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Your String: ");
        String str = sc.nextLine();

        int count = 0;
        char[] charArray = str.toCharArray();

        for (char ch : charArray){
            count++;
        }
        System.out.println( "String length is: " + count);
    }
}
