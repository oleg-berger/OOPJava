package task1;

public class TestCourse {

    public static void main(String[] args) {
        CourseClass java = new CourseClass("Java", 96, 5);
        CourseClass assembly = new CourseClass("Assembly", 128, 5);

        //normal case
        check("name equal java", java.getName().equals("Java"));
        check("Duration in hour equal 128", assembly.getDurationInHour() == 128);
        check("Credits equal ", assembly.getCredits() == 5);
        check("Id is different", java.getId() != assembly.getId());

        University aitu = new University();
        //boundary case
        check("Average credits equal 0", aitu.getAverageCredit() == 0);
        //normal case
        aitu.addCourse(java);
        check("Possible find by id", aitu.searchById(java.getId()).equals(java));
        
        aitu.removeById(1);
        check("Remove is sucess", aitu.searchById(java.getId()) == null);



        try
        {
            java.setCredits(-5);
            check("Negative credits", false);
        }
        catch(IllegalArgumentException e)
        {
            check("Negative credits", true);
        }
    }


    static void check(String name, boolean ok)
    {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
