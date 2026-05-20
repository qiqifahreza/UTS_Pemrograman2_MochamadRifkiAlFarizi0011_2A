

public class petugas {
    private String namaPetugas;

    public petugas(String namaPetugas) {
        this.namaPetugas = namaPetugas;
    }
    public void identitas() {
        System.out.println("petugas: "+namaPetugas);
    }

    public void prosesPenyewaan(kendaraan k, int jumlahSewa) {


        if (k.getjumlahUnit() < jumlahSewa) {
            System.out.println("Status Transaksi: Gagal");
            System.out.println("kegagalan karena stok tidak cukup");
        }
        else if (k.getKondisi().equalsIgnoreCase("buruk")){
            System.out.println("Status Transaksi: Gagal");
            System.out.println("Kondisi kendaraan tidak layak pakai");
        }
        else {
            System.out.println("Status Transaksi: Berhasil");
            System.out.println("Keterangan: "+ k.jenisKendaraan + " berhasil Disewa");
            double hitungTotalSewa = k.hitunghargaSewa(jumlahSewa);
            System.out.println("Total Biaya: " + hitungTotalSewa);
            k.setjumlahUnit(jumlahSewa);
        }
        System.out.println("Stok terbaru: " + k.getjumlahUnit());
    }
    
}
