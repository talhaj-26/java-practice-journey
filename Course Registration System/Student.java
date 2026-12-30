import java.util.Objects;

// Class Student.
public class Student {

    // Fields of the class.
    private int studentId;
    private String name;
    private String course;
    private double cgpa;
    private int completedCredits;





    // Constructor
    public Student() {
    }

    // Constructor with parameters
    public Student(int studentId, String name, String course, double cgpa, int completedCredits) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.cgpa = cgpa;
        this.completedCredits = completedCredits;
    }




    // toString method.
    @Override
    public String toString() {
        return "Student{"
                + "studentId=" + studentId
                + ", name=" + name
                + ", course=" + course
                + ", cgpa=" + cgpa
                + ", completedCredits=" + completedCredits
                + '}';
    }





    // hashCode and equals methods.
    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    // hashCode and equals methods.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Student other = (Student) obj;
        return this.studentId == other.studentId;
    }





    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public int getCompletedCredits() {
        return completedCredits;
    }

    public void setCompletedCredits(int completedCredits) {
        this.completedCredits = completedCredits;
    }

}
