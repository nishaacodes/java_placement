// Creating a class
class Student {

    // Data members
    String name;
    int mark1, mark2, mark3;

    // Method to calculate total marks
    void calculateMarks() {
        int total = mark1 + mark2 + mark3;

        double average = total / 3.0;

        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);

        // Relational operator
        if (average >= 50) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Creating first object
        Student s1 = new Student();

        s1.name = "Arun";
        s1.mark1 = 80;
        s1.mark2 = 75;
        s1.mark3 = 90;

        // Calling method
        s1.calculateMarks();

        System.out.println("----------------");

        // Creating second object
        Student s2 = new Student();

        s2.name = "Priya";
        s2.mark1 = 40;
        s2.mark2 = 35;
        s2.mark3 = 45;

        s2.calculateMarks();
    }
}