import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of operations: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            String operation = sc.next();

            try {

                switch (operation) {

                    case "ADD":
                        String name = sc.next();
                        int age = sc.nextInt();
                        int studentId = sc.nextInt();

                        Student student =
                                new Student(name, age, studentId);

                        dao.addStudent(student);

                        System.out.println("Student added successfully");
                        break;

                    case "ENROLL":
                        int id = sc.nextInt();
                        String courseName = sc.next();

                        Student s = new Student("Temporary", 18, id);

                        dao.enrollCourse(s, courseName);
                        break;

                    case "VIEW_ALL":
                        dao.viewStudents();
                        break;

                    default:
                        System.out.println("Invalid operation");
                }

            } catch (InvalidAgeException e) {
                System.out.println("Invalid age");

            } catch (CourseFullException e) {
                System.out.println("Course is full");

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }

        sc.close();
        try {
            dao.deleteStudent(102);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
