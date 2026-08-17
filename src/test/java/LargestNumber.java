public class LargestNumber {
    public static void main(String[] args) {
        int a = 20;
        int b = 50;
        int c = 30;
        if (a > b && a > c) {
            System.out.println("Largest number is a");
        } else if (b > a && b > c) {
            System.out.println("Largest number is b");
        } else if (c > b && c > a) {
            System.out.println("Largest number is c");
        }
    }
}
