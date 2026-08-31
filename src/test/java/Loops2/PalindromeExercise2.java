package Loops2;

public class PalindromeExercise2 {
    public static void main(String[] args) {
        int number = 143435321;
        int original = number;
        int reverse = 0;

        while (number != 0) {
            int digit = number % 10; //get the last number
            number = number / 10; //remove the digit from number
            reverse = reverse * 10 + digit; //it will add the digit to reverse
        }
        System.out.println(reverse);
        if (original == reverse) {
            System.out.println("it is a palindrome number.");
        } else {
            System.out.println("it is not a palindrome number.");
        }
    }
}
