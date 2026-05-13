import java.util.ArrayList;

public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {

        // Check duplicate ID
        for(Student s : students) {
            if(s.getId() == student.getId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);

        System.out.println("Student Added Successfully!");
    }

    // Display All Students
    public void displayStudents() {

        if(students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        System.out.println("\n===== STUDENT LIST =====");

        for(Student s : students) {
            System.out.println(s);
        }
    }

    // Search Student
    public void searchStudent(int id) {

        for(Student s : students) {

            if(s.getId() == id) {
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Update Marks
    public void updateMarks(int id, double newMarks) {

        for(Student s : students) {

            if(s.getId() == id) {

                s.setMarks(newMarks);

                System.out.println("Marks Updated!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Delete Student
    public void deleteStudent(int id) {

        for(Student s : students) {

            if(s.getId() == id) {

                students.remove(s);

                System.out.println("Student Deleted!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Average Marks
    public void calculateAverage() {

        if(students.isEmpty()) {
            System.out.println("No Data Available!");
            return;
        }

        double sum = 0;

        for(Student s : students) {
            sum += s.getMarks();
        }

        double avg = sum / students.size();

        System.out.println("Average Marks: " + avg);
    }

    // Highest Marks
    public void highestMarks() {

        if(students.isEmpty()) {
            System.out.println("No Data Available!");
            return;
        }

        Student top = students.get(0);

        for(Student s : students) {

            if(s.getMarks() > top.getMarks()) {
                top = s;
            }
        }

        System.out.println("\nTop Scorer:");
        System.out.println(top);
    }

    // Lowest Marks
    public void lowestMarks() {

        if(students.isEmpty()) {
            System.out.println("No Data Available!");
            return;
        }

        Student low = students.get(0);

        for(Student s : students) {

            if(s.getMarks() < low.getMarks()) {
                low = s;
            }
        }

        System.out.println("\nLowest Scorer:");
        System.out.println(low);
    }

    // Summary Report
    public void summaryReport() {

        System.out.println("\n===== SUMMARY REPORT =====");

        displayStudents();

        calculateAverage();

        highestMarks();

        lowestMarks();
    }
}