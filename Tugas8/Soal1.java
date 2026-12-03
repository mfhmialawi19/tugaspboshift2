package Tugas8;


public class Soal1 {
    private int angka;

    public Soal1(int angka) {
        this.angka = angka;
    }

    public long hitungFaktorial() {
        long hasil = 1;
        for (int i = 1; i <= angka; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public void tampilkan() {
        System.out.println("=== SOAL 1: FAKTORIAL ===");
        System.out.println("Faktorial dari " + angka + " adalah: " + hitungFaktorial() + "\n");
    }
}
