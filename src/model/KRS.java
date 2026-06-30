package model;

public class KRS {
    private String idKrs;
    private String nim;
    private String kodeMk;
    private String nilai; // Menyimpan nilai angka (misal "85") atau langsung huruf

    // Constructor Kosong bawaan
    public KRS() {}

    // Getter dan Setter Standar
    public String getIdKrs() { return idKrs; }
    public void setIdKrs(String idKrs) { this.idKrs = idKrs; }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getKodeMk() { return kodeMk; }
    public void setKodeMk(String kodeMk) { this.kodeMk = kodeMk; }

    public String getNilai() { return nilai; }
    public void setNilai(String nilai) { this.nilai = nilai; }

    // Fungsi Tambahan untuk mengonversi nilai rata-rata angka ke Huruf (Grade)
    public String hitungGrade(double rataRata) {
        if (rataRata >= 85) return "A";
        else if (rataRata >= 75) return "B";
        else if (rataRata >= 60) return "C";
        else if (rataRata >= 50) return "D";
        else return "E";
    }
}