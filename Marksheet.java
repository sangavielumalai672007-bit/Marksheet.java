import java.util.Scanner;

class Student {
    int roll;
    String name;
    int m1, m2, m3;
    int total;
    double average;
    String grade;

    void getData() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Roll No:");
        roll = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name:");
        name = sc.nextLine();

        System.out.println("Enter Marks for 3 Subjects:");
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
    }

    void calculate() {
        total = m1 + m2 + m3;
        average = total / 3.0;

        if(average >= 90)
            grade = "A";
        else if(average >= 75)
            grade = "B";
        else if(average >= 50)
            grade = "C";
        else
            grade = "Fail";
    }

    void display() {
        System.out.println("\n----- MARKSHEET -----");
        System.out.println("Roll No: " + roll);
        System.out.println("Name: " + name);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}

public class MarksheetProgram {
    public static void main(String[] args) {
        Student s = new Student();
        s.getData();
        s.calculate();
        s.display();
    }
}