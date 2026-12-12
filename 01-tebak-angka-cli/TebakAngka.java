package tebakangka;

import java.util.Scanner;

public class TebakAngka {

    public static void main(String[] args) {
        int angkaRahasia = (int) (Math.random() * 101); // Angka acak 0-100
        Scanner scan = new Scanner(System.in);
        int tebakan = -1;

        System.out.println("=== Game Tebak Angka ===");

        while (tebakan != angkaRahasia) {
            System.out.print("Masukkan tebakan anda (0-100): ");
            tebakan = scan.nextInt();

            if (tebakan < angkaRahasia) {
                System.out.println("Tebakan terlalu kecil");
            } else if (tebakan > angkaRahasia) {
                System.out.println("Tebakan terlalu besar");
            } else {
                System.out.println("Selamat! Anda menang");
            }
        }
        scan.close();
    }
}