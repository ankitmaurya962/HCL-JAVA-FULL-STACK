
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        try {

            Student s1 = new Student("Charlie", 17, 106);

            dao.addStudent(s1);

            System.out.println("Student added successfully");

        }
        catch (InvalidAgeException e) {

            System.out.println("Invalid age");

        }
        catch (SQLException e) {

            e.printStackTrace();

        }
    }
}
