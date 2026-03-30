class Student {

    private int studentId;
    private String name;
    private double gpa;

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

   
    public void setGpa(double gpa) {

        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("Invalid GPA! Must be between 0.0 and 4.0");
            return; 
        }

        this.gpa = gpa;
    }
}


public class StudentValidationApp {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.setGpa(3.8);
        System.out.println("GPA: " + s1.getGpa());

      
        s1.setGpa(5.5);  

        System.out.println("Final GPA: " + s1.getGpa());
    }
}
