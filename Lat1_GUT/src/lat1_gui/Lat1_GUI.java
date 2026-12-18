/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lat1_gui;

import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Lat1_GUI {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
     Frame f1 = new Frame ();
     f1.setTitle("Contoh Frame");
     f1.setSize(300, 200);
     f1.setResizable(false);
     f1.setVisible(true);
     
     f1.addWindowListener(new WindowAdapter (){
         @Override
         public void windowClosing (WindowEvent e){
             
             System.exit(0);
         }
     });
    }
    
}
