/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lat1_gui;

import javax.swing.JButton;
import javax.swing.JFrame;

public class Lat5_GUI {

   
    public static void main(String[] args) {
        JFrame jf = new JFrame("Button");
        JButton jb = new JButton("Tombol ini bisa ditekan");
        jf.setSize(500, 300);
        jf.setLocationRelativeTo(null);
        jf.add(jb);
        jf.setVisible(true);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
