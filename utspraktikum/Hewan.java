/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utspraktikum;

/**
 *
 * @author inongmzahra
 */
    
interface KumpulanHewan {
    void Makan();
    void Tidur();
    void Bersuara();
}

abstract class Hewan implements KumpulanHewan {
    private String Nama;
    private int Umur;

    public Hewan(String Nama, int Umur) {
        this.Nama = Nama;
        this.Umur = Umur;
    }

    public String getNama() {
        return Nama;
    }

    public int getUmur() {
        return Umur;
    }

    @Override
    public String toString() {
        return "Nama: " + Nama + ", Umur: " + Umur + " tahun";
    }
}

class Kucing extends Hewan {
    public Kucing(String Nama, int Umur) {
        super(Nama, Umur);
    }

    @Override
    public void Makan() {
        System.out.println(getNama() + " sedang makan ikan.");
    }

    @Override
    public void Tidur() {
        System.out.println(getNama() + " sedang tidur di sofa.");
    }

    @Override
    public void Bersuara() {
        System.out.println(getNama() + " berkata: Meoongg");
    }
}

class Anjing extends Hewan {
    public Anjing(String Nama, int Umur) {
        super(Nama, Umur);
    }

    @Override
    public void Makan() {
        System.out.println(getNama() + " sedang makan tulang.");
    }

    @Override
    public void Tidur() {
        System.out.println(getNama() + " sedang tidur di kandang.");
    }

    @Override
    public void Bersuara() {
        System.out.println(getNama() + " berkata: Guk guk guk!");
    }
}
