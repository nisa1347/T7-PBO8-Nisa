/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal2praktikum;


public class PersegiPanjang {
    private int p;
    private int l;

    public PersegiPanjang(int panjang, int lebar) {
        this.p = panjang;
        this.l = lebar;
    }

    public int hitungKeliling() {
        return 2 * (p + l);
    }
}
