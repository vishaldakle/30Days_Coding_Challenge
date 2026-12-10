package StringsInJava;

import java.util.Scanner;

public class RemoveAllSpacesFromString {
//    static String removeAllSpaces(String str){
//        String result = "";
//        for (int i = 0; i < str.length(); i++) {
//            char ch = str.charAt(i);
//
//            if (ch != ' ') {
//                result += ch;
//            }
//        }
//        return result;
//    }
//
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a string: ");
//        String str = sc.nextLine();
//
//        String output = removeAllSpaces(str);
//        System.out.println(output);

//    }

//    without using method

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();

        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch != ' ') {
                result = result + ch;

            }
        }

        System.out.println(result);
    }

}
