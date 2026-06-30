package model;

public class Student {
    // Variabel disamakan dengan yang dipanggil di StudentForm
    private String cardID; 
    private String name;
    private String nim;
    private String studyProgram;

    // 1. CONSTRUCTOR (Wajib ada agar 'new Student(...)' di form tidak eror)
    public Student(String cardID, String name, String nim, String studyProgram) {
        this.cardID = cardID;
        this.name = name;
        this.nim = nim;
        this.studyProgram = studyProgram;
    }

    // 2. GETTER DAN SETTER (Disamakan dengan panggillan di tabel form)
    public String getCardID() {
        return cardID;
    }

    public void setCardID(String cardID) {
        this.cardID = cardID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getStudyProgram() {
        return studyProgram;
    }

    public void setStudyProgram(String studyProgram) {
        this.studyProgram = studyProgram;
    }
}