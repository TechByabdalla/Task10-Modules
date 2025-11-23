package management;

public class Student {
    private String studentName;
    public String regNumber;

    public Student(String studentName, String regNumber) {
        this.studentName = studentName;
        this.regNumber = regNumber;
    }
    public void displayStudentInfo() {
        System.out.println("Student name: " + studentName + " , RegNumber: " + regNumber);
    }
}
