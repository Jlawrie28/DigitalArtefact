import java.util.InputMismatchException;
import java.util.Scanner;

class Student
{
    String name;
    int grade;

    public Student(String name, int grade)
    {
        //object
        this.name = name;
        this.grade = grade;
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

public class studentTracker
{
    public static int addStudent(Student[] students, int studentCount, Scanner input)//Method that is case 1
    {
        if(studentCount == students.length)
        {
            System.out.println("You cannot add more than 10 Students");
            return studentCount;
        }

        System.out.println("Add Student");
        System.out.println("Enter student name:");
        input.nextLine();   
        String name = input.nextLine();     
        
        if(name.trim().isEmpty())
            {
            System.out.println("Name cannot be blank. Student not added.");
            return studentCount;
            }

        System.out.println("Enter student Grade:");
        int grade;                                                            
        try                                                                   
        {
            grade = input.nextInt();
            input.nextLine(); 
        }
        catch (InputMismatchException e)                                      
        {
            input.nextLine();
            System.out.println("Grade must be a whole number. Student not added.");
            return studentCount;
        }

        if (grade < 0 || grade > 100)                                         
        {
            System.out.println("Grade must be between 0 and 100. Student not added.");
            return studentCount;
        }

        students[studentCount] = new Student(name,grade);
        System.out.println("Student added successfully");
        return studentCount +1;
    }

    public static void viewStudents(Student[] students, int studentCount)//case 2 method
    {
        System.out.println("View students");
        for(int i = 0; i<studentCount; i++)
        {
            students[i].displayStudent();
        }
    }

    public static double calculateAverage (Student[]students, int studentCount) //method that in inside case 3
    {
        int total = 0;
        for(int i=0; i<studentCount; i++)
        {
            total = total + students[i].grade;
        }
        return(double) total/studentCount;
    }

    public static Student findHighest(Student[] students, int studentCount) // mothod for case 4 
    {
        Student highest = students[0];
        for(int i = 1; i<studentCount; i++)
        {
            if(students[i].grade > highest.grade)
            {
                highest = students[i];
            }
        }
        return highest;
    }

    public static int removeStudent(Student[] students, int studentCount, Scanner input) //method for case 5 
    {
        if(studentCount == 0)
        {
            System.out.println("There arnt any students to remove.");
            return studentCount;
        }
        System.out.println("Remove a Student");
        viewStudents(students, studentCount);
        System.out.println("Enter the name of the Student you want to remove");
        input.nextLine();
        String name = input.nextLine();

        int position = -1;
        for(int i=0; i<studentCount; i++)
        {
            if(students[i].name.equalsIgnoreCase(name))
            {
                position =i;
                break;
            }
        }
        if(position==-1)
        {
            System.out.println("Student not found");
            return studentCount;
        }
        for(int i = position; i< studentCount - 1; i++)
        {
            students[i] = students[i+1];
        }
        students[studentCount - 1] = null;
        System.out.println("Student removed succesfully");
        return studentCount -1;
    }
    public static void searchStudent(Student[] students, int studentCount, Scanner input) //method for case 6
        {
            if(studentCount == 0)
            {
                System.out.println("There are arnt any Students");
                return;
            }
            System.out.println("Search for a Student");
            System.out.println("Enter the name of the Student you want to find:");
            input.nextLine();
            String name = input.nextLine();

          boolean found = false;
            for(int i = 0; i<studentCount; i++)
            {
                if(students[i].name.equalsIgnoreCase(name))
                {
                    students[i].displayStudent();
                    found = true;
                }
            }
            if(!found)
            {
                System.out.println("Student not Found");
            }
        }
    
    
    public static void main(String[] args)
    {
        Student[] students = new Student[10]; //settting the array to have a max amount of 10 students and have 3 set already

        int studentCount = 3;

        students[0] = new Student("Jack", 75); 
        students[1] = new Student("Tristan", 52); 
        students[2] = new Student("Finn", 67); 

        Scanner input = new Scanner(System.in);
        int choice = 0;

        try
        {

        while (choice != 7)
        {
            System.out.println();
            System.out.println("What would you like to do?");
            System.out.println("1 - Add student");
            System.out.println("2 - View students");
            System.out.println("3 - Calculate average");
            System.out.println("4 - Find Highest grade");
            System.out.println("5 - Remove a student");
            System.out.println("6 - Search for student");
            System.out.println("7 - Exit");
            System.out.println();
            System.out.println("Enter selection");

            try
            {
                choice = input.nextInt();
            }
            catch (InputMismatchException e)
            {
                input.nextLine();
                choice = 0;
            }

            switch (choice)
            {
                case 1:
                    studentCount = addStudent(students, studentCount, input);
                    break;

                case 2:
                    
                    viewStudents(students, studentCount);
                    break;

                case 3:

                    System.out.println("Calculate Average");
                    if (studentCount == 0)                        
                    {
                        System.out.println("No students yet");
                        break;
                    }
                    double average = calculateAverage(students, studentCount);
                    System.out.println("Average grade: " + average);
                    break;

                case 4:

                    System.out.println("Find Highest Grade");
                    if (studentCount == 0)                        
                    {
                        System.out.println("No students yet");
                        break;
                    }
                    Student highest = findHighest(students, studentCount);
                    System.out.println("Highest grade: " + highest.grade);
                    System.out.println("Letter grade: " + highest.letterGrade());
                    System.out.println(highest.name + " achieved this grade"); 

                    break;

                case 5:
                    studentCount = removeStudent(students, studentCount, input);
                    break;

                case 6:
                    searchStudent(students, studentCount, input);
                    break;
                
                    case 7:

                    System.out.println("Goodbye!");
                    break;

                default:

                    System.out.println("Invalid choice");
            }
        }
    }
    finally
    {
        input.close();
    }
    }
}