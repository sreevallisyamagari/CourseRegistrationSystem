public class Course {

    private int courseId;
    private String courseName;
    private String instructor;
    private int duration;

    public Course(int courseId, String courseName,
            String instructor, int duration) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.duration = duration;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getDuration() {
        return duration;
    }
}