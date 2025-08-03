import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class StudentManagementSystem {

    private List<Student> studentList;
    private List<Course> courseList;
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        StudentManagementSystem sms = new StudentManagementSystem();

        while (true) {
            System.out.println("====== Select Option ========");
            System.out.println("1. Student Registration");
            System.out.println("2. Add Courses");
            System.out.println("3. Remove courses");
            System.out.println("4. View Students");
            System.out.println("5. Exit");
            System.out.println(" Enter your choice");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    sms.addStudent(sc);
                    break;

                case 2:
                    sms.addCourse(sc);
                    break;

                case 3:

                    sms.removeCourse(sc);
                    break;

                case 4:
                    sms.viewStudents();

                case 5:
                    System.out.println("Exiting, Thank you!!");
                    System.exit(0);
                    break;
            }
        }
    }

    public StudentManagementSystem() {
        studentList = new ArrayList<Student>();
        courseList = new ArrayList<Course>();

    }

    public void addStudent(Scanner sc) {


        System.out.println("Enter student id");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter student name");
        String name = sc.nextLine();

        System.out.println("Enter student contact information");
        String contactInfo = sc.nextLine();

        System.out.println("Enter student date of birth");
        String dateOfBirth = sc.nextLine();

        Student newStudent = new Student(id, name, contactInfo, dateOfBirth);

        studentList.add(newStudent);

        System.out.println("Student Added!!");

    }


    public void addCourse(Scanner sc) {


        System.out.println("Enter course name");
        String courseName = sc.nextLine();

        System.out.println("Enter course code");
        String courseCode = sc.nextLine();

        Course newCourse = new Course(courseName, courseCode);
        courseList.add(newCourse);

        System.out.println("Course added!!");
    }

    public void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students registered yet");
            return;

        } for (Student student : studentList) {
                System.out.println("Id" + " " + student.getId());
                System.out.println("Name" + " " + student.getName());
                System.out.println("Contact Information" + " " + student.getContactInfo());
                System.out.println("DOB" + " " + student.getDateOfBirth());
            }
        }

    public void removeCourse(Scanner sc){
        System.out.println("Enter course to remove: ");
        String code = sc.nextLine();

        boolean removed = courseList.removeIf(course -> course.getCourseCode().equals(code));
        if (removed){

            System.out.println("Removed successfully");

        } else {
            System.out.println("Course not found");
        }

    }

}
