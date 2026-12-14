public class Student
{
    private String name;
    private int grade;

    public Student(String name, int grade)
    {
        //object
        this.name = name;
        this.grade = grade;
    }

    public String getName()
    {
        return name;
    }

    public int getGrade()
    {
        return grade;
    }

    //method
    public void displayStudent()
    {
        System.out.println(name + " - " + grade + "("+ letterGrade()+")");
    }
    public String letterGrade()
    {
        if(grade>=70)
        {
            return "A";
        }
        else if(grade>=60)
        {
            return "B";
        }
        else if (grade>=50)
        {
            return "C";
        }
        else if(grade>=40)
        {
            return "D";
        }
        else
        {
            return "F";
        }
    }
}
