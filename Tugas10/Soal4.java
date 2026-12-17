package Tugas10;

public class Soal4 {
    static class Produk {
      
        protected String judul;
        protected String penulis;

        public Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }

        public String getInfo() {
            return "Judul: " + judul + ", Penulis: " + penulis;
        }
    }

    static class Komik extends Produk {
        private int jmlHalaman;

        public Komik(String judul, String penulis, int jmlHalaman) {
            super(judul, penulis);
            this.jmlHalaman = jmlHalaman;
        }

        @Override
        public String getInfo() {
            return "Judul: " + judul + ", Penulis: " + penulis
                    + ", Jumlah Halaman: " + jmlHalaman;
        }
    }

    public static void main(String[] args) {
        Komik k = new Komik("Contoh Komik", "Penulis A", 2500);
        System.out.println(k.getInfo());
    }
}