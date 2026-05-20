public class motor extends kendaraan {
    private String jenisMotor;

    public motor(String nama, double hargaSewa, int jumlahUnit, String kondisi, int hari, String jenisKendaraan, String jenisMotor) {
        super(nama, jenisKendaraan, hargaSewa, jumlahUnit, kondisi, hari);
        this.jenisMotor = jenisMotor;
    }
    
    @Override
    public double hitunghargaSewa(double hari)  {
        double total = gethargaSewa() * hari;
        if (jenisMotor.equalsIgnoreCase("Sport")){
            total = total * 0.10;
        }return total;


    }
    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("\nInformasi Tambahan:");
        System.out.println("    Jenis Motor: " + jenisMotor);
        System.out.println("");
        
        
        
        

    }
}


