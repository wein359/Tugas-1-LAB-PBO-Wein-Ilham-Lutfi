package edu.smartdevice;

public class SmartWatch implements Rechargeable, Connectable {
    private int batteryLevel;
    private boolean connected;
    private String ssid;

    public SmartWatch() {
        this.batteryLevel = 0;
        this.connected = false;
        this.ssid = "";
    }

    public SmartWatch(int initialBattery) {
        this.batteryLevel = Math.min(initialBattery, 100);
        this.connected = false;
        this.ssid = "";
    }

    @Override
    public void chargeBattery(int menit) {
        if (menit < 0) {
            System.out.println("Waktu pengisian tidak valid!");
            return;
        }

        int batteryIncrease = menit; // 1 menit = 1%
        int newBatteryLevel = batteryLevel + batteryIncrease;

        if (newBatteryLevel >= 100) {
            batteryLevel = 100;
            System.out.println("Baterai terisi penuh! (100%)");
        } else {
            batteryLevel = newBatteryLevel;
            System.out.println("Baterai bertambah " + batteryIncrease + "% menjadi " + batteryLevel + "%");
        }
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void connectWifi(String ssid) {
        if (ssid == null || ssid.trim().isEmpty()) {
            System.out.println("Gagal terhubung: SSID tidak boleh kosong!");
            this.connected = false;
            this.ssid = "";
        } else {
            this.ssid = ssid;
            this.connected = true;
            System.out.println("Berhasil terhubung ke WiFi: " + ssid);
        }
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    public void disconnectWifi() {
        if (connected) {
            connected = false;
            System.out.println("Terputus dari WiFi: " + ssid);
            this.ssid = "";
        } else {
            System.out.println("Tidak sedang terhubung ke WiFi");
        }
    }

    public void displayStatus() {
        System.out.println("\n=== STATUS SMARTWATCH ===");
        System.out.println("Baterai: " + batteryLevel + "%");
        System.out.println("Status Koneksi: " + (connected ? "Terhubung" : "Tidak Terhubung"));
        if (connected) {
            System.out.println("SSID: " + ssid);
        }
        System.out.println("========================\n");
    }

    public String getSsid() {
        return ssid;
    }
}