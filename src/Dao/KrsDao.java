package Dao;

// Baris-baris import wajib agar objek model dan database terbaca sempurna
import controller.DatabaseConnection;
import model.KRS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KrsDao {

    // 1. Fungsi mengambil semua data KRS dari database (Read)
    public List<KRS> getAllKrs() {
        List<KRS> list = new ArrayList<>();
        String query = "SELECT * FROM krs"; // Memastikan query menunjuk ke tabel krs
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                KRS krs = new KRS();
                // Mengambil data dari kolom tabel database (id_krs, nim, kode_mk, nilai)
                krs.setIdKrs(rs.getString("id_krs"));
                krs.setNim(rs.getString("nim"));
                krs.setKodeMk(rs.getString("kode_mk"));
                krs.setNilai(rs.getString("nilai"));
                
                list.add(krs);
            }
        } catch (SQLException e) {
            System.err.println("Error di KrsDao (getAllKrs): " + e.getMessage());
        }
        return list;
    }

    // 2. Fungsi menambah data KRS baru ke database (Create)
    public boolean insertKrs(KRS krs) {
        String query = "INSERT INTO krs (id_krs, nim, kode_mk, nilai) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            // Memasukkan data dari objek krs ke parameter query SQL
            ps.setString(1, krs.getIdKrs());
            ps.setString(2, krs.getNim());
            ps.setString(3, krs.getKodeMk());
            ps.setString(4, krs.getNilai());
            
            int hasil = ps.executeUpdate();
            return hasil > 0; // Mengembalikan true jika data sukses disimpan
        } catch (SQLException e) {
            System.err.println("Error di KrsDao (insertKrs): " + e.getMessage());
            return false;
        }
    }
}