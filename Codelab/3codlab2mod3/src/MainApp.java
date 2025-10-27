import java.util.Scanner;

// Program utama
public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Order order = new Order();

        System.out.println("=== MENU RESTORAN ===");
        System.out.println("1. Nasi Goreng  - Rp 15000");
        System.out.println("2. Mie Ayam     - Rp 12000");
        System.out.println("3. Es Teh       - Rp 5000");
        System.out.println("4. Es Jeruk     - Rp 7000");

        while (true) {
            System.out.print("\nPilih menu (1-4) atau 0 untuk selesai: ");
            int pilih = input.nextInt();
            if (pilih == 0) break;

            switch (pilih) {
                case 1 -> order.tambahPesanan(new MenuItem("Nasi Goreng", 15000));
                case 2 -> order.tambahPesanan(new MenuItem("Mie Ayam", 12000));
                case 3 -> order.tambahPesanan(new MenuItem("Es Teh", 5000));
                case 4 -> order.tambahPesanan(new MenuItem("Es Jeruk", 7000));
                default -> System.out.println("Pilihan tidak tersedia.");
            }
        }

        order.tampilkanNota();
        input.close();
    }
}
