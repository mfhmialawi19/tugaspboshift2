package Tugas8;

public class Soal3 {
    private int desimal;

    public Soal3(int desimal) {
        this.desimal = desimal;
    }

    public String konversiBiner() {
        if (desimal == 0) return "0";
        
        int temp = desimal;
        String biner = "";
        while (temp > 0) {
            int sisa = temp % 2;
            biner = sisa + biner;
            temp /= 2;
        }
        return biner;
    }

    public void tampilkan() {
        System.out.println("=== SOAL 3: DESIMAL KE BINER ===");
        System.out.println("Bilangan bulat " + desimal + " dalam biner adalah: " + konversiBiner() + "\n");
    }
}
