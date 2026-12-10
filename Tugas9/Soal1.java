package Tugas9;

class JenisHewan {
    protected String kategori;
    protected String contoh;

    public JenisHewan(String kategori, String contoh) {
        this.kategori = kategori;
        this.contoh = contoh;
    }

    public String getKategori() {
        return kategori;
    }

    public String getContoh() {
        return contoh;
    }
}

class HewanBerkakiDua extends JenisHewan {
    public HewanBerkakiDua(String contoh) {
        super("hewan berkaki dua", contoh);
    }
}

class HewanBerkakiEnam extends JenisHewan {
    public HewanBerkakiEnam(String contoh) {
        super("hewan berkaki enam", contoh);
    }
}

class HewanBerkakiEmpat extends JenisHewan {
    public HewanBerkakiEmpat(String contoh) {
        super("hewan berkaki empat", contoh);
    }
}

class HewanBerkakiDelapan extends JenisHewan {
    public HewanBerkakiDelapan(String contoh) {
        super("hewan berkaki delapan", contoh);
    }
}

public class Soal1 {
    public void jalankan() {
        JenisHewan[] daftarHewan = {
            new HewanBerkakiDua("kangguru + keluarga, ayam, bebek, jeng sajabana"),
            new HewanBerkakiEnam("capung, nyamuk, kupu-kupu, jeng sajabana"),
            new HewanBerkakiEmpat("kucing, anjing, kuda,jeng sajabana"),
            new HewanBerkakiDelapan("kepiting, belalang, laba-laba, jeng sajabana")
        };

        System.out.println("Macam-macam hewan:");
        for (JenisHewan h : daftarHewan) {
            System.out.println("- " + h.getKategori());
        }

        System.out.println("Contoh hewan:");
        for (JenisHewan h : daftarHewan) {
            System.out.println("- " + h.getKategori() + ": " + h.getContoh());
        }
    }
}