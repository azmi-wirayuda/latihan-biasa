/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pbo1.pkg1;

/**
 *
 * @author Asus
 */
public interface pemilikkucing {
class Pemilik {
    String nama;
    int umur;
    String alamat;
    
    Pemilik(String nama, int umur, String alamat) {
        this.nama = nama;
        this.umur = umur;
        this.alamat = alamat;
    }
    
    void infoPemilik() {
        System.out.println("Nama Pemilik: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Alamat: " + alamat);
    }
}

class Kucing {
    String nama;
    String ras;
    int umur;
    
    Kucing(String nama, String ras, int umur) {
    this.nama = nama;
    this.ras = ras;
    this.umur = umur;
    }
    
    void infoKucing() {
    System.out.println("Nama Kucing: " + nama);
    System.out.println("Ras: " + ras);
    System.out.println("Umur: " + umur);
    }
}

public class Main{
    public static void main(String[] args){
        Pemilik pemilik1 = new Pemilik("azmi", 18, "bayiur");
        Kucing kucing1 = new Kucing("oriun", "garong", 4);
        
        pemilik1.infoPemilik();
        System.out.println();
        kucing1.infoKucing();
    }
}
}
