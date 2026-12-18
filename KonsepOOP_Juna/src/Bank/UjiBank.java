/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Bank;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class UjiBank {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int nomor;
        int jawab;
        Scanner sc = new Scanner(System.in);
        Transaksi tst = new Transaksi(3500000);
        
        System.out.println("---- Bank BRI----");
        System.out.println("1.Cek Saldo 2.Menabung 3.Tarik 4.Transfer 5.Pembelian 6.Exit");
        System.out.print("\tSilakan Pilih:");
        int pilih = sc.nextInt(); 
        
        switch(pilih){
            
            case 1:
                //Saldo
                System.out.println("Saldo Sekarang adalah: " +tst.saldo);
            break;
            
            case 2:
                //Tabungan
                System.out.println("Berapa Besar di Tabung?:");
                jawab = sc.nextInt();
                System.out.println("Tabungan " +jawab + "berhasil ditambahkan");
                
                tst.menabung(jawab);
                System.out.print("Saldo saat ini:" +tst.saldo);                
                break;
                
            case 3:
                //Menarik
                System.out.println("Saldo ingin ditarik?");
                int tarik = sc.nextInt();
                tst.menarik(tarik);
                System.out.print("Saldo saat ini:" +tst.saldo);                
                break;
                
            case 4:
                //transfer
                System.out.println("Jumlahh Transfer?");
                int kirim = sc.nextInt();
                tst.transfer(kirim);
                System.out.print("Saldo saat ini:" +tst.saldo);      
                break;
                
            case 5:
                System.out.println("-- Menu Pilihan --");
                System.out.println("1.Pulsa:");
                System.out.println("2.Token:");
                System.out.println("3.PAM:");
                System.out.print("\tSilakan Pilih:");
                 
                int beli = sc.nextInt();
                sc.nextLine();
                
                System.out.println("Masukkan nominal:");
                System.out.print("Saldo saat ini:" +tst.saldo);
               
                if(beli == 1 ){
                    System.out.println("Nomor Telepon:");
                    nomor = sc.nextInt();
                    int pembelian = sc.nextInt();
                    tst.pembelian(beli);
                 System.out.println("Tabungan " +pembelian + "berhasil ditambahkan");
                    System.out.print("Saldo saat ini:" +tst.saldo);
                }
                
                if (beli == 2){
                    System.out.println("Masukkan Nomor Token:");
                    
                }
                break;
                
            case 6:
                System.out.println("Terima kasih atas penggunaan Anda");
                return;
                
        }
       
    }
    
}
