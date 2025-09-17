package id.ac.polban.model;

import id.ac.polban.service.IDisplay;

public class MataKuliah implements IDisplay {
    private String kode;
    private String nama;
    private int sks;
    private int semester;

    public MataKuliah(String kode, String nama, int sks, int semester) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
    }


    public String getNama() {
        return nama;
    }

    public String getKode() {
        return kode;
    }
    
    public int getSemester() {
        return semester;
    }

    public int getSks() {
        return sks;
    }

    @Override
    public void tampilkan() {
        System.out.println(kode + " - " + nama + " (" + sks + " SKS)");
    }
}
