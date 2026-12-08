package StringsInJava;

import java.util.Scanner;

public class ReverseString {
//Using method
//    static String reverseString(String str) {
//        String reversed = " ";
//        int len = str.length();
//        for (int i = len-1; i >= 0 ; i--) {
//            reversed = reversed + str.charAt(i);
//        }
//        return reversed;
//    }
//    public static void main(String[] args) {
//        String str = "Vishal";
//        System.out.println(reverseString(str));
//    }



//    without method
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String str = sc.nextLine();

     String reverse = "";
//     int len = str.length();

    for (int i = str.length()-1 ; i >= 0 ; i--) {
        char ch = str.charAt(i);
        reverse = reverse + ch;

    }
    System.out.println(reverse);
}

}
