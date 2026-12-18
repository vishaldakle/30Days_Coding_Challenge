package PatternPrintting;

public class InvertedPyramidPattern {
    public static void main(String[] args) {
        int n  = 4;

        for (int row = 1; row <= 4 ; row++) {

//            for space
            for (int col = 1; col <= row -1; col++) {
                System.out.print("        ");
            }
            for (int col = 1; col <= 2*n-2*row+1 ; col++) {
                System.out.print("Vishal  ");
            }
            System.out.println();
        }
    }
}
