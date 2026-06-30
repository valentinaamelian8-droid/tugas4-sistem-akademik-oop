package controller;

import dao.StudentDao;
import model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentController {

    StudentDao studentDao = new StudentDao();
    
    // 1. Ambil Data Mahasiswa (Sudah Sesuai)
    public List<Student> getStudent() throws SQLException {
        
        return studentDao.getAllStudents();
    }

    // 2. Tambah Data Mahasiswa (Disesuaikan dengan kolom database asli)
    public int create(Student student) throws SQLException {
        
        return studentDao.insertStudent(student);
    }

    // 3. Edit Data Mahasiswa (Disesuaikan dengan kolom database asli)
    public int update(Student student, String selectedNIM) throws SQLException {
        
        return studentDao.updateStudent(student, selectedNIM);
    }

    // 4. Hapus Data Mahasiswa (Disesuaikan dengan nama kolom 'NIM' kapital)
    public void delete(String selectedNIM)  {
        
    }
}