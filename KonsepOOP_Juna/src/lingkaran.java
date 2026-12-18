
import java.text.DecimalFormat;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author User
 */
public class lingkaran {

    double jari; 
    
    public lingkaran(double jari) {
        if (jari <= 0){
            System.out.println("Jari - Jari tidak boleh <= 0");
            this.jari=1;
        }else{
            this.jari= jari;
        }
        
        this.jari = jari;
    }

    public double getJari() {
        return jari;
    }

    public void setJari(double jari) {
        this.jari = jari;
    }
    
    
    public double luas(){
        double luas = Math.PI * this.jari * this.jari;
        return luas;
    }
    
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DecimalFormat dcf = new DecimalFormat("0.00");
        
      
      obj.setJari ();
        System.out.println(obj.getJari(obj.getJari()));
        System.out.println(dcf.format(obj.luas()));
        
    }
    
}
