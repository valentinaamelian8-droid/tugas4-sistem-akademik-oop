package model;

public class Lecturer extends Person {
    private String nidn;
    private String nik;       // Menggunakan nik agar sinkron dengan form
    private String keahlian;  // Menggunakan keahlian agar cocok dengan Dao & Form

    // Constructor Utama
    public Lecturer(String idCard, String name, String nidn, String nik, String keahlian) {
        super(idCard, name); // Memanggil constructor dari class induk (Person)
        this.nidn = nidn;
        this.nik = nik;
        this.keahlian = keahlian;
    }

    // Constructor Kosong yang Aman
    public Lecturer() {
        super("", ""); // Mengisi nilai default kosong ke class induk Person
    }

    // Getter & Setter untuk NIDN
    public String getNidn() {
        return this.nidn;
    }

    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    // Getter & Setter untuk NIK
    public String getNik() {
        return this.nik;
    }

    public void setNik(String nik) {
        this.nik = nik;
    }

    // Getter & Setter untuk Keahlian
    public String getKeahlian() {
        return this.keahlian;
    }

    public void setKeahlian(String keahlian) {
        this.keahlian = keahlian;
    }

    // CATATAN: Method getNama() dan setNama() TIDAK PERLU ditulis di sini 
    // karena sudah otomatis diwarisi dari class Person. 
    // Pastikan di class Person Anda sudah memiliki variabel 'nama' beserta getter-setter-nya yang benar.
}