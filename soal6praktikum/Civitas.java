/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal6praktikum;

public class Civitas {
    private String nama;
    private String status; 

    public Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    public void tampilkanInfo() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
        System.out.println("Bagian dari civitas akademika Fakultas Teknik");
        System.out.println("---------------------------------------------");
    }
}
