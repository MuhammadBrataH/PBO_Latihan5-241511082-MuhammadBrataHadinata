package id.ac.polban.model;

import java.util.ArrayList;
import id.ac.polban.service.IDisplay;

public class KRS implements IDisplay {
    private ArrayList<MataKuliah> matkulDiambil = new ArrayList<>();
    public static final int MAX_SKS = 24; // konstanta

    public void ambilMatkul(MataKuliah mk) {
        int totalSks = 0;
        for (MataKuliah m : matkulDiambil) {
            totalSks += m.getSks();
        }
        if (totalSks + mk.getSks() <= MAX_SKS) {
            matkulDiambil.add(mk);
        } else {
            System.out.println("SKS melebihi batas maksimal!");
        }
    }

    @Override
    public void tampilkan() {
        System.out.println("=== KRS Mahasiswa ===");
        for (MataKuliah mk : matkulDiambil) {
            mk.tampilkan();
        }
    }
}
