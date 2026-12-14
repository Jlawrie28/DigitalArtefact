import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentTracker //runs menu and gets inputs
{
    public static int addStudent(Student[] students, int studentCount, Scanner input)//Method for case 1, adds student and their grade
    {
        if(studentCount == students.length)
        {
            System.out.println("You cannot add more than 10 Students");
            return studentCount;
        }

        System.out.println("Add Student");
        System.out.println("Enter student name:");
        input.nextLine();   //clears leftover inputs from menu
        String name = input.nextLine();     //this allows names with spaces to work
        
        if(name.trim().isEmpty()) //stops names being blank
            {
            System.out.println("Name cannot be blank. Student not added.");
            return studentCount;
            }

        System.out.println("Enter student Grade:");
        int grade;                                                            
        try                                                                   
        {
            grade = input.nextInt();
            input.nextLine();  //gets rid of anything types after grade
        }
        catch (InputMismatchException e)   //ensures grade is a number                                  
        {
            input.nextLine(); //clears leftover inputs 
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
        return studentCount +1; //returns new count
    }

    public static void viewStudents(Student[] students, int studentCount)//case 2 method, showing all students
    {
        System.out.println("View students");
        for(int i = 0; i<studentCount; i++)
        {
            students[i].displayStudent();
        }
    }

    public static double calculateAverage (Student[]students, int studentCount) //method for case 3, caclulating average grades from all students
    {
        int total = 0;
        for(int i=0; i<studentCount; i++)
        {
            total = total + students[i].getGrade();
        }
        return(double) total/studentCount;
    }

    public static Student findHighest(Student[] students, int studentCount) // method for case 4, finding the highest of all grades.
    {
        Student highest = students[0];
        for(int i = 1; i<studentCount; i++)
        {
            if(students[i].getGrade() > highest.getGrade())
            {
                highest = students[i];
            }
        }
        return highest;
    }

    public static int removeStudent(Student[] students, int studentCount, Scanner input) //method for case 5, removing a student.
    {
        if(studentCount == 0)
        {
            System.out.println("There arnt any students to remove.");
            return studentCount;
        }
        System.out.println("Remove a Student");
        viewStudents(students, studentCount); //shows list first to pick who you want to remove
        System.out.println("Enter the name of the Student you want to remove");
        input.nextLine(); //clears leftover from the menu
        String name = input.nextLine();

        int position = -1; //if its not found yet then it will minus 1
        for(int i=0; i<studentCount; i++)
        {
            if(students[i].getName().equalsIgnoreCase(name))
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
        for(int i = position; i< studentCount - 1; i++) //everyone afterthe person removed goes back one to fill the gap
        {
            students[i] = students[i+1];
        }
        students[studentCount - 1] = null; //clears the spacd
        System.out.println("Student removed succesfully");
        return studentCount -1;
    }
    public static void searchStudent(Student[] students, int studentCount, Scanner input) //method for case 6, for searchign student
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

          boolean found = false; //checks if the name matches
            for(int i = 0; i<studentCount; i++)
            {
                if(students[i].getName().equalsIgnoreCase(name))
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
        int choice = 0; //starts loop at 0

        try
        {

        while (choice != 7) //keeps looping until 7 is chosen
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
            catch (InputMismatchException e) //checking for if there is letters ans not number
            {
                input.nextLine(); //clears leftover so it doesnt loop forever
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
                    if (studentCount == 0)   //no highest if there is no students                      
                    {
                        System.out.println("No students yet");
                        break;
                    }
                    Student highest = findHighest(students, studentCount);
                    System.out.println("Highest grade: " + highest.getGrade());
                    System.out.println("Letter grade: " + highest.letterGrade());
                    System.out.println(highest.getName() + " achieved this grade"); 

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

                default: //for anything that isnt 1-7

                    System.out.println("Invalid choice");
            }
        }
    }
    finally
    {
        input.close(); //always runs at end
    }
    }
}