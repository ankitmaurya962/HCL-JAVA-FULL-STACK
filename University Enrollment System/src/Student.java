import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private int studentID;
    private List<String> enrolledCourses = new ArrayList<>();
    static int studentCount;

    public Student(String name, int age, int studentId) throws InvalidAgeException {
        super(name, age);
        this.studentID = studentId;
        studentCount++;
    }
    public int getStudentId() {
        return studentID;
    }
    public List<String> getEnrolledCourses() {
        return enrolledCourses;
    }
    public void enrollStudent(Course course, int enrolledCount)
            throws CourseFullException {

        if (enrolledCount >= course.getCapacity()) {
            throw new CourseFullException("Course is full");
        }

        enrolledCourses.add(course.getCourseName());
    }


    @Override
    public String getDetails(){
        return "Student ID:" + studentID
                +"Student Age:" + getAge();
    }

    class Course{
        private String courseName;
        private int capacity;
        public Course(String courseName, int capacity){
            this.courseName = courseName;
            this.capacity = capacity;
        }
        public String getCourseName(){
            return courseName;
        }
        public int getCapacity(){
            return capacity;
        }
    }

}
