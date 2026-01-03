import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input name
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Input marks
        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        String grade;

        // Grade logic
        if (marks >= 90 && marks <= 100) {
            grade = "A";
        }
        else if (marks >= 75 && marks <= 89) {
            grade = "B";
        }
        else if (marks >= 60 && marks <= 74) {
            grade = "C";
        }
        else if (marks >= 0 && marks < 60) {
            grade = "Fail";
        }
        else {
            grade = "Invalid Marks";
        }

        // Final output
        System.out.println("Hello " + name + ", your grade is " + grade);

        sc.close();
    }
}
