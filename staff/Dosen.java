package edu.university.staff;

public class Dosen extends Pegawai {
    private int jumlahSKS;

    public Dosen(String nama, double gajiPokok, int jumlahSKS) {
        super(nama, gajiPokok);
        this.jumlahSKS = jumlahSKS;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + (jumlahSKS * 150000);
    }

    @Override
    public void tampilData() {
        System.out.println("=== Dosen ===");
        System.out.println("Nama: " + nama);
        System.out.println("Jumlah SKS: " + jumlahSKS);
        System.out.println("Gaji: " + hitungGaji());
    }
}