/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inherit;

/**
 *
 * @author User
 */
public class Lingkaran {
     private double jari;
     
     public Lingkaran(double jari){
         this.jari = jari;
     }
     
     public double getJari(){
         return jari;
     }
     
     public double luas(){
         double luas = Math.PI * jari * jari;
         return luas;
     }
}
