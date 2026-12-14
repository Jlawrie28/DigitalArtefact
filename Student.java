public class Student //stores a student, name and grade are private so they cant be changed
{
    private String name;
    private int grade;

    public Student(String name, int grade)
    {
        this.name = name;
        this.grade = grade;
    }

    public String getName() //getter so that other classed can read name/grade
    {
        return name;
    }

    public int getGrade()
    {
        return grade;
    }

    public void displayStudent()//prints the student name
    {
        System.out.println(name + " - " + grade + "("+ letterGrade()+")");
    }
    public String letterGrade() //this works out the lettered grade, from top to bottom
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
