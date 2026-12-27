package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.Exception.StudentNotFound;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDAO {
    private static final Logger logger = LogManager.getLogger(StudentDAO.class);

    void addStudent(Student student) throws SQLException {
        String addStudentQuery = "insert into students (student_id, name, age) values (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(addStudentQuery);
        ) {
            ps.setInt(1, student.getStudent_id());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());
            ps.executeUpdate();
            logger.info("Student added successfully. ID: {}",
                    student.getStudent_id());

        }
    }

    void deleteStudent(int student_id) throws SQLException {

        String deleteStudentQuery =
                "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(deleteStudentQuery)) {

            ps.setInt(1, student_id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                logger.warn("Student not found. ID: {}", student_id);
                throw new  StudentNotFound("Student not found. ID: " + student_id);
            } else {
                logger.info("Student deleted successfully. ID: {}", student_id);
            }
        }
    }

    void updateStudent(Student student) throws SQLException {
        String updateQuery = "update students set name = ?, age = ? where student_id = ?";
        String studentQuery = "SELECT student_id FROM students WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            //check for student existence
            PreparedStatement ps = con.prepareStatement(studentQuery);
            ps.setInt(1, student.getStudent_id());
            if (!ps.executeQuery().next()) {
                logger.warn("Student not found for update. ID: {}",
                        student.getStudent_id());
                throw new StudentNotFound("Student not found with ID: " + student.getStudent_id());
            }
            ps  = con.prepareStatement(updateQuery);
            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setInt(3, student.getStudent_id());
            ps.executeUpdate();
            logger.info("Student updated successfully. ID: {}",
                    student.getStudent_id());
        }
    }
}


