/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lat1_gui;

import java.awt.Frame;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Lat2_GUI {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Frame f2 = new Frame("TEXT");
        TextField t = new TextField();
        f2.setSize(500, 200);
        f2.setLocationRelativeTo(null);
        f2.add(t);
        f2.setVisible(true);
        
        f2.addWindowListener(new WindowAdapter (){
            public void WindowClosing(WindowEvent e ){
                System.exit(0);
            }
        });
    }
    
}
