package Bangun;
import java.util.Scanner;

public class Bangund {

    public static void volumebalok(){
         Scanner sc = new Scanner(System.in);
         System.out.print("Masukkan Panjang: ");
         int p1 = sc.nextInt();
         System.out.print("Masukkan Lebar: ");
         int l1 = sc.nextInt();
         System.out.print("Masukkan Tinggi: ");
         int t1 = sc.nextInt();
         System.out.println("Volume Balok ini adalah: " + (p1*l1*t1));
    }

    public static void luaspersegipanjang(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan Panjang: ");
        int p = sc.nextInt();
        System.out.print("Masukkan Lebar: ");
        int l = sc.nextInt();
        System.out.println("Luas persegi panjang ini adalah: " + (p*l));
    }

    public static void luassegitiga(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan Alas: ");
        double a = sc.nextInt();
        System.out.print("Masukkan Tinggi: ");
        double t = sc.nextInt();
        System.out.println("Luas segitiga ini adalah: " + ((a*t)/2));
    }

    public static void luaslingkaran(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan Jari-jari: ");
        double r = sc.nextInt();
        System.out.println("Luas lingkaran: " + (Math.PI*r*r));
    }

    public static void keluar(){
        System.exit(0);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ulang;

        do {
            System.out.println("\033[H\033[2J");
            System.out.flush();
            System.out.println("====================================================================");
            System.out.println("MENU BANGUN 2D");
            System.out.println("1. Luas Segitiga");
            System.out.println("2. Luas Lingkaran");
            System.out.println("3. Luas Persegi Panjang");
            System.out.println("4. Volume Balok");
            System.out.println("5. Keluar");
            System.out.println("====================================================================");

            System.out.print("Masukkan pilihan anda: ");
            int pilihanbangundatar = input.nextInt();

            if (pilihanbangundatar == 1) {
                luassegitiga();
            } else if (pilihanbangundatar == 2) {
                luaslingkaran();
            } else if (pilihanbangundatar == 3) {
                luaspersegipanjang();
            } else if (pilihanbangundatar == 4) {
                volumebalok();
            } else if (pilihanbangundatar == 5) {
                System.out.println("Terima Kasih, Datang Kembali Ya!");
                keluar();
            } else {
                System.out.println("Pilihan tidak valid!");
            }

            System.out.print("Mau ngulang ga bang? (ya/tidak): ");
            ulang = input.next();

        } while (ulang.equalsIgnoreCase("ya"));

        System.out.println("Terimakasih sudah Menggunakan program ini!!!");
    }
}
