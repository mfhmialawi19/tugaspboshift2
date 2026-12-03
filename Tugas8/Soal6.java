
package Tugas8;

public class Soal6 {
    private double[] dataNilai;
    private double hasilRataRata;

 
    public Soal6(double... nilai) {
        this.dataNilai = nilai;
    }

   
    public Soal6 prosesRataRata() {
        double total = 0;
        for (double n : dataNilai) {
            total += n;
        }
        this.hasilRataRata = (dataNilai.length > 0) ? (total / dataNilai.length) : 0;
        return this;
    }

    public void tampilkan() {
        System.out.println("=== SOAL 6: OBJEK SEBAGAI NILAI KEMBALI ===");
        System.out.println("Rata-rata dari data nilai adalah: " + hasilRataRata + "\n");
    }
}
