/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utspraktikum;

import java.util.ArrayList;

/**
 *
 * @author inongmzahra
 */
public class ManajemenHewan {
    private ArrayList<Hewan> DaftarHewan = new ArrayList<>();

    public void tambahHewan(Hewan h) {
        DaftarHewan.add(h);
    }

    public void tampilkanHewan() {
        if (DaftarHewan.isEmpty()) {
            System.out.println("Belum ada hewan yang ditambahkan.");
        } else {
            System.out.println("Daftar Hewan Peliharaan:");
            for (int i = 0; i < DaftarHewan.size(); i++) {
                System.out.println((i + 1) + ". " + DaftarHewan.get(i));
            }
        }
    }

    public Hewan pilihHewan(int index) {
        if (index >= 0 && index < DaftarHewan.size()) {
            return DaftarHewan.get(index);
        }
        return null;
    }
}
