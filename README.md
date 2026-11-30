# DigitalArtefact
Digital Artefact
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
        System.out.println(name + " - " + grade);
    }
}

public class studentTracker1
{
    public static void main(String[] args)
    {
        Student[] students = new Student[10]; // NEW

        int studentCount = 3;

        students[0] = new Student("Jack", 75); // NEW
        students[1] = new Student("Tristan", 52); // NEW
        students[2] = new Student("Finn", 67); // NEW

        Scanner input = new Scanner(System.in);
        int choice = 0;

        while (choice != 5)
        {
            System.out.println();
            System.out.println("What would you like to do?");
            System.out.println("1 - Add Student");
            System.out.println("2 - View Students");
            System.out.println("3 - Calculate Average");
            System.out.println("4 - Find Highest Grade");
            System.out.println("5 - Exit");
            System.out.println();
            System.out.println("Enter selection");

            choice = input.nextInt();

            switch (choice)
            {
                case 1:

                    if (studentCount == 10)
                    {
                        System.out.println("You cannot add any more than 10 students");
                        break;
                    }

                    System.out.println("Add Student");
                    System.out.println("Enter student name:");
                    String name = input.next();

                    System.out.println("Enter student grade:");
                    int grade = input.nextInt();

                    students[studentCount] = new Student(name, grade); // NEW
                    studentCount++;

                    System.out.println("Student added successfully.");
                    break;

                case 2:

                    System.out.println("View Students");

                    for (int i = 0; i < studentCount; i++)
                    {
                        System.out.println(students[i].name + " - " + students[i].grade); // NEW
                    }
                    break;

                case 3:

                    System.out.println("Calculate Average");

                    int total = 0;

                    for (int i = 0; i < studentCount; i++)
                    {
                        total = total + students[i].grade; // NEW
                    }

                    double average = (double) total / studentCount;

                    System.out.println("Average grade: " + average);
                    break;

                case 4:

                    System.out.println("Find Highest Grade");

                    int highestGrade = students[0].grade; // NEW
                    String highestStudent = students[0].name; // NEW

                    for (int i = 1; i < studentCount; i++)
                    {
                        if (students[i].grade > highestGrade) // NEW
                        {
                            highestGrade = students[i].grade; // NEW
                            highestStudent = students[i].name; // NEW
                        }
                    }

                    System.out.println("Highest grade: " + highestGrade);
                    System.out.println("Student: " + highestStudent); // NEW

                    break;

                case 5:

                    System.out.println("Goodbye!");
                    break;

                default:

                    System.out.println("Invalid choice");
            }
        }

        input.close();
    }
}
