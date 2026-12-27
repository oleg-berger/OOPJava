package task1;

import java.util.ArrayList;
import java.util.List;

public class CourseClass {
    private static int counter = 0;
    private final int id;
    private String name;
    private int DurationInHour;
    private int credits;
    private List<String> Students = new ArrayList<>();
    
    
    
    public CourseClass(String name)
    {
        this(name, 96, 1);
    }

    public CourseClass(String name, int DurationInHour, int credits)
    {
        this.id = ++counter;
        this.name = name;
        setCredits(credits);
        setDurationInHour(DurationInHour);
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public void setDurationInHour(int DurationInHour)
    {
        if(DurationInHour <= 0)
            throw new IllegalArgumentException();

        this.DurationInHour = DurationInHour;
    }

    public int getDurationInHour()
    {
        
        return DurationInHour;
    }

    public int getId()
    {
        return id;
    }

    public void setCredits(int credits)
    {
        if(credits <= 0)
            throw new IllegalArgumentException();


        this.credits = credits;
    }

    public int getCredits()
    {
        return credits;
    }

    @Override
    public String toString()
    {
        return "ID " + id + " " + "Name " + name + " " + "Credits " + credits + " "
        + "Duration " + DurationInHour + " " + "hour";
    }

    public void EnrollStudent(String StudentName)
    {
        Students.add(StudentName);
    }

    public void removeStudent(int id)
    {
        if (id <= 0 || id >= Students.size()) {
            throw new IllegalArgumentException();
        }
        Students.remove(id);

    }
    public void removeStudent(String StudentName)
    {
        Students.remove(StudentName);
    }

  public void ShowAllStudent()
{
    for (String student : Students) {
        System.out.println(student);
    }
    
}
}



