package Loops2;

public class ReverseNumber {
    public static void main(String[] args) {
        int reverse = 0;
        int number = 12345;

        while (number != 0) {
            int digit = number % 10;

            reverse = reverse * 10 + digit;

            number = number / 10;

        }
        System.out.print(reverse);


    }
}
