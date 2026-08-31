package Loops2;

public class PalindromeNumber {
    public static void main(String[] args) {
        int num = 121;       //121
        int original = num; //121
        int reverse = 0;    //0

        while (num != 0) {
            int digit = num % 10; //get thw digit
            num = num / 10; //remove the digit from num
            reverse = reverse * 10 + digit; //add the digit to reverse
        }
        System.out.println(reverse);

        if (reverse == original) {
            System.out.println("its palindrome");
        } else {
            System.out.println("its not palindrome");
        }
    }
}
