package Tugas9;

class Kubus {
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class Soal3 {
    public void jalankan() {
        Kubus k = new Kubus(5);
        System.out.println("Sisi Kubus: " + k.getSisi());
        System.out.println("Volume Kubus: " + k.hitungVolume());
    }
}