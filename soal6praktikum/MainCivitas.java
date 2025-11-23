/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal6praktikum;

public class MainCivitas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Civitas dosen = new Civitas("Pak Budi", "Dosen");
        Civitas mhs   = new Civitas("Anisa", "Mahasiswa");
        Civitas staff = new Civitas("Ibu Sari", "Staff");

        System.out.println("=== DATA CIVITAS AKADEMIKA TEKNIK ===");

        dosen.tampilkanInfo();
        mhs.tampilkanInfo();
        staff.tampilkanInfo();
    }
    
}
