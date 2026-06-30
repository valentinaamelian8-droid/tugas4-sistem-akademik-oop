package Dao;

import controller.DatabaseConnection;
import model.Lecturer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LecturerDao {

    // Menampilkan semua data dosen
    public List<Lecturer> getAllLecturers() {

        List<Lecturer> list = new ArrayList<>();

        String query = "SELECT * FROM lectures";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Lecturer lecturer = new Lecturer();

                lecturer.setNama(rs.getString("name"));
                lecturer.setNidn(rs.getString("nidn"));
                lecturer.setNik(rs.getString("cardID"));
                lecturer.setKeahlian(rs.getString("expertise"));

                list.add(lecturer);
            }

        } catch (SQLException e) {
            System.out.println("Error getAllLecturers: " + e.getMessage());
        }

        return list;
    }

    // Menambah data dosen
    public boolean insertLecturer(Lecturer lecturer) {

        String query =
            "INSERT INTO lectures (nidn, name, cardID, expertise) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, lecturer.getNidn());
            ps.setString(2, lecturer.getNama());
            ps.setString(3, lecturer.getNik());
            ps.setString(4, lecturer.getKeahlian());

            int result = ps.executeUpdate();

            return result > 0;

        } catch (SQLException e) {
            System.out.println("Error insertLecturer: " + e.getMessage());
            return false;
        }
    }

    // Menghapus data dosen
    public boolean deleteLecturer(String nidn) {

        String query = "DELETE FROM lectures WHERE nidn = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, nidn);

            int result = ps.executeUpdate();

            return result > 0;

        } catch (SQLException e) {
            System.out.println("Error deleteLecturer: " + e.getMessage());
            return false;
        }
    }
}