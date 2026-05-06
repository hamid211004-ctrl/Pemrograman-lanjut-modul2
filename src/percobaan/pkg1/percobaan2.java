/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package percobaan.pkg1;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class percobaan2 {
    public double luas_lingkaran(double diameter){
        double jari2 = diameter /2;
        double luaslingkaran = Math.PI * Math.pow(jari2, 2);
        return luaslingkaran;
    }
    public double volume_tabung(double diameter, double tinggi){
        double jari2 = diameter /2;
        return Math.PI * Math.pow(jari2, 2) * tinggi;
    }
    
    public double volume_kerucut(double diameter, double tinggi){
        double jari2 = diameter /2;
        return Math.PI * Math.pow(jari2, 2) * tinggi / 3.0;
    }
    
    public double volume_bola(double diameter){
        double jari2 = diameter /2;
        return (4.0/3.0)* Math.PI * Math.pow(jari2, 3);
    }
    
    public static void main(String[] args) {     
        Scanner in = new Scanner(System.in);
        percobaan2 mt = new percobaan2();
        
        System.out.print("Masukkan diameter : ");
        double diameter = in.nextDouble();
        
        System.out.print("Masukkan tinggi tabung/kerucut : ");
        double tinggi = in.nextDouble();
        
        System.out.println("\nHasil Perhitungan : ");
        System.out.println("Luas Lingkaran : "+ mt.luas_lingkaran(diameter));        
        System.out.println("Volume Tabung  : "+ mt.volume_tabung(diameter, tinggi));
        System.out.println("Volume Kerucut : "+ mt.volume_kerucut(diameter, tinggi));
        System.out.println("Volume Bola    : "+ mt.volume_bola(diameter));
    }
    
}
