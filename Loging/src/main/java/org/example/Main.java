package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.Exception.GlobalExceptionHandler;
import org.example.Exception.InvalidInputException;
import org.example.Exception.StudentNotFound;

import java.sql.SQLException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    static void main(){
        Scanner sc = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();
        int choice = 0;

        try{
            while(choice != 4){
                System.out.println("Select operation to perform");
                System.out.println("1. Add student");
                System.out.println("2. Remove student");
                System.out.println("3. Update student");
                System.out.println("4. Quit");

                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        logger.info("User selected Add Student");
                        System.out.println("Enter student ID");
                        int student_id = sc.nextInt();
                        System.out.println("Enter student name");
                        String name = sc.next();
                        System.out.println("Enter student age");
                        int age = sc.nextInt();

                        Student s1 = new Student(student_id, name, age);
                        studentDAO.addStudent(s1);
                        break;

                    case 2:
                        logger.info("User selected Remove Student");
                        System.out.println("Enter student ID");
                        student_id = sc.nextInt();
                        studentDAO.deleteStudent(student_id);
                        break;
                    case 3:
                        logger.info("User selected Update Student");
                        System.out.println("Enter student ID");
                        student_id = sc.nextInt();
                        System.out.println("Enter student name");
                        name = sc.next();
                        System.out.println("Enter student age");
                        age = sc.nextInt();
                        Student s2 = new Student(student_id, name, age);
                        studentDAO.updateStudent(s2);
                        break;
                    case 4:
                        logger.info("User selected Quit");
                        break;
                    default:
                        logger.info("Invalid choice");
                        System.out.println("Wrong choice");
                        throw new InvalidInputException("Invalid choice");

                }
            }
        }catch(Exception e){
            GlobalExceptionHandler.handle(e);
        } finally{
            sc.close();
        }
    }
}
