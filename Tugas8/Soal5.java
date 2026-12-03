package Tugas8;

public class Soal5 {
    private double panjang;
    private double lebar;

    public Soal5(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double hitungLuas() {
        return panjang * lebar;
    }


    public double hitungLuasBidangHitam(Soal5 bidangPutih) {
        return this.hitungLuas() - bidangPutih.hitungLuas();
    }

    public void tampilkan(Soal5 bidangPutih) {
        System.out.println("=== SOAL 5: OBJEK SEBAGAI PARAMETER ===");
        System.out.println("Luas Bidang Luar   : " + this.hitungLuas());
        System.out.println("Luas Bidang Putih  : " + bidangPutih.hitungLuas());
        System.out.println("Luas Bidang Hitam  : " + hitungLuasBidangHitam(bidangPutih) + "\n");
    }
}
