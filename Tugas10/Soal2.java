package Tugas10;

interface TampilData {
    void tampilkanData();
}

class Universitas implements TampilData {
    private String namaUniversitas;
    private String alamat;
    private String telepon;
    private String provinsi;
    private String negara;

   
    public String getNamaUniversitas() {
        return namaUniversitas;
    }

    public void setNamaUniversitas(String namaUniversitas) {
        this.namaUniversitas = namaUniversitas;
    }

    
    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

  
    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

  
    public String getProvinsi() {
        return provinsi;
    }

    public void setProvinsi(String provinsi) {
        this.provinsi = provinsi;
    }

   
    public String getNegara() {
        return negara;
    }

    public void setNegara(String negara) {
        this.negara = negara;
    }

  
    @Override
    public void tampilkanData() {
        System.out.println("================================================");
        System.out.println("            Data Universitas Cianjur            ");
        System.out.println("================================================");
        System.out.println("Nama Universitas : " + getNamaUniversitas());
        System.out.println("Alamat           : " + getAlamat());
        System.out.println("Telepon          : " + getTelepon());
        System.out.println("Provinsi         : " + getProvinsi());
        System.out.println("Negara           : " + getNegara());
        System.out.println("================================================");
    }
}

public class Soal2 {
    public static void main(String[] args) {
        Universitas univ = new Universitas();
   
        univ.setNamaUniversitas("Universitas Suryakancana");
        univ.setAlamat("Pasir Gede");
        univ.setTelepon("08123-3210-3123");
        univ.setProvinsi("Jawa Barat");
        univ.setNegara("Indonesia");

        univ.tampilkanData();
    }
}