package Tugas8;

public class Soal2 {
    private int basis;
    private int pangkat;

    public Soal2(int basis, int pangkat) {
        this.basis = basis;
        this.pangkat = pangkat;
    }

    public long hitungPangkat() {
        long hasil = 1;
        for (int i = 1; i <= pangkat; i++) {
            hasil *= basis;
        }
        return hasil;
    }

    public void tampilkan() {
        System.out.println("=== SOAL 2: PERPANGKATAN ===");
        System.out.println(basis + " pangkat " + pangkat + " adalah: " + hitungPangkat() + "\n");
    }
}
