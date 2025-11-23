package management;

public class Faculty {
    private String facultyName;

    public Faculty(String facultyName) {
        this.facultyName = facultyName;
    }

    public void displayFacultyInfo() {
        System.out.println("Faculty of : " + facultyName);
    }
}
