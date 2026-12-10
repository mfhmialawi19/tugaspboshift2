package Tugas9;

class KomikDetail extends Produk {
    private int jumlahHalaman;

    public KomikDetail(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("[Komik] Judul: " + judul + " | Penulis: " + penulis + " | Jumlah Halaman: " + jumlahHalaman);
    }
}

class GamesDetail extends Produk {
    private int waktuMain;

    public GamesDetail(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("[Games] Judul: " + judul + " | Penulis: " + penulis + " | Waktu Main: " + waktuMain + " jam");
    }
}

public class Soal6 {
    public void jalankan() {
        KomikDetail komik = new KomikDetail(200, "One Piece", "Eiichiro Oda");
        GamesDetail game = new GamesDetail(60, "The Witcher 3", "CD Projekt Red");
        komik.getInfoProduk();
        game.getInfoProduk();
    }
}