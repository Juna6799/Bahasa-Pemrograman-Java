package PraktikJOption;

import javax.swing.JOptionPane;

public class HitungNilaiMapel {
    public static void main(String[] args) {
        String nis = JOptionPane.showInputDialog(null, "Masukkan NIS:");
        String nama = JOptionPane.showInputDialog(null, "Masukkan Nama:");

        double nilaiUjian1 = Double.parseDouble(JOptionPane.showInputDialog(null, "Masukkan Nilai Ujian 1:"));
        double nilaiUjian2 = Double.parseDouble(JOptionPane.showInputDialog(null, "Masukkan Nilai Ujian 2:"));
        double nilaiTugas  = Double.parseDouble(JOptionPane.showInputDialog(null, "Masukkan Nilai Tugas:"));
        double NilaiAkhir = (0.35 * nilaiUjian1) + (0.40 * nilaiUjian2) + (0.25 * nilaiTugas);

        String status = (NilaiAkhir >= 77) ? "Lulus" : "Tidak Lulus";

        String hasil = 
              "NIS            : " + nis + "\n"
            + "Nama           : " + nama.toUpperCase() + "\n"
            + "Nilai Ujian1   : " + nilaiUjian1 + "\n"
            + "Nilai Ujian2   : " + nilaiUjian2 + "\n"
            + "Nilai Tugas    : " + nilaiTugas + "\n"
            + "Nilai Akhir    : " + String.format("%.2f", NilaiAkhir) + "\n"
            + "Status         : " + status.toLowerCase();

        JOptionPane.showMessageDialog(null, hasil);
        System.out.println(hasil); 
    }
}
