public class Student {

    private int id;
    private String name;
    private double marks;

    // Constructor
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    // Setter
    public void setMarks(double marks) {
        this.marks = marks;
    }

    // Grade Calculation
    public String getGrade() {

        if(marks >= 90)
            return "A";

        else if(marks >= 75)
            return "B";

        else if(marks >= 50)
            return "C";

        else
            return "Fail";
    }

    // Display Student Details
    @Override
    public String toString() {

        return "ID: " + id +
                " | Name: " + name +
                " | Marks: " + marks +
                " | Grade: " + getGrade();
    }
}