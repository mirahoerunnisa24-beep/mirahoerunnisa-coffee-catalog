public class MainApp {
    public static void main(String[] args) {
        KopiSusu menu1 = new KopiSusu("Es Kopi Gula Aren", 25000, "Full Cream");
        KopiSusu menu2 = new KopiSusu("Matcha Latte", 28000, "Oat Milk");

        System.out.println("=== KATALOG MIRA HOERUNNISA COFFEE ===");
        menu1.tampilkanInfo();
        menu2.tampilkanInfo();
    }
}