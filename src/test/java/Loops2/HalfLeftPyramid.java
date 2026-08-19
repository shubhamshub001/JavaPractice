public class HalfLeftPyramid {
    public static void main(String[] args) {
        for (int row = 1; row <= 5; row++) {  //it will controld Rows
            for (int col = 1; col <= row; col++) {  //it will controls "*" stars
                System.out.print("*");
            }
            System.out.println();  //note:Number of stars equals to Row number
        }
    }
}
