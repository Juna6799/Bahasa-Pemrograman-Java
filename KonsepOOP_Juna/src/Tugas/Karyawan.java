/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Tugas;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Karyawan {
    private String nama;
    private int kehadiran;
    private double gaji;

    public void setNama(String nama) {
        this.nama = nama;
    }
    
     public void setKehadiran(int kehadiran) {
        this.kehadiran = kehadiran;
    }

    public int getKehadiran() {
        return kehadiran;
    }

    public double getGaji() {
        return gaji;
    }

    public void sethitungGaji(double gaji) {
        this.gaji = this.kehadiran * 200000;
    }
    
    public void setkehadiran(int kehadiran) {
        this.kehadiran = kehadiran;
    }
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Karyawan k1 = new Karyawan();
        
        System.out.append("Input nama karyawan:");
        String nama = input.nextLine();
        k1.setNama(nama);
        
        System.out.print("Masukkan jumlah kehadiran: ");
        int hadir = input.nextInt();
        k1.setKehadiran(hadir);
        
        System.out.println("== Data Karyawan ==");
        System.out.println("Nam");
        
        
    }  
}
