import javax.swing.*;
import java.awt.event.*;

public class suhu extends javax.swing.JFrame {

    String from = "";
    String to = "";
    double inputValue = 0;
    
    public suhu() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollPane1 = new java.awt.ScrollPane();
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        jDialog1 = new javax.swing.JDialog();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        Cel1 = new javax.swing.JRadioButton();
        Fahr1 = new javax.swing.JRadioButton();
        Cel2 = new javax.swing.JRadioButton();
        Ream2 = new javax.swing.JRadioButton();
        Ream1 = new javax.swing.JRadioButton();
        Kel1 = new javax.swing.JRadioButton();
        Fahr2 = new javax.swing.JRadioButton();
        Kel2 = new javax.swing.JRadioButton();
        output = new javax.swing.JTextField();
        btnConvert = new javax.swing.JButton();

        javax.swing.GroupLayout jDialog1Layout = new javax.swing.GroupLayout(jDialog1.getContentPane());
        jDialog1.getContentPane().setLayout(jDialog1Layout);
        jDialog1Layout.setHorizontalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jDialog1Layout.setVerticalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("FROM");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setText("TO");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel3.setText("INPUT");

        jTextField1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jTextField1.setOpaque(false);
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        buttonGroup1.add(Cel1);
        Cel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Cel1.setText("Celcius");
        Cel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Cel1ActionPerformed(evt);
            }
        });

        buttonGroup1.add(Fahr1);
        Fahr1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Fahr1.setText("Fahrenheit");
        Fahr1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Fahr1ActionPerformed(evt);
            }
        });

        buttonGroup2.add(Cel2);
        Cel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Cel2.setText("Celcius");
        Cel2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Cel2ActionPerformed(evt);
            }
        });

        buttonGroup2.add(Ream2);
        Ream2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Ream2.setText("Reamur");
        Ream2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Ream2ActionPerformed(evt);
            }
        });

        buttonGroup1.add(Ream1);
        Ream1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Ream1.setText("Reamur");
        Ream1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Ream1ActionPerformed(evt);
            }
        });

        buttonGroup1.add(Kel1);
        Kel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Kel1.setText("Kelvin");
        Kel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Kel1ActionPerformed(evt);
            }
        });

        buttonGroup2.add(Fahr2);
        Fahr2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Fahr2.setText("Fahrenheit");
        Fahr2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Fahr2ActionPerformed(evt);
            }
        });

        buttonGroup2.add(Kel2);
        Kel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Kel2.setText("Kelvin");
        Kel2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Kel2ActionPerformed(evt);
            }
        });

        output.setEditable(false);
        output.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        output.setEnabled(false);
        output.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                outputActionPerformed(evt);
            }
        });

        btnConvert.setText("Reset");
        btnConvert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConvertActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(jLabel3)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Ream1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel1)
                                        .addComponent(Cel1))
                                    .addComponent(Fahr1)
                                    .addComponent(Kel1))
                                .addGap(79, 79, 79)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(Cel2)
                                    .addComponent(Ream2)
                                    .addComponent(Fahr2)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(23, 23, 23)
                                        .addComponent(jLabel2))
                                    .addComponent(Kel2)))
                            .addComponent(output, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(62, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnConvert, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(205, 205, 205))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 37, Short.MAX_VALUE)
                    .addComponent(jTextField1))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Cel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Cel2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Ream2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Ream1, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Fahr1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Fahr2, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Kel1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Kel2, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnConvert, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(output, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Fahr1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Fahr1ActionPerformed
        from = "Fahrenheit";
    }//GEN-LAST:event_Fahr1ActionPerformed

    private void Kel2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Kel2ActionPerformed
        to = "Kelvin";
        convertTemperature();
    }//GEN-LAST:event_Kel2ActionPerformed

    private void Kel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Kel1ActionPerformed
        from = "Kelvin";
    }//GEN-LAST:event_Kel1ActionPerformed

    private void Ream1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Ream1ActionPerformed
        from = "Reamur";
    }//GEN-LAST:event_Ream1ActionPerformed

    private void Cel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Cel1ActionPerformed
        from = "Celcius";
    }//GEN-LAST:event_Cel1ActionPerformed

    private void Cel2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Cel2ActionPerformed
        to = "Celcius";
        convertTemperature();
    }//GEN-LAST:event_Cel2ActionPerformed

    private void Ream2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Ream2ActionPerformed
       to = "Reamur";
    convertTemperature();
    }//GEN-LAST:event_Ream2ActionPerformed

    private void Fahr2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Fahr2ActionPerformed
       to = "Fahrenheit";
    convertTemperature();
    }//GEN-LAST:event_Fahr2ActionPerformed

    private void outputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_outputActionPerformed
        convertTemperature();
    }//GEN-LAST:event_outputActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
       
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void btnConvertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConvertActionPerformed
       jTextField1.setText("");
    output.setText("");

    buttonGroup1.clearSelection();
    buttonGroup2.clearSelection();

    from = "";
    to = "";

    JOptionPane.showMessageDialog(this, "Form telah di-reset!", "Reset", JOptionPane.INFORMATION_MESSAGE); 
    }//GEN-LAST:event_btnConvertActionPerformed

    public static void main(String args[]) {
        
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new suhu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton Cel1;
    private javax.swing.JRadioButton Cel2;
    private javax.swing.JRadioButton Fahr1;
    private javax.swing.JRadioButton Fahr2;
    private javax.swing.JRadioButton Kel1;
    private javax.swing.JRadioButton Kel2;
    private javax.swing.JRadioButton Ream1;
    private javax.swing.JRadioButton Ream2;
    private javax.swing.JButton btnConvert;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.JDialog jDialog1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField output;
    private java.awt.ScrollPane scrollPane1;
    // End of variables declaration//GEN-END:variables

    private void convertTemperature() {
        try {
        double inputValue = Double.parseDouble(jTextField1.getText());
        double hasil = 0;

            switch (from) {
                case "Celcius":
            switch (to) {
                case "Fahrenheit":
                    hasil = (inputValue * 9 / 5) + 32;
                    break;
                case "Reamur":
                    hasil = inputValue * 4 / 5;
                    break;
                case "Kelvin":
                    hasil = inputValue + 273.15;
                    break;
                default:
                    hasil = inputValue;
                    break;
            }
                    break;

                case "Fahrenheit":
                    switch (to) {
                        case "Celcius":
                            hasil = (inputValue - 32) * 5 / 9;
                            break;
                        case "Reamur":
                            hasil = (inputValue - 32) * 4 / 9;
                            break;
                        case "Kelvin":
                            hasil = (inputValue - 32) * 5 / 9 + 273.15;
                            break;
                        default:
                            hasil = inputValue;
                            break;
                    }       break;
                case "Reamur":
            switch (to) {
                case "Celcius":
                    hasil = inputValue * 5 / 4;
                    break;
                case "Fahrenheit":
                    hasil = (inputValue * 9 / 4) + 32;
                    break;
                case "Kelvin":
                    hasil = (inputValue * 5 / 4) + 273.15;
                    break;
                default:
                    hasil = inputValue;
                    break;
            }
                    break;

                case "Kelvin":
            switch (to) {
                case "Celcius":
                    hasil = inputValue - 273.15;
                    break;
                case "Fahrenheit":
                    hasil = (inputValue - 273.15) * 9 / 5 + 32;
                    break;
                case "Reamur":
                    hasil = (inputValue - 273.15) * 4 / 5;
                    break;
                default:
                    hasil = inputValue;
                    break;
            }
                    break;

                default:
                    break;
            }

        // tampilkan hasil ke field output
        output.setText(String.format("%.2f", hasil));

    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Masukkan angka suhu yang valid!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
    }
    }

}
