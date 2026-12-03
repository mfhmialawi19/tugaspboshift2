package Tugas8;


public class Soal4 {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon; 


    public Soal4(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }


    public Soal4(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }

    public Soal4(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    public double hitungTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * (diskon / 100.0);
        return subtotal - potongan;
    }

    public void tampilkan(String keterangan) {
        System.out.println(keterangan + " -> Total Bayar: Rp" + hitungTotal());
    }
}
