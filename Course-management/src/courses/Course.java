package courses;

public class Course {
    private String courseName;
    private int Fees;

    public Course(String courseName, int Fees) {
        this.courseName = courseName;
        this.Fees = Fees;
    }

    public void displayCourseInfo() {
        System.out.println("Course Name : " + courseName + " , The fees per/semester: " + Fees);
    }
}
