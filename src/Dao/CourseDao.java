package Dao;

import controller.DatabaseConnection;
import model.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDao {

    // Menampilkan semua data
    public List<Course> getAllCourses() {

        List<Course> list = new ArrayList<>();

        String query = "SELECT * FROM courses";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Course course = new Course();

                course.setCourseID(rs.getInt("courseID"));
                course.setCode(rs.getString("code"));
                course.setName(rs.getString("name"));
                course.setSks(rs.getInt("sks"));
                course.setSemester(rs.getInt("semester"));

                list.add(course);
            }

        } catch (SQLException e) {
            System.out.println("Error getAllCourses : " + e.getMessage());
        }

        return list;
    }

    // Insert
    public boolean insertCourse(Course course) {

        String query =
                "INSERT INTO courses(code,name,sks,semester) VALUES(?,?,?,?)";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setString(1, course.getCode());
            ps.setString(2, course.getName());
            ps.setInt(3, course.getSks());
            ps.setInt(4, course.getSemester());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error insertCourse : " + e.getMessage());

            return false;
        }
    }

    // Update
    public boolean updateCourse(Course course) {

        String query =
                "UPDATE courses SET name=?, sks=?, semester=? WHERE code=?";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setString(1, course.getName());
            ps.setInt(2, course.getSks());
            ps.setInt(3, course.getSemester());
            ps.setString(4, course.getCode());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error updateCourse : " + e.getMessage());

            return false;
        }
    }

    // Delete
    public boolean deleteCourse(String code) {

        String query = "DELETE FROM courses WHERE code=?";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setString(1, code);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error deleteCourse : " + e.getMessage());

            return false;
        }
    }
}