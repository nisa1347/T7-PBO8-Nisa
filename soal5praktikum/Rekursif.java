/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal5praktikum;

public class Rekursif {
      public void cetakMundur(int n) {
        if (n == 0) {
            return;
        }

        System.out.println(n);

        cetakMundur(n - 1);
    }
}
