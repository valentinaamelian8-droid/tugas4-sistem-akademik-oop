package dao; // atau sesuaikan dengan package Dao Anda

import model.Student;
import controller.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String query = "SELECT * FROM students"; 
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Student student = new Student(
                    rs.getString("cardID"),       // cardID
                    rs.getString("name"),      // name
                    rs.getString("NIM"),       // nim
                    rs.getString("studiProgram")    // studyProgram
                );
                list.add(student);
            }
        }
        return list;
    }

    public int insertStudent(Student student) throws SQLException {
        String query = "INSERT INTO students (NIM, name, studiProgram) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, student.getNim());
            // Mengubah dari student.getNama() menjadi getName()
            ps.setString(2, student.getName()); 
            // Mengubah dari student.getJurusan() menjadi getStudyProgram()
            ps.setString(3, student.getStudyProgram()); 
            
            return ps.executeUpdate();
        }
    }

    public int updateStudent(Student student, String selectedNIM) throws SQLException {
        String query = "UPDATE students SET name = ?, studiProgram = ? WHERE NIM = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, student.getName());
            ps.setString(2, student.getStudyProgram());
            ps.setString(3, selectedNIM);
            
            return ps.executeUpdate();
        }
    }
}