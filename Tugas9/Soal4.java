package Tugas9;

class Hewan {
    protected String nama;

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends Hewan {
    public Kucing(String nama) {
        this.nama = nama;
    }

    public String display() {
        return nama;
    }
}

public class Soal4 {
    public void jalankan() {
        Kucing kucing = new Kucing("Garpil");
        System.out.println("Nama Kucing: " + kucing.display());
        kucing.makan();
    }
}