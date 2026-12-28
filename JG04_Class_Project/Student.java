
class Student {

    public int studentId;
    public String studentName;
    public String department;
    public double marks;

    // No-argument constructor
    public Student() {
        studentId = 0;
        studentName = "";
        department = "";
        marks = 0;
    }

    // Parameterized constructor
    public Student(int id, String name, String dept, double marks) {
        this.studentId = id;
        this.studentName = name;
        this.department = dept;
        this.marks = marks;
    }

    // Display student details
    public void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);

        if (marks >= 40) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
    }
}
