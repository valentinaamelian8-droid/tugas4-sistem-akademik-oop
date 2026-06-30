package model;

public class Person {
    // Pastikan Anda memiliki variabel untuk menampung nama
    protected String name; 
    protected String idCard;

    // Constructor Utama
    public Person(String idCard, String name) {
        this.idCard = idCard;
        this.name = name;
    }

    // TAMBAHKAN ATAU SESUAIKAN GETTER & SETTER NAMA DI BAWAH INI:
    
    // Getter untuk Nama (agar bisa dipanggil oleh Lecturer dan LecturerDao)
    public String getNama() {
        return this.name;
    }

    // Setter untuk Nama
    public void setNama(String nama) {
        this.name = nama;
    }

    // Getter & Setter tambahan untuk idCard jika diperlukan
    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }
}