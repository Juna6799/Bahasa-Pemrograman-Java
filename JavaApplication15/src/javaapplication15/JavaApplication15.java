kjhgkkfdngfmnmngnfg m g
package javaapplication15;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class JavaApplication15 {

    public static void main(String[] args) {
      
        
        JFrame jf = new JFrame("Latihan Frame");
        jf.setSize(400, 500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLocationRelativeTo(null);
        jf.setResizable(true);
        jf.setLayout(null);
        
        
        //Nama
        JLabel jl = new JLabel("Nama: ");
        jl.setBounds(70, 50, 60, 25);
        jf.add(jl);
        
        
        
        JTextField jt = new JTextField();
        jt.setBounds(130, 50, 100, 25);
        jf.add(jt);
        
        
        
        
        //Usia 
         JLabel jw = new JLabel("Usia: ");
        jw.setBounds(70, 90, 100, 25);
        jf.add(jw);
        
        
        
        JTextField jr = new JTextField();
        jr.setBounds(130, 90, 100, 25);
        jf.add(jr);
        
        
        //Submit Button
         JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(130, 140, 100, 30);
        jf.add(btnSubmit);

        // Event ketika tombol diklik
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nama = jt.getText();
                String usia = jr.getText();

                // Menampilkan hasil
                JOptionPane.showMessageDialog(jf, "Nama: " + nama + "\nUsia: " + usia);
            }
        });
        
        
        
        
        
        jf.setVisible(true);
    }
}
