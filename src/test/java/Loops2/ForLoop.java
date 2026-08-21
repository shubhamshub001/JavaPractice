package Loops2;

public class ForLoop {
    public static void main(String[] args) {
//printing 1 to 10 numbers
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
//printing 10 to 1 numbers
        for (int j = 10; j >= 1; j--) {
            System.out.println(j);

        }
//even numbers from 0 to 50
        for (int k = 0; k <= 48; k += 2) {
            System.out.println(k);
        }
//calculate the sum of numbers from 1 to 100
        int sum = 0;
        for (int l = 1; l <= 100; l++) {
            sum = sum + l;
            System.out.println(sum);

        }
//Print multiplication table of 5
        for (int m = 1; m <= 10; m++) {
            System.out.println("5x" + m + "=" + (5 * m));
        }
//Output
        int summ = 0;

        for (int i = 1; i <= 5; i++) {

            if (i % 2 == 0) {
                summ = summ + i;
            }
        }

        System.out.println(summ);
    }

}
