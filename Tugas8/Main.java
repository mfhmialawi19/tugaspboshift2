package Tugas8;
 
public class Main {
    public static void main(String[] args) {
        Soal1 s1 = new Soal1(5);
        s1.tampilkan();

        
        Soal2 s2 = new Soal2(2, 5);
        s2.tampilkan();

       
        Soal3 s3 = new Soal3(25);
        s3.tampilkan();

        System.out.println("=== SOAL 4: PROGRAM KASIR (OVERLOAD CONSTRUCTOR) ===");
        Soal4 kasir1 = new Soal4(50000);
        kasir1.tampilkan("1. Hanya Harga Barang (50.000)");

        Soal4 kasir2 = new Soal4(50000, 3);
        kasir2.tampilkan("2. Harga (50.000) & Jumlah (3)");

        Soal4 kasir3 = new Soal4(50000, 3, 10);
        kasir3.tampilkan("3. Lengkap: Harga (50.000), Jumlah (3), Diskon (10%)");
        System.out.println();

        
        Soal5 bidangLuar = new Soal5(10, 5);
        Soal5 bidangPutih = new Soal5(8, 4);
        bidangLuar.tampilkan(bidangPutih);

        
        Soal6 s6 = new Soal6(80, 90, 75, 85, 100);
        Soal6 hasilObjek = s6.prosesRataRata(); 
        hasilObjek.tampilkan();

       
        Soal7 s7 = new Soal7(6);
        s7.tampilkanBarisan(5);
    }
}
