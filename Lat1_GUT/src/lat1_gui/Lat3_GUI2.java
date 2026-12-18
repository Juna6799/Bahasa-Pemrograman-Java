/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lat1_gui;

import java.awt.*;
import java.awt.event.*;

public class Lat3_GUI2 {

    public static void main(String[] args) {
        
        Frame framei = new Frame ("AWT");
        TextField tfd = new TextField();
        
        framei.setSize(400, 200);
        framei.setLayout(null);
        
        tfd.setBounds(100, 150, 350, 40);
        framei.add(tfd);
        
        
        framei.addWindowListener(new WindowAdapter (){
            public void WindowClosing(WindowEvent e ){
                System.exit(0);
            }
        });
        
        framei.setVisible(true);
    }
    
}
