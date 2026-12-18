package myapp;

public class MainApp {
    public static void main(String[] args) {
        // Jalankan GUI di thread UI
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MainForm().setVisible(true);
            }
        });
    }
}
