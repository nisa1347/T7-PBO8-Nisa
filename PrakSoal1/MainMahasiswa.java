/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PrakSoal1;


public class MainMahasiswa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa();
        
        mhs1.nama = "Anisa Luthfiah";
        mhs1.npm = "5520124100";
        mhs1.umur = 19;
        
        mhs1.tampilData();
    }
}
//class adalah cetak biru yang berisi atribut(variabel) dan metode (fungsi)
//objek adalah bentuk nyata yang dibuat dari class
//objek ini punya datanya sendiri-sendiri sesuai classnya
//kita membuat sebuah class -> berisi atribut & metode
//file program utama (Main.java) akan melakukan instasiasi :
    //yaitu membuat objek baru dari kelas tersebut
//objek yang dibuat dapat mengakses:
    //atribut->objek.namaAtribut
    //metode->objek.namaMethod().
