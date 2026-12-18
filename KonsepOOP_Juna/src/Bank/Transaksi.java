/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Bank;

/**
 *
 * @author User
 */
public class Transaksi implements Bank{
    
    int saldo;
    
    public Transaksi(int saldo){
        this.saldo = saldo;
    }
    
     public void menabung(int simpan){
         saldo += simpan;
     }
    public void transfer(int kirim){
        saldo -= kirim;
        
    }
    public void menarik (int tarik){
        saldo -= tarik;
    }
    
    public void pembelian  (int beli){
        saldo -= beli;
    }
    
}
