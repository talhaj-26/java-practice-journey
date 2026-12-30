import java.util.Objects;

// Class Course.
public class Course {

    // Fields of Course.
    private String courseCode;
    private String courseName;
    private int credit;
    private int maximumSeat;
    private String semester;





    // Constructor of Course.
    public Course() {
    }

    // Constructor of Course with parameters.
    public Course(String courseCode, String courseName, int credit, int maximumSeat, String semester) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credit = credit;
        this.maximumSeat = maximumSeat;
        this.semester = semester;
    }





    // Getters and Setters.
    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public int getMaximumSeat() {
        return maximumSeat;
    }

    public void setMaximumSeat(int maximumSeat) {
        this.maximumSeat = maximumSeat;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }





    // toString method.
    @Override
    public String toString() {
        return "Course{"
                + "courseCode=" + courseCode
                + ", courseName=" + courseName
                + ", credit=" + credit
                + ", maximumSeat=" + maximumSeat
                + ", semester=" + semester
                + '}';
    }





    // hashCode and equals methods.
    @Override
    public int hashCode() {
        return Objects.hash(courseCode);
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
        final Course other = (Course) obj;
        return Objects.equals(this.courseCode, other.courseCode);
    }

}