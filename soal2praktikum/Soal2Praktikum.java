/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal2praktikum;

import java.util.Scanner;
public class Soal2Praktikum {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        int l = input.nextInt();

        PersegiPanjang pp = new PersegiPanjang(p, l);

        int kell = pp.hitungKeliling();

        System.out.println("Keliling Persegi Panjang = " + kell);
    }
    
}
