package Loops2;

public class ifElseLoginCondition {
    public static void main(String[] args) {
        boolean activeUser = true;
        boolean hasPermission = true;
        if (activeUser) {
            if (hasPermission) {
                System.out.println("Access Granted");
            } else {
                System.out.println("No permission");
            }
        } else {
            System.out.println("User Inactive");

        }
    }
}