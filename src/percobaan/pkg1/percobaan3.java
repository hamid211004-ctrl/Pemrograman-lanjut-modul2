/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package percobaan.pkg1;
import javax.swing.JOptionPane;
/**
 *
 * @author ASUS
 */
public class percobaan3 {
    public double luas_persegi(double panjang, double lebar){
        return panjang * lebar;
    }
    
    public double luas_segitiga(double alas, double tinggi){
        return 0.5 * alas * tinggi;
    }
    
    public double luas_lingkaran(double jari2){
        return Math.PI * Math.pow(jari2, 2);
    }
    
    public static void main(String[] args) {
        percobaan3 mt = new percobaan3();
        
        double panjang = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Panjang : "));
        System.out.println("Panjang   : "+panjang);
         
        double lebar = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Lebar : "));
        System.out.println("Lebar     : "+lebar);
        
        double alas = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Alas : "));
        System.out.println("Alas      : "+alas);
        
        double tinggi = Double.parseDouble(JOptionPane.showInputDialog("Masukkan tinggi"));
        System.out.println("Tinggi    : "+tinggi);
        
        double jari2 = Double.parseDouble(JOptionPane.showInputDialog("Masukkan jari-jari : "));
        System.out.println("Jari-jari : "+jari2);
        
        
        double luaspersegi = mt.luas_persegi(panjang, lebar);
        double luassegitiga = mt.luas_segitiga(alas, tinggi);
        double luaslingkaran = mt.luas_lingkaran(jari2);
        
        JOptionPane.showMessageDialog(null, 
                "Luas Persegi Panjang : "+ luaspersegi +
                "\nLuas Segitiga        : "+ luassegitiga +
                "\nLuas Lingkaran       : "+ luaslingkaran);
    }
    
}
