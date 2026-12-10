package Tugas9;

class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk() {
        System.out.println("Judul: " + judul + ", Penulis: " + penulis);
    }
}

class Komik extends Produk {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public void getInfoProduk() {
        System.out.println("[Komik] Judul: " + judul + " | Penulis: " + penulis);
    }
}

class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public void getInfoProduk() {
        System.out.println("[Games] Judul: " + judul + " | Penulis: " + penulis);
    }
}

public class Soal5 {
    public void jalankan() {
        Komik komik = new Komik("Naruto", "Mama Gufron");
        Games game = new Games("Smackdown", "Andi cobra");
        komik.getInfoProduk();
        game.getInfoProduk();
    }
}