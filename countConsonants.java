package StringsInJava;

import java.util.Scanner;

public class countConsonants {

    static int countConsonant(String str){
      int count = 0;
      str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);


            if ((ch >= 'a' && ch <= 'z') &&  ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {

                count ++;

            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your string here: ");
        String str = sc.nextLine();

        System.out.println( "Number of counsonant are: " + countConsonant(str));


    }
}
