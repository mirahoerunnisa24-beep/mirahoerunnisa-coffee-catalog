public class ProdukKopi {
    protected String namaBrand = "Mira Hoerunnisa Coffee";
    protected String namaProduk;
    protected double harga;

    public ProdukKopi(String namaProduk, double harga) {
        this.namaProduk = namaProduk;
        this.harga = harga;
    }

    public void tampilkanInfo() {
        System.out.println("Brand: " + namaBrand);
        System.out.println("Produk: " + namaProduk);
        System.out.println("Harga: Rp" + harga);
    }
}