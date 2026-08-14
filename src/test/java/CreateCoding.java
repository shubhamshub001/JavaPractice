public class CreateCoding {

    static String name = "Shubham";
    static int age = 32;
    static int Salary = 130000;

    public static boolean isDesignation(String designation) {
        if (designation.equals("Automation Test Engineer")) {
            return true;
        }
        return false;
    }


    public static void main(String[] args) {

        System.out.println("name of a person :" + name);
        System.out.println("age of a person: " + age);
        System.out.println("salary of a person: " + Salary);
        CreateCoding obj = new CreateCoding();
        System.out.println(obj.isDesignation("Automation Test Engineer"));
/*String objectt= String.valueOf(obj.isDesignation("Automation Test Engineer"));
        System.out.println(objectt);*/
    }

}
