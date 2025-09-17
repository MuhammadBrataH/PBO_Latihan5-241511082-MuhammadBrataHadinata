package id.ac.polban.service;

import id.ac.polban.model.MataKuliah;
import id.ac.polban.model.KRS;

public class MahasiswaUser extends Person implements IDisplay {
    private String nim;
    private int semester;
    private KRS krs; // Dependency & Aggregation

    public MahasiswaUser(String nim, String nama, int semester) {
        super(nama);
        this.nim = nim;
        this.semester = semester;
        this.krs = new KRS();
    }

    public int getSemester() {
        return semester;
    }

    public KRS getKrs() {
        return krs;
    }



    @Override
    public void tampilkan() {
        System.out.println("NIM : " + nim + ", Nama : " + nama + ", Semester : " + semester);
    }
}
