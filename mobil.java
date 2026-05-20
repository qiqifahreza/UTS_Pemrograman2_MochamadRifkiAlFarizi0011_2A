public class mobil extends kendaraan {
    private int jumlahKursi;
    private String tipeTransmisi;

    public mobil(String nama, double hargaSewa, int jumlahUnit, String kondisi, int hari, String jenisKendaraan, int jumlahKursi, String tipeTransmisi) {
        super(nama, jenisKendaraan, hargaSewa, jumlahUnit, kondisi, hari);
        this.jumlahKursi = jumlahKursi;
        this.tipeTransmisi = tipeTransmisi;
    }
    @Override
    public double hitunghargaSewa(double hari)  {
        double total = gethargaSewa() * hari;
        if (jumlahKursi >= 5){
            total =+ 100000;
        }return total;

    }
    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("\nInformasi Tambahan:");
        System.out.println("    Jumlah Kursi: " + jumlahKursi);
        System.out.println("    transmisi: " + tipeTransmisi);
        System.out.println("");
        
        
        

    }
}

