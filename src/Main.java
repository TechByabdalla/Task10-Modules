import courses.Course;
import management.Faculty;
import management.Student;

public class Main {
    public static void main(String[] args) {
        Faculty f1 = new Faculty("Bachelor of  Computer Science");
        Faculty f2 = new Faculty("Bachelor  of Software Engineer");
        Faculty f3 = new Faculty("Bachelor of Information Technology ");

        System.out.println("\n Information about IUEA-management ( First module ): \n");
        f1.displayFacultyInfo();
        f2.displayFacultyInfo();
        f3.displayFacultyInfo();

        Student s1 = new Student("Manual Makroon", "22/1234/BSCS");
        Student s2 = new Student("Abdirahman Majidho", "24/8934/BSSE");
        Student s3 = new Student("Yusuf Gani", "23/1494/BIT");

        System.out.println("\n Information About Course-management ( second module ) : \n");
        s1.displayStudentInfo();
        s2.displayStudentInfo();
        s3.displayStudentInfo();

        Course java = new Course("Java", 300);

        java.displayCourseInfo();



    }
}
