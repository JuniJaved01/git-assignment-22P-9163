// GradeTracker creates students and prints their averages
public class GradeTracker {
    // Program starts here
    public static void main(String[] args) {
        // First student with three marks
        Student s1 = new Student("Ali", "22P-0001", new int[]{90, 80, 70});
        // Second student
        Student s2 = new Student("Sara", "22P-0002", new int[]{60, 75, 85});
        // Third student
        Student s3 = new Student("Hamza", "22P-0003", new int[]{95, 88, 92});
        // Print each student's name and average
        System.out.println(s1.name + ": " + s1.average());
        // Same for the second student
        System.out.println(s2.name + ": " + s2.average());
        // Same for the third student
        System.out.println(s3.name + ": " + s3.average());
    }
}