import java.util.Scanner;

public class StudentGradeSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentService();

        while(true) {

            System.out.println("\n===== STUDENT GRADE MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Average Marks");
            System.out.println("7. Highest Marks");
            System.out.println("8. Lowest Marks");
            System.out.println("9. Summary Report");
            System.out.println("10. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    // Validation
                    if(marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100!");
                        break;
                    }

                    Student student = new Student(id, name, marks);

                    service.addStudent(student);

                    break;

                case 2:
                    service.displayStudents();
                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    service.searchStudent(searchId);

                    break;

                case 4:

                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();

                    service.updateMarks(updateId, newMarks);

                    break;

                case 5:

                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();

                    service.deleteStudent(deleteId);

                    break;

                case 6:
                    service.calculateAverage();
                    break;

                case 7:
                    service.highestMarks();
                    break;

                case 8:
                    service.lowestMarks();
                    break;

                case 9:
                    service.summaryReport();
                    break;

                case 10:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}