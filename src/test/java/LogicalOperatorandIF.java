/*Experience >= 3 years
        AND
Java knowledge = true*/

public class LogicalOperatorandIF {

    public static void main(String[] args) {
        int Experience = 4;
        boolean javaKnowledge = true;

        if (Experience > 3 && javaKnowledge) {
            System.out.println("Eligible for an interview");
        } else {
            System.out.println("Not Eligible");
        }
    }
}
