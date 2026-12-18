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
public class kerucut extends Lingkaran {
    
    private double tinggi;
    
    public kerucut (double jari, double tinggi){
        super(jari);
        this.tinggi = tinggi;
    }

    public double getTinggi() {
        return tinggi;
    }
    
    public double volumekerucut(){
        double vol = (super.luas() * tinggi) / 3 ;
        return vol;
    }
}
