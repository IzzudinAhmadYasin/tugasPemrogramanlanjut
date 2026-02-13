/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspemrogramanlanjut;

/**
 *
 * @author Lenovo
 */
public class bidangDuaDimensi {
    private String nama;
    private double luas;
    
    public bidangDuaDimensi(String nama){
        this.nama = nama;
    }
    void info(){
        System.out.println("Nama :"+nama);
    }
}
class bujurSangkar extends bidangDuaDimensi {
    private double sisi;
    
    public bujurSangkar(String nama, double sisi){
    super(nama);
    this.sisi=sisi;
    }
    
    double luas(){
    return sisi*sisi;
    }
}
class lingkaran extends bidangDuaDimensi {
    private double jariJari;
    
    public lingkaran(String nama, double jariJari){
    super(nama);
    this.jariJari = jariJari;
    }
    
    double luas(){
    return Math.PI*jariJari*jariJari;
    }
}