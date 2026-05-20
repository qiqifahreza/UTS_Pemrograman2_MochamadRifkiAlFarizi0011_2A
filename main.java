public class main {
    public static void main(String[] args) {
        mobil avanza = new mobil("Toyota Avanza", 400000, 5, "baik", 2, "Mobil", 7, "Manual");
        motor hBeat = new motor("Honda Beat", 75000, 5, "baik", 2, "motor", "matic");
        mobil hBrio = new mobil("Honda Brio", 500000, 0,"baik" , 3, "mobil", 5, "matic");
        
        petugas petugas = new petugas("Rina");
        pelanggan pelanggan = new pelanggan("Andi");

        System.out.println("==============================");
        petugas.identitas();
        pelanggan.identitas();
        avanza.tampilInfo();
        
        petugas.prosesPenyewaan(avanza, 2);
        
        System.out.println("==============================");

        petugas.identitas();
        pelanggan.setnamaPelanggan("Budi");
        pelanggan.identitas();
        hBeat.tampilInfo();
        
        petugas.prosesPenyewaan(hBeat, 2);

        System.out.println("==============================");

        petugas.identitas();
        pelanggan.setnamaPelanggan("Citra");
        pelanggan.identitas();
        hBrio.tampilInfo();
        
        petugas.prosesPenyewaan(hBrio, 2);


        System.out.println("==============================");

        petugas.identitas();
        pelanggan.setnamaPelanggan("Dina");
        pelanggan.identitas();
        hBrio.tampilInfo();
        
        petugas.prosesPenyewaan(hBrio, 2);
    }
}
