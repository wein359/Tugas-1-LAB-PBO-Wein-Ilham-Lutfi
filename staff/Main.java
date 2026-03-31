package edu.university.staff;

import edu.university.staff.*;

public class Main {
    public static void main(String[] args) {

        Pegawai[] daftarPegawai = new Pegawai[4];

        daftarPegawai[0] = new Dosen("Budi", 3000000, 10);
        daftarPegawai[1] = new Dosen("Siti", 3500000, 8);
        daftarPegawai[2] = new StafAdministrasi("Andi", 2500000, 20);
        daftarPegawai[3] = new StafAdministrasi("Rina", 2700000, 15);

        for (Pegawai p : daftarPegawai) {
            p.tampilData();
            System.out.println("----------------------");
        }
    }
}