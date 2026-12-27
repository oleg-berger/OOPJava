package task1;

public class University {

    private CourseClass[] courses= new CourseClass[6];


   public double getAverageCredit()
    {
    int count = 0;
    int sum = 0;

    for(int i = 0; i < courses.length; i++)
    {
        if(courses[i] == null)
        {
            continue;
        }

        count++;
        sum += courses[i].getCredits();
    }

    if(count == 0)
    {
        return 0;
    }

    return (double) sum / count;
    }


    public int getMaxCredits()
    {
        int max = 0;

        for(int i = 0; i < courses.length; i++)
        {
            if(courses[i] == null)
            {
                continue;
            }

            if(courses[i].getCredits() > max)
            {
                max = courses[i].getCredits();
            }
    }

        return max;
    }
    public void addCourse(CourseClass course)
    {
        for(int i = 0; i < courses.length; i++)
        {
            if(courses[i] == null)
            {
                courses[i] = course;
                return ;
            }
            
        }
        System.out.println("University is full");
    }

    public void removeById(int id)
    {

        for(int i = 0; i < courses.length; i++)
        {
            if(courses[i] == null)
            {
                continue;
            }

            if(courses[i].getId() == id)
            {
                courses[i] = null;
                return ;
            }
        }
    }

    public CourseClass searchById(int id)
    {
        for(int i = 0; i < courses.length; i++)
        {

            if(courses[i] == null)
            {
                continue;
            }

            if(courses[i].getId() == id)
            {
                return courses[i];
            }
        }

        return null;
    }
}
