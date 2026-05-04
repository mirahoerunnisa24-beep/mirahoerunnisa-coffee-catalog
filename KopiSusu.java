public class KopiSusu extends ProdukKopi {
    private String jenisSusu;

    public KopiSusu(String namaProduk, double harga, String jenisSusu) {
        super(namaProduk, harga); // Memanggil constructor induk
        this.jenisSusu = jenisSusu;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis Susu: " + jenisSusu);
        System.out.println("--------------------------");
    }
}
