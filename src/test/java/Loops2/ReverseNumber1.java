package Loops2;

import org.w3c.dom.ls.LSOutput;

public class ReverseNumber1 {
    public static void main(String[] args) {
        int number = 123456789;
        int reverse = 0;

        while (number != 0) {
            int digit = number % 10; //9
            number = number / 10; //12345678

            reverse = reverse * 10 + digit; //0*10+9
        }

        System.out.println(reverse);

    }


}
