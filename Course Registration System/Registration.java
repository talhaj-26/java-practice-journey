import java.util.Date;
import java.util.Objects;

// Class Registration.
public class Registration {

    // Attributes of Registration.
    private Student student;
    private Course course;
    private Date registrationDate;
    private String status;





    // Constructor.
    public Registration() {
    }

    // Constructor with parameters.
    public Registration(Student student, Course course, Date registrationDate, String status) {
        this.student = student;
        this.course = course;
        this.registrationDate = registrationDate;
        this.status = status;
    }





    // Getters and Setters.
    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }





    // hashCode and equals methods.
    @Override
    public int hashCode() {
        return Objects.hash(
                student.getStudentId(),
                course.getCourseCode());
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
        final Registration registration = (Registration) obj;
        return Objects.equals(student.getStudentId(),
                registration.student.getStudentId())
                && Objects.equals(course.getCourseCode(),
                        registration.course.getCourseCode());
    }





    // toString method.
    @Override
    public String toString() {
        return "Registration{"
                + "student=" + student
                + ", course=" + course
                + ", registrationDate=" + registrationDate
                + ", status=" + status
                + '}';
    }

}
