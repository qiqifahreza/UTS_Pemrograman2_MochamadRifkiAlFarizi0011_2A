public abstract  class kendaraan {
    private String nama;
    private double hargaSewa;
    private int jumlahUnit;
    private String kondisi;
    private int hari;
    public String jenisKendaraan;

    //construct
    public kendaraan(String nama, String jenisKendaraan, double hargaSewa, int jumlahUnit, String kondisi, int hari) {
        this.nama = nama;
        this.jenisKendaraan = jenisKendaraan;
        this.hargaSewa = hargaSewa;
        this.jumlahUnit = jumlahUnit;
        this.kondisi = kondisi;
        this.hari = hari;
        
    }
    //getter
    public double gethargaSewa() {return hargaSewa; }
    //setter
    public int getjumlahUnit() {return jumlahUnit;}
    //getter
    public String getKondisi() {return kondisi;}
    public double hari() {return hari;}

    //setter
    public void setjumlahUnit(int jumlahSewa) {
        jumlahUnit = jumlahUnit - jumlahSewa; 
    }
    public void tampilInfo() {
        System.out.println("---------------");
        System.out.println("Jenis       : " + jenisKendaraan);
        System.out.println("Nama        : " + nama);
        System.out.println("Kondisi     : " + kondisi);
        System.out.println("Harga       : " + hargaSewa);
        System.out.println("Unit        : " + jumlahUnit);
        System.out.println("Hari Sewa   : " + hari);
        
    }

    public abstract double hitunghargaSewa(double hari);

}
