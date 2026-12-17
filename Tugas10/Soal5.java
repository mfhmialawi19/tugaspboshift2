package Tugas10;

public class Soal5 {
    static class Produk {
        protected String judul;
        protected String penulis;

        public Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }

        public String getJudul() {
            return judul;
        }

        public void setJudul(String judul) {
            this.judul = judul;
        }

        public String getPenulis() {
            return penulis;
        }

        public void setPenulis(String penulis) {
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
            return "Judul: " + getJudul() + ", Penulis: " + getPenulis()
                    + ", Jumlah Halaman: " + jmlHalaman;
        }
    }

    public static void main(String[] args) {
        Komik k = new Komik("Judul Awal", "Penulis A", 2050);
        k.setJudul("Judul Baru");
        System.out.println(k.getInfo());
    }
}