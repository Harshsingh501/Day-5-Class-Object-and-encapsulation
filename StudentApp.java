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
        this.gpa = gpa;
    }
}

public class StudentApp {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.setStudentId(101);
        s1.setName("Harsh");
        s1.setGpa(3.5);

        System.out.println(s1.getStudentId());
        System.out.println(s1.getName());
        System.out.println(s1.getGpa());
    }
}