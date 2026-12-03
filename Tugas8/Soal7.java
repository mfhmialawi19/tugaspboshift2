package Tugas8;


public class Soal7 {
    public int angkaSekarang;

    public Soal7(int angkaAwal) {
        this.angkaSekarang = angkaAwal;
    }

    public void kaliDua(Soal7 refObjek) {
        refObjek.angkaSekarang *= 2;
    }

    public void tampilkanBarisan(int jumlahSuku) {
        System.out.println("=== SOAL 7: BARISAN PASS-BY-REFERENCE ===");
        System.out.print("Barisan angka: {");
        for (int i = 0; i < jumlahSuku; i++) {
            System.out.print(this.angkaSekarang);
            if (i < jumlahSuku - 1) {
                System.out.print(", ");
            }
            kaliDua(this);
        }
        System.out.println("}\n");
    }
}
