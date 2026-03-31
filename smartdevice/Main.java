package edu.smartdevice;

import edu.smartdevice.SmartWatch;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== APLIKASI SMARTWATCH ===\n");

        // Create SmartWatch object
        SmartWatch smartWatch = new SmartWatch();

        System.out.println("--- Status Awal ---");
        smartWatch.displayStatus();

        System.out.println("--- Pengisian Baterai ---");
        smartWatch.chargeBattery(30);
        smartWatch.displayStatus();

        smartWatch.chargeBattery(50);
        smartWatch.displayStatus();

        smartWatch.chargeBattery(30);
        smartWatch.displayStatus();

        System.out.println("Koneksi WiFi");
        smartWatch.connectWifi("Cafe_Wifi_Free");
        smartWatch.displayStatus();

        System.out.println("--- Cek Status Koneksi ---");
        if (smartWatch.isConnected()) {
            System.out.println("SmartWatch terhubung ke WiFi");
        } else {
            System.out.println("SmartWatch tidak terhubung ke WiFi");
        }

        System.out.println("\nPercobaan Koneksi dengan SSID Kosong");
        smartWatch.connectWifi("");
        smartWatch.displayStatus();

        System.out.println("Koneksi Ulang dengan SSID Valid");
        smartWatch.connectWifi("Home_WiFi_5G");
        smartWatch.displayStatus();

        System.out.println("Memutuskan Koneksi");
        smartWatch.disconnectWifi();
        smartWatch.displayStatus();

        System.out.println("PROGRAM SELESAI");
    }
}