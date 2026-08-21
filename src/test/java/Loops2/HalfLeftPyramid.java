package Loops2;

public class HalfLeftPyramid {
    public static void main(String[] args) {
        for (int row = 1; row <= 5; row++) {  //it will controld Rows
            for (int col = 1; col <= row; col++) {  //it will controls "*" stars and Number of stars equals to Rows.
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
