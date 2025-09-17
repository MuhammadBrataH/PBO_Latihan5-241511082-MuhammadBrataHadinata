package id.ac.polban;

import id.ac.polban.model.Jadwal;
import id.ac.polban.model.MataKuliah;
import id.ac.polban.service.MahasiswaUser;
import java.util.Scanner;


public class Main {

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


    // Input data mahasiswa
    System.out.print("Masukkan NIM: ");
    String nim = sc.nextLine();
    System.out.print("Masukkan Nama: ");
    String nama = sc.nextLine();
    System.out.print("Masukkan Semester: ");
    int semester = sc.nextInt();
    sc.nextLine(); // consume newline

    MahasiswaUser mhs = new MahasiswaUser(nim, nama, semester);

    MataKuliah mk1 = null, mk2 = null, mk3 = null;
    Jadwal j1 = null, j2 = null, j3 = null;
    // Mata kuliah sesuai semester
    if (semester == 1) {
        mk1 = new MataKuliah("MK001", "Matematika Terapan", 3, 1);
        mk2 = new MataKuliah("MK002", "Dasar-Dasar Pemrograman", 4, 1);
        mk3 = new MataKuliah("MK003", "Pengantar Teknologi Informasi dan Komunikasi", 2, 1);
        j1 = new Jadwal(mk1, "Senin", "08:00 - 12:00");
        j2 = new Jadwal(mk2, "Selasa", "10:00 - 15:00");
        j3 = new Jadwal(mk3, "Rabu", "13:00 - 17:00");
    } else if (semester == 2) {
        mk1 = new MataKuliah("MK004", "Komunikasi Data dan Jaringan", 3, 2);
        mk2 = new MataKuliah("MK005", "Struktur Data dan Algoritma", 4, 2);
        mk3 = new MataKuliah("MK006", "Matematika Diskrit I", 3, 2);
        j1 = new Jadwal(mk1, "Kamis", "09:00 - 13:00");
        j2 = new Jadwal(mk2, "Rabu", "10:00 - 15:00");
        j3 = new Jadwal(mk3, "Jumat", "14:00 - 18:00");
    } else if (semester == 3) {
        mk1 = new MataKuliah("MK007", "Pengantar Rekayasa Perangkat Lunak", 4, 3);
        mk2 = new MataKuliah("MK008", "Basis Data", 4, 3);
        mk3 = new MataKuliah("MK009", "Pemrograman Berorientasi Objek", 3, 3);
        j1 = new Jadwal(mk1, "Senin", "08:00 - 13:00");
        j2 = new Jadwal(mk2, "Selasa", "10:00 - 15:00");
        j3 = new Jadwal(mk3, "Rabu", "13:00 - 17:00");
    } else {
        System.err.println("Semester tidak valid, hanya 1-3 yang tersedia.");
        sc.close();
        return;
    }


        int pilihan;
        boolean running = true;
        while (running) {
            clearScreen();
            System.out.println("\n=== Sistem Perkuliahan Polban ===");
            System.out.println("1. Data Mahasiswa");
            System.out.println("2. Ambil KRS");
            System.out.println("3. Lihat KRS");
            System.out.println("4. Lihat Jadwal");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine(); // consume newline

            boolean stay = true;
            while (stay) {
                switch (pilihan) {
                    case 1:
                        clearScreen();
                        System.out.println("=== Data Mahasiswa ===");
                        mhs.tampilkan();
                        break;
                    case 2:
                        clearScreen();
                        System.out.println("=== Ambil KRS ===");
                        System.out.println("Pilih Mata Kuliah:");
                        mk1.tampilkan();
                        mk2.tampilkan();
                        mk3.tampilkan();
                        System.out.print("Ambil semua matkul? (y/n): ");
                        char ambil = sc.next().charAt(0);
                        sc.nextLine();
                        if (ambil == 'y') {
                            mhs.getKrs().ambilMatkul(mk1);
                            mhs.getKrs().ambilMatkul(mk2);
                            mhs.getKrs().ambilMatkul(mk3);
                        }
                        break;
                    case 3:
                        clearScreen();
                        mhs.getKrs().tampilkan();
                        break;
                    case 4:
                        clearScreen();
                        System.out.println("=== Jadwal Kuliah ===");
                        j1.tampilkan();
                        j2.tampilkan();
                        j3.tampilkan();
                        break;
                    case 5:
                        System.out.println("Terima kasih!");
                        running = false;
                        stay = false;
                        break;
                    default:
                        System.out.println("Menu tidak valid.");
                        break;
                }
                if (pilihan != 5) {
                    System.out.println("\n1. Kembali ke menu utama");
                    System.out.println("2. Keluar");
                    System.out.print("Pilih: ");
                    int next = sc.nextInt();
                    sc.nextLine();
                    if (next == 1) {
                        stay = false;
                    } else if (next == 2) {
                        System.out.println("Terima kasih!");
                        running = false;
                        stay = false;
                    } else {
                        System.out.println("Pilihan tidak valid, kembali ke menu utama.");
                        stay = false;
                    }
                }
            }
        }
        sc.close();
    }
}
