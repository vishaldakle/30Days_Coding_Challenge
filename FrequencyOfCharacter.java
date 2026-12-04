package StringsInJava;

import java.util.Scanner;

public class FrequencyOfCharacter {

//    static int findFrequency(String str, char target){
//        int count = 0;
//
//        for (int i = 0; i < str.length(); i++) {
//            if (str.charAt(i) == target){
//                count++;
//            }
//
//            }
//        return count;
//        }
//
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a string here: ");
//        String str = sc.nextLine();
//
//        System.out.println("Enter a character here: ");
//        char ch = sc.next().charAt(0);
//
//        int result = findFrequency(str, ch);
//        System.out.println("frequancy of character: " + result);
//
//
//    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();

        System.out.println("Enter a character: ");
        char ch = sc.next().charAt(0);

        int count  =  0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ch) {
                count++;
            }
        }
        System.out.println("Frequency of character : " + count);
    }
}


