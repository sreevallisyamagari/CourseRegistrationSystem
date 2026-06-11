import java.sql.*;

public class CourseDAO {

    public void addCourse(Course c) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO course VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, c.getCourseId());
            ps.setString(2, c.getCourseName());
            ps.setString(3, c.getInstructor());
            ps.setInt(4, c.getDuration());

            ps.executeUpdate();

            System.out.println("Course Added Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewCourses() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM course");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("course_id")
                                + " | "
                                + rs.getString("course_name")
                                + " | "
                                + rs.getString("instructor")
                                + " | "
                                + rs.getInt("duration"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void updateDuration(int id, int duration) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE course SET duration=? WHERE course_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, duration);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            System.out.println(rows + " row updated");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteCourse(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM course WHERE course_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(rows + " row deleted");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}