/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Class_Objeck;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Pegawai {
   // variabel class/global/instance
   String nama;
   int umur;
   
   //method void
   public void showData(){
       System.out.println("Data Pegawai");
   }
   
   public void showData(int umur){
       this.umur = umur;
   }
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        Pegawai benares = new Pegawai();
        benares.showData();
        
        System.out.println("Nama:");
        String nama = input.next();
        benares.nama =nama;
         System.out.println("Umur:");
        int usia = input.nextInt();
        benares.umur = usia;
        
        System.out.println("----------");
        System.out.println("Nama Pegawai: " +nama);
       
    }
    
}
