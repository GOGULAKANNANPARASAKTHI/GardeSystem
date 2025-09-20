public class GradeSystem {
    public static void main(String[] args) {
        // Student names
        String[] students = {"Alice", "Bob", "Charlie", "Diana", "Ethan"};

        // Marks for each student (out of 100)
        int[] marks = {85, 72, 90, 67, 58};

        // Array to hold grades
        char[] grades = new char[students.length];

        // Calculate grades based on marks
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] >= 90) {
                grades[i] = 'A';
            } else if (marks[i] >= 80) {
                grades[i] = 'B';
            } else if (marks[i] >= 70) {
                grades[i] = 'C';
            } else if (marks[i] >= 60) {
                grades[i] = 'D';
            } else {
                grades[i] = 'F';
            }
        }

        // Display student names, marks, and grades
        System.out.println("Student Grade System");
        System.out.println("--------------------");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i] + ": Marks = " + marks[i] + ", Grade = " + grades[i]);
        }
    }
}
