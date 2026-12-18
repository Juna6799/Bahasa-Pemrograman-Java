package JavaApplication14;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainForm extends JFrame {
    private JTextField txtNama;
    private JButton btnTampil;

    public MainForm() {
        // Set judul dan ukuran
        setTitle("Aplikasi GUI Manual");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window

        // Inisialisasi komponen
        JLabel lblNama = new JLabel("Masukkan Nama:");
        txtNama = new JTextField(20);
        btnTampil = new JButton("Tampilkan");

        // Panel untuk menampung komponen
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        panel.add(lblNama);
        panel.add(txtNama);
        panel.add(btnTampil);

        // Tambahkan panel ke frame
        this.add(panel);

        // Event tombol
        btnTampil.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nama = txtNama.getText();
                JOptionPane.showMessageDialog(MainForm.this, "Halo, " + nama + "!");
            }
        });
    }
}
