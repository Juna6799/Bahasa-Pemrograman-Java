/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inherit;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String ulang = "Y";
        while (ulang.equalsIgnoreCase("Y")){
        System.out.println("-------------------");
        System.out.println("1.Tabung 2.Kerucut");
        System.out.println("--------------------");
        System.out.print("\tPilih 1/2:");
        int pilih = sc.nextInt();
        
        switch(pilih){
            case 1:
            System.out.print("Inputkan Jari:");
            double r = sc.nextDouble();
            System.out.print("Inputkan Tinggi:");
            double t = sc.nextDouble();
        
            Tabung tb = new Tabung (r, t);
            System.out.println("Volume tabung" +tb.volumeTabung());
                break;
            
            case 2:
            System.out.println("");
            System.out.print("Inputkan Jari:");
            double kr = sc.nextDouble();
            System.out.print("Inputkan Tinggi:");
            double kt = sc.nextDouble();
            kerucut krct = new kerucut (kr, kt);
            System.out.println("Volume kerucut" +krct.volumekerucut());
            break;
            
            default:
                System.out.println("pilihan tidak ada");
                break;
            }
            System.out.print("\tUlangi?");
            ulang = sc.nextInt();
        }
        }
    }
    
