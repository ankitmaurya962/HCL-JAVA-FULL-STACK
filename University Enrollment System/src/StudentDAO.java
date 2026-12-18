
import java.sql.*;

public class StudentDAO {

    public void addStudent(Student student) throws SQLException {

        String query = "INSERT INTO students (student_id, name, age) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());

            ps.executeUpdate();
        }
    }
    public void viewStudents() throws SQLException {
        try (Connection con = DBConnection.getConnection()){
            String query="SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            while(rs.next()){
                int id = rs.getInt("student_id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.println(id+" "+name+" "+age);
            }
        }
    }

    public void enrollCourse(Student student, String courseName) throws SQLException, CourseFullException {
        try (Connection con = DBConnection.getConnection()) {
            //check for student existence
            String studentQuery = "SELECT student_id FROM students WHERE student_id = ?";
            PreparedStatement ps = con.prepareStatement(studentQuery);
            ps.setInt(1, student.getStudentId());
            if (!ps.executeQuery().next()) {
                throw new SQLException("Student not found");
            }

            //check for course existence
            String capacityQuery = "Select capacity from courses WHERE course_name = ?";
            ps = con.prepareStatement(capacityQuery);
            ps.setString(1, courseName);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                throw new SQLException("Course not found");
            }
            int capacity = rs.getInt("capacity");

            //check course capacity
            String enrollCountQuery = "select count(*) from enrollments WHERE course_name = ?";
            ps = con.prepareStatement(enrollCountQuery);
            ps.setString(1, courseName);
            ResultSet rs2 = ps.executeQuery();
            rs2.next();
            int  enrollCount = rs2.getInt(1);
            if (enrollCount >= capacity) {
                throw new CourseFullException("Course is full");
            }

            //Enrolling course
            String enrollQuery = "INSERT INTO enrollments (student_id, course_name) VALUES (?, ?)";
            ps = con.prepareStatement(enrollQuery);
            ps.setInt(1, student.getStudentId());
            ps.setString(2, courseName);

            ps.executeUpdate();
            System.out.println("Course enrolled successfully");
        }
    }

    public void deleteStudent(int student_id) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {

            //delete from student table
            String findStudentQuery = "SELECT * FROM students WHERE student_id = ?";
            PreparedStatement ps = con.prepareStatement(findStudentQuery);
            ps.setInt(1, student_id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                throw new SQLException("Student not found");
            }
            int studentId = rs.getInt("student_id");
            String deleteStudentQuery = "DELETE FROM students WHERE student_id = ?";
            ps = con.prepareStatement(deleteStudentQuery);
            ps.setInt(1, student_id);
            ps.executeUpdate();

            //delete from Enrollments table
            String deleteStudentEnroll= "DELETE FROM enrollments WHERE student_id = ?";
            ps = con.prepareStatement(deleteStudentEnroll);
            ps.setInt(1, student_id);
            ps.executeUpdate();
            System.out.println("Student deleted successfully");
        }
    }
}
