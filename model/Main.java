package edu.university.model;

import edu.university.model.Mahasiswa;

public class Main {
    public static void main(String[] args) {
        Mahasiswa[] daftarMahasiswa = new Mahasiswa[3];

        daftarMahasiswa[0] = new Mahasiswa("A001", "Budi Santoso", 3.75);
        daftarMahasiswa[1] = new Mahasiswa("A002", "Siti Rahayu", 3.25);
        daftarMahasiswa[2] = new Mahasiswa("A003", "Andi Wijaya", 2.80);


        System.out.println("=== DATA MAHASISWA ===");
        System.out.println("------------------------");

        for (int i = 0; i < daftarMahasiswa.length; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1));
            daftarMahasiswa[i].displayInfo();
        }

        System.out.println("Total Mahasiswa: " + daftarMahasiswa.length);
    }
}