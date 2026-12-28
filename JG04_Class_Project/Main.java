
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] students = new Student[100];

        int count = 0;
        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // 1. Add Student
                case 1:

                    if (count == 100) {
                        System.out.println("Student array is full.");
                        break;
                    }

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (id <= 0) {
                        System.out.println("ID must be positive.");
                        break;
                    }

                    boolean duplicate = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].studentId == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Duplicate ID not allowed.");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    if (name.isBlank()) {
                        System.out.println("Name cannot be empty.");
                        break;
                    }

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    if (dept.isBlank()) {
                        System.out.println("Department cannot be empty.");
                        break;
                    }

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                        break;
                    }

                    students[count] = new Student(id, name, dept, marks);
                    count++;

                    System.out.println("Student added successfully.");
                    break;


                // 2. Display All Students
                case 2:

                    if (count == 0) {
                        System.out.println("No student records available.");
                        break;
                    }

                    System.out.println("===== STUDENT DETAILS =====");

                    for (int i = 0; i < count; i++) {
                        students[i].displayDetails();
                        System.out.println("--------------------");
                    }

                    break;


                // 3. Search Student
                case 3:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {

                        if (students[i].studentId == searchId) {

                            System.out.println("Student found:");
                            students[i].displayDetails();

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }

                    break;


                // 4. Update Marks
                case 4:

                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();

                    found = false;

                    for (int i = 0; i < count; i++) {

                        if (students[i].studentId == updateId) {

                            System.out.print("Enter New Marks: ");
                            double newMarks = sc.nextDouble();

                            if (newMarks < 0 || newMarks > 100) {
                                System.out.println("Invalid marks.");
                            } else {
                                students[i].marks = newMarks;

                                System.out.println("Marks updated successfully.");
                                System.out.println("Updated Marks: "
                                        + students[i].marks);
                            }

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }

                    break;


                // 5. Find Topper
                case 5:

                    if (count == 0) {
                        System.out.println("No student records available.");
                        break;
                    }

                    Student topper = students[0];

                    for (int i = 1; i < count; i++) {

                        if (students[i].marks > topper.marks) {
                            topper = students[i];
                        }
                    }

                    System.out.println("===== TOPPER DETAILS =====");
                    topper.displayDetails();

                    break;


                // 6. Display Passed Students
                case 6:

                    found = false;

                    System.out.println("===== PASSED STUDENTS =====");

                    for (int i = 0; i < count; i++) {

                        if (students[i].marks >= 40) {

                            System.out.println("Student ID: "
                                    + students[i].studentId);

                            System.out.println("Name: "
                                    + students[i].studentName);

                            System.out.println("Marks: "
                                    + students[i].marks);

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No students have passed.");
                    }

                    break;


                // 7. Exit
                case 7:

                    System.out.println("Exiting Student Record Management System.");
                    System.out.println("Thank you!");

                    break;


                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}
