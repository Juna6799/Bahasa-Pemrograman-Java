/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lat1_gui;

import javax.swing.*;

public class Lat2_GUI2 {

    
    public static void main(String[] args) {
       
        JFrame frame = new JFrame("BUTTON");
        JButton button = new JButton("Click Saya");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(null);

        button.setBounds(100, 70, 100, 30);
        frame.add(button);

        frame.setVisible(true);
    }
    
}
