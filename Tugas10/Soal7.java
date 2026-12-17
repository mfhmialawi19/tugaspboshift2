package Tugas10;

class Kendaraan {
    public String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Model kendaraan : " + model);
    }
}

class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Informasi Mobil ===");
        System.out.println("Nama  : " + nama);
        System.out.println("Model : " + model);
        System.out.println("Jenis : " + jenis);
    }
}

class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Informasi Pesawat ===");
        System.out.println("Nama  : " + nama);
        System.out.println("Model : " + model);
        System.out.println("Jenis : " + jenis);
    }
}

class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Informasi Kapal Laut ===");
        System.out.println("Nama  : " + nama);
        System.out.println("Model : " + model);
        System.out.println("Jenis : " + jenis);
    }
}

public class Soal7 {
    public static void main(String[] args) {
        Kendaraan mobil = new Mobil("Sedan", "Toyota Camry", "Darat");
        Kendaraan pesawat = new Pesawat("Komersial", "Air Asia Nu nutug", "Udara");
        Kendaraan kapal = new KapalLaut("Feri", "KM Kelud", "Laut");

        mobil.informasi();
        System.out.println();
        pesawat.informasi();
        System.out.println();
        kapal.informasi();
    }
}