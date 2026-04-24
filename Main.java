import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Menggunakan instance dari Toshiba untuk contoh tugas ini
        Laptop laptopKu = new Toshiba(); 
        LaptopUser pengguna = new LaptopUser(laptopKu);
        
        Scanner inputBaca = new Scanner(System.in);
        String aksi;
        boolean jalankanProgram = true;

        System.out.println("==========================================");
        System.out.println("          DASHBOARD KONTROL LAPTOP        ");
        System.out.println("==========================================");
        System.out.println(" Daftar Perintah:");
        System.out.println(" [ON]   : Hidupkan Laptop");
        System.out.println(" [OFF]  : Matikan Laptop");
        System.out.println(" [UP]   : Besarkan Volume");
        System.out.println(" [DOWN] : Kecilkan Volume");
        System.out.println(" [STOP] : Keluar dari program");
        System.out.println("==========================================");

        while (jalankanProgram) {
            System.out.print("\nMasukkan perintah pilihan Anda >> ");
            aksi = inputBaca.nextLine().trim().toUpperCase();

            if (aksi.equals("STOP")) {
                System.out.println("Menutup aplikasi dashboard...");
                jalankanProgram = false;
                continue;
            }

            switch (aksi) {
                case "ON":
                    pengguna.turnOnLaptop();
                    break;
                case "OFF":
                    pengguna.turnOffLaptop();
                    break;
                case "UP":
                    pengguna.makeLaptopLouder();
                    break;
                case "DOWN":
                    pengguna.makeLaptopSilence();
                    break;
                default:
                    System.out.println("Perintah tidak dikenali! Silakan ketik ON, OFF, UP, DOWN, atau STOP.");
                    break;
            }
        }
        inputBaca.close();
    }
}
