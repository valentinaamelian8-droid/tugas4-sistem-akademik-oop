package controller;

import Dao.LecturerDao;
import model.Lecturer;
import view.LecturerForm;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class LecturerController {
    private final LecturerDao lecturerDao = new LecturerDao();

    // 1. Menampilkan data dari database ke Tabel GUI
    public void isiTabel(LecturerForm form) {
        List<Lecturer> list = lecturerDao.getAllLecturers();
        
        // FIX: Menggunakan getTabelDosen() sesuai getter di LecturerForm
        DefaultTableModel model = (DefaultTableModel) form.getTabelDosen().getModel();
        model.setRowCount(0); // Kosongkan data lama di tabel
        
        int no = 1;
        for (Lecturer lec : list) {
            Object[] row = {
                no++,
                lec.getNama(),
                lec.getNidn(),
                lec.getNik(),
                lec.getKeahlian()
            };
            model.addRow(row);
        }
    }

    // 2. Menyimpan data dari Form ke Database
    public void simpanData(LecturerForm form) {
        // FIX: Menggunakan getter method form.getTxtNidn().getText() dst.
        if (form.getTxtNidn().getText().trim().isEmpty() || form.getTxtNama().getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(form, "Nama dan NIDN tidak boleh kosong!");
            return;
        }

        Lecturer lec = new Lecturer();
        lec.setNama(form.getTxtNama().getText());
        lec.setNidn(form.getTxtNidn().getText());
        lec.setNik(form.getTxtNik().getText());
        lec.setKeahlian(form.getTxtKeahlian().getText());

        if (lecturerDao.insertLecturer(lec)) {
            JOptionPane.showMessageDialog(form, "Data Dosen Berhasil Disimpan!");
            isiTabel(form);  // Refresh tabel otomatis
            resetForm(form); // Bersihkan field
        } else {
            JOptionPane.showMessageDialog(form, "Gagal menyimpan data!");
        }
    }

    // 3. Membersihkan kolom inputan
    public void resetForm(LecturerForm form) {
        // FIX: Menggunakan getter method
        form.getTxtNama().setText("");
        form.getTxtNidn().setText("");
        form.getTxtNik().setText("");
        form.getTxtKeahlian().setText("");
        form.getTxtNama().requestFocus();
    }
    
    // 4. Mengambil list semua dosen untuk form lain (NilaiMahasiswa)
    public List<Lecturer> getAllLecturers() {
        return lecturerDao.getAllLecturers();
    }
    
    // 5. Menghapus data dosen
    public boolean delete(String nidn) {
        return lecturerDao.deleteLecturer(nidn); 
    }
}