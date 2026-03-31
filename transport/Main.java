package edu.transport;

import edu.transport.Mobil;
import edu.transport.Motor;

public class Main {
    public static void main(String[] args) {
        double jarak = 120.0;

        Mobil mobil = new Mobil("Toyota Avanza", 120);

        Motor motor = new Motor("Honda Beat", 100);


        double waktuMobil = mobil.hitungWaktuTempuh(jarak);
        double waktuMotor = motor.hitungWaktuTempuh(jarak);

        System.out.println("=== PERHITUNGAN WAKTU TEMPUH ===");
        System.out.println("Jarak yang ditempuh: " + jarak + " km");
        System.out.println("=================================");
        System.out.println();

        System.out.println("Kendaraan: " + mobil.getNama());
        System.out.println("Kecepatan Maksimum: " + mobil.getKecepatanMaks() + " km/jam");
        System.out.println("Kecepatan Efektif (80%): " + (mobil.getKecepatanMaks() * 0.8) + " km/jam");
        System.out.println("Waktu Tempuh: " + String.format("%.2f", waktuMobil) + " jam");
        System.out.println("(" + String.format("%.2f", waktuMobil * 60) + " menit)");
        System.out.println();

        System.out.println("Kendaraan: " + motor.getNama());
        System.out.println("Kecepatan Maksimum: " + motor.getKecepatanMaks() + " km/jam");
        System.out.println("Kecepatan Efektif (90%): " + (motor.getKecepatanMaks() * 0.9) + " km/jam");
        System.out.println("Waktu Tempuh: " + String.format("%.2f", waktuMotor) + " jam");
        System.out.println("(" + String.format("%.2f", waktuMotor * 60) + " menit)");
        System.out.println();

    }
}