package StringsInJava;

import java.util.Scanner;

public class PalindromString {
//    without method
//public static void main(String[] args) {
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter a string: ");
//    String str = sc.nextLine();
//
//    String reverse = "";
//
//    for (int i = str.length()-1; i >= 0; i--) {
//        char ch = str.charAt(i);
//        reverse = reverse + ch;
//
//    }
//    if (str.equals(reverse)) {
//        System.out.println(str + " is a palindrom");
//
//    }else{
//        System.out.println(str + " is not a palindrom");
//    }
//}


//    using method


    static boolean checkPalindrom(String str){
        String reverse = "";

        for (int i = str.length()-1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        return str.equals(reverse);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();

        if (checkPalindrom(str)) {
            System.out.println("Palindrom String");

        }else  {
            System.out.println("Not Palindrom");
        }
    }
}
