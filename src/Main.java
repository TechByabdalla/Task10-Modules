import management.Faculty;

public class Main {
    public static void main(String[] args) {
        Faculty f1 = new Faculty("Bachelor of  Computer Science");
        Faculty f2 = new Faculty("Bachelor  of Software Engineer");
        Faculty f3 = new Faculty("Bachelor of Information Technology ");

        System.out.println("\n Information about IUEA-management ( First module ): \n");
        f1.displayFacultyInfo();
        f2.displayFacultyInfo();
        f3.displayFacultyInfo();
    }
}
