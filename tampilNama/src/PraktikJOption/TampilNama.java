package PraktikJOption;

import javax.swing.JOptionPane;

public class TampilNama {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String jumlah = JOptionPane.showInputDialog(null, "Berapa Jumlah:");
        int n = Integer.parseInt(jumlah);
        
        for (int i=1; i<=n; i++){
            JOptionPane.showConfirmDialog(null, "Data ke-" +i);
            String nama = JOptionPane.showInputDialog(null, "inputkan nama: ");
            JOptionPane.showMessageDialog(null,"Nama saya: " +nama);
            System.out.println("Nama saya: " +nama);
        }
    }
    
}
