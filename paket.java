package ukl;
import java.util.Scanner;

public class paket {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("masukkan berat paket (kg): ");
        double berat = input.nextDouble();
        System.out.print("masukkan jarak tempuh (km): ");
        double jarak = input.nextDouble();
        System.out.print("masukkan panjang paket (cm): ");
        double panjang = input.nextDouble();
        System.out.print("masukkan lebar paket (cm): ");
        double lebar = input.nextDouble();
        System.out.print("masukkan tinggi paket (cm): ");
        double tinggi = input.nextDouble();
        double volume = panjang * lebar * tinggi;
        double biayaPerKg;
        if (jarak <= 10) {
            biayaPerKg = 4250;
        } else {
            biayaPerKg = 6000;
        }
        double biayaTotal = berat * biayaPerKg;
        if (volume > 100) {
            biayaTotal += 50000;
        }
        System.out.println(" Rincian Biaya Pengiriman ");
        System.out.println("berat paket : " + berat + " kg");
        System.out.println("jarak tempuh : " + jarak + " km");
        System.out.println("volume paket : " + volume + " cm^3");
        System.out.println("biaya total : Rp " + biayaTotal);
        input.close();
    }
}
