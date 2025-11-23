/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal3praktikum;

import java.util.Scanner;

public class Soal3praktikum {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka bulan lahir (1-12): ");
        int bulan = input.nextInt();

        System.out.print("Masukkan tanggal lahir: ");
        int tanggal = input.nextInt();

        HitungLahir hl = new HitungLahir();

        int hasil = hl.hitungKode(bulan, tanggal);

        System.out.println("Hasil akhirnya = " + hasil);
    }
    
}
