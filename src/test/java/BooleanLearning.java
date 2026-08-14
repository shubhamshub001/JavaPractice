public class BooleanLearning {

    public boolean isAutomationTester(String designation) {
        if (designation.equals("Automation Tester")) {
            return true;
        }
        return false;
    }

    public boolean isMarried(String marry) {
        if (marry.equals("Married")) {
            return true;
        }
        return false;

    }

    public boolean isLearningJAVA(String javaLearning){

        if(javaLearning.equals("Learning Java")){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        BooleanLearning obj = new BooleanLearning();
        System.out.println(obj.isAutomationTester("Automation Tester"));
        System.out.println(obj.isLearningJAVA("Learning Python"));
        System.out.println(obj.isMarried("Married"));
    }
}