/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugaspemrogramanlanjut;

/**
 *
 * @author Lenovo
 */
public class App {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    bujurSangkar bs = new bujurSangkar("Bujur Sangkar ", 7.0);
    bs.info();
        System.out.println("Luas Bujur Sangkar : "+bs.luas());
        System.out.println("================================");
    lingkaran li = new lingkaran("Lingkaran ",14.0);
    li.info();
        System.out.println("Luas Lingkaran : "+li.luas());
    }
    
}
