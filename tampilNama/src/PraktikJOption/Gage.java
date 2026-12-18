package PraktikJOption;

import javax.swing.JOptionPane;

public class Gage {

    public static void main(String[] args) {

        while (true) {
            String angka = JOptionPane.showInputDialog("Inputkan angka:");
            int nilaiAngka = Integer.parseInt(angka);
            
            String hasil;
            if (nilaiAngka % 2 == 0) {
                hasil = nilaiAngka + " = bilangan genap";
            } else {
                hasil = nilaiAngka + " = bilangan ganjil";
            }

            // Tambahan: cek bilangan prima
            boolean prima = true;
            if (nilaiAngka <= 1) {
                prima = false;
            } else {
                for (int i = 2; i <= nilaiAngka / 2; i++) {
                    if (nilaiAngka % i == 0) {
                        prima = false;
                        break;
                    }
                }
            }

            if (prima) {
                hasil += "\n" + nilaiAngka + " = bilangan prima";
            } else {
                hasil += "\n" + nilaiAngka + " = bukan bilangan prima";
            }

            // Tampilkan hasil
            JOptionPane.showMessageDialog(null, hasil);

            // Tanya ulang
            int jawab = JOptionPane.showConfirmDialog(null, "Ulangi?", "", JOptionPane.YES_NO_OPTION);
            if (jawab == JOptionPane.NO_OPTION) {
                break;
            }
        }
    }
}
