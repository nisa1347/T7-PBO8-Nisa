/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal7praktikum;

import java.util.Scanner;

public class Soal7praktikum {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama  : ");
        String nama = input.nextLine();

        System.out.print("Masukkan NPM   : ");
        String npm = input.nextLine();

        System.out.print("Masukkan kelas : ");
        String kelas = input.nextLine();

        mahasiswa mhs = new mahasiswa(nama, npm, kelas);

        System.out.println("\n=== DATA MAHASISWA ===");
        mhs.tampilkan();
    }
    
}
