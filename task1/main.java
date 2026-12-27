package task1;

import java.util.ArrayList;
import java.util.List;

public class main {
    

    
    public static void main(String[] args) {

        University aitu = new University();

        CourseClass OOPJava = new CourseClass("Object oriented programming");
        CourseClass Assembly = new CourseClass("Assembly", 96, 5);


        System.out.println(OOPJava +  "\n" + Assembly);

        System.out.println(aitu.getAverageCredit());
        System.out.println(aitu.getMaxCredits());

        aitu.addCourse(OOPJava);
        aitu.addCourse(Assembly);



        System.out.println(aitu.searchById(2));


        aitu.removeById(1);


        System.out.println(aitu.searchById(1));
        Assembly.getName();
        OOPJava.setDurationInHour(124);
        OOPJava.setCredits(5);


        OOPJava.EnrollStudent("Suleiman Sanzhar");
        OOPJava.EnrollStudent("Berezin Oleg");
        OOPJava.EnrollStudent("Zhongarbay Assylzhan");

        OOPJava.removeStudent(1);
        OOPJava.ShowAllStudent();
    }
}
