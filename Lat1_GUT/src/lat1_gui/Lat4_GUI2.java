/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lat1_gui;

import javax.swing.*;

public class Lat4_GUI2 {

    public static void main(String[] args) {
        JFrame Jframeid = new JFrame("Latihan Swing");
        JLabel label = new JLabel("Masukkan Nama Anda:");
        JTextField textField = new JTextField();
        JButton button = new JButton("Submit");

        Jframeid.setSize(400, 300);
        Jframeid.setLayout(null);

        label.setBounds(50, 50, 150, 30);
        textField.setBounds(160, 50, 180, 30);
        button.setBounds(150, 100, 100, 30);

        Jframeid.add(label);
        Jframeid.add(textField);
        Jframeid.add(button);

        button.addActionListener(e -> {
            String name = textField.getText();
            JOptionPane.showMessageDialog(Jframeid, "Halo, " + name + "!");
        });

        Jframeid.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Jframeid.setVisible(true);
    }
    
}
