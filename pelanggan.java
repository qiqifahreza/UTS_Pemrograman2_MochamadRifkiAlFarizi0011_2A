public class pelanggan {
    private String namaPelanggan;

    public pelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }
    public void setnamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }
    public void identitas() {
        System.out.println("pelanggan: "+namaPelanggan);
    }
}