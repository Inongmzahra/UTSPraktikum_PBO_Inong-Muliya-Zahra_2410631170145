/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package utspraktikum;

import java.util.Scanner;

/**
 *
 * @author inongmzahra
 */

public class MainHewan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ManajemenHewan mh = new ManajemenHewan();
        int pilihan;

        do {
            System.out.println("\n=== Aplikasi Manajemen Hewan Peliharaan ===");
            System.out.println("1. Tambah Hewan");
            System.out.println("2. Tampilkan Daftar Hewan");
            System.out.println("3. Pilih Hewan untuk Aksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama hewan: ");
                    String nama = sc.nextLine();
                    System.out.print("Masukkan umur hewan: ");
                    int umur = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Jenis hewan (1. Kucing, 2. Anjing): ");
                    int jenis = sc.nextInt();

                    Hewan h = null;
                    if (jenis == 1) {
                        h = new Kucing(nama, umur);
                    } else if (jenis == 2) {
                        h = new Anjing(nama, umur);
                    } else {
                        System.out.println("Jenis tidak valid!");
                    }

                    if (h != null) {
                        mh.tambahHewan(h);
                        System.out.println("Hewan berhasil ditambahkan!");
                    }
                    break;

                case 2:
                    mh.tampilkanHewan();
                    break;

                case 3:
                    mh.tampilkanHewan();
                    System.out.print("Pilih nomor hewan: ");
                    int idx = sc.nextInt() - 1;
                    Hewan hewan = mh.pilihHewan(idx);
                    if (hewan != null) {
                        System.out.println("Aksi untuk " + hewan.getNama() + ":");
                        System.out.println("1. Makan");
                        System.out.println("2. Tidur");
                        System.out.println("3. Bersuara");
                        System.out.print("Pilih aksi: ");
                        int aksi = sc.nextInt();
                        switch (aksi) {
                            case 1: hewan.Makan(); break;
                            case 2: hewan.Tidur(); break;
                            case 3: hewan.Bersuara(); break;
                            default: System.out.println("Aksi tidak valid!");
                        }
                    } else {
                        System.out.println("Hewan tidak ditemukan!");
                    }
                    break;

                case 0:
                    System.out.println("Keluar dari program...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);

        sc.close();
    }
}
    
