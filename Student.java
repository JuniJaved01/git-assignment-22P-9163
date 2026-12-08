// Student class stores one student's data
public class Student {
    // Student's name
    String name;
    // Student's roll number
    String rollNo;
    // Marks in three subjects
    int[] marks;

    // Constructor runs when a new Student is created
    public Student(String name, String rollNo, int[] marks) {
        // Save the name given to the constructor
        this.name = name;
        // Save the roll number
        this.rollNo = rollNo;
        // Save the marks array
        this.marks = marks;
    }

    // Calculates the average of all marks
    public double average() {
        // Running total starts at zero
        int sum = 0;
        // Visit every mark one by one
        for (int m : marks) {
            // Add this mark to the total
            sum += m;
        }
        // Total divided by count; (double) avoids integer division
        return (double) sum / marks.length;
    }

    // Converts the average into a letter grade
    public String grade() {
        // Get the average once and reuse it
        double avg = average();
        // A cut-off line; Task 3 changes this exact line

        if (avg >= 90) return "A";

        // B for 70 and above
        if (avg >= 70) return "B";
        // C for 60 and above
        if (avg >= 60) return "C";
        // Anything lower is F
        return "F";
    }
}