package week_04;

import javax.swing.JOptionPane;

/** DESCS - DES với khóa Diffie-Hellman (giao diện Swing dựng bằng mã, cùng tên biến như đề). */
public class frm_DESCS extends javax.swing.JFrame {


    public frm_DESCS() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_key = new javax.swing.JTextField();
        btn_alicekey = new javax.swing.JButton();
        btn_bobkey = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_plaintext = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_ciphertext = new javax.swing.JTextArea();
        btn_encrypt = new javax.swing.JButton();
        btn_decrypt = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        btn_open = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("DESCS - DES với khóa Diffie-Hellman");
        setPreferredSize(new java.awt.Dimension(696, 443));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18));
        jLabel1.setText("MÃ HÓA DES BẰNG KHÓA CHUNG DIFFIE-HELLMAN");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 640, 34);

        jLabel2.setText("Key (HEX):");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 62, 100, 22);

        getContentPane().add(txt_key);
        txt_key.setBounds(120, 59, 200, 28);

        btn_alicekey.setText("Open Alice's Key");
        btn_alicekey.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_alicekeyActionPerformed(evt);
            }
        });
        getContentPane().add(btn_alicekey);
        btn_alicekey.setBounds(335, 58, 160, 30);

        btn_bobkey.setText("Open Bob's Key");
        btn_bobkey.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_bobkeyActionPerformed(evt);
            }
        });
        getContentPane().add(btn_bobkey);
        btn_bobkey.setBounds(505, 58, 160, 30);

        jLabel3.setText("Plaintext:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 100, 100, 22);

        txt_plaintext.setColumns(20);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setRows(2);

        jScrollPane1.setViewportView(txt_plaintext);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 124, 640, 70);

        jLabel4.setText("Ciphertext:");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 204, 100, 22);

        txt_ciphertext.setColumns(20);
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setRows(2);

        jScrollPane2.setViewportView(txt_ciphertext);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(20, 228, 640, 70);

        btn_encrypt.setText("Encrypt");
        btn_encrypt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_encryptActionPerformed(evt);
            }
        });
        getContentPane().add(btn_encrypt);
        btn_encrypt.setBounds(20, 312, 100, 30);

        btn_decrypt.setText("Decrypt");
        btn_decrypt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_decryptActionPerformed(evt);
            }
        });
        getContentPane().add(btn_decrypt);
        btn_decrypt.setBounds(130, 312, 100, 30);

        btn_save.setText("Save to File");
        btn_save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_saveActionPerformed(evt);
            }
        });
        getContentPane().add(btn_save);
        btn_save.setBounds(240, 312, 130, 30);

        btn_open.setText("Open File");
        btn_open.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_openActionPerformed(evt);
            }
        });
        getContentPane().add(btn_open);
        btn_open.setBounds(380, 312, 120, 30);

        lbl_status.setText("Bấm Open Alice's Key hoặc Open Bob's Key.");
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        getContentPane().add(lbl_status);
        lbl_status.setBounds(20, 354, 640, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_alicekeyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_alicekeyActionPerformed
        try {
            txt_key.setText(LocalExchange.loadText("A.txt"));
            lbl_status.setText("Đã nạp khóa DES của Alice từ A.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_alicekeyActionPerformed

    private void btn_bobkeyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_bobkeyActionPerformed
        try {
            txt_key.setText(LocalExchange.loadText("B.txt"));
            lbl_status.setText("Đã nạp khóa DES của Bob từ B.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_bobkeyActionPerformed

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_encryptActionPerformed
        String plaintext = txt_plaintext.getText();
        try {
            txt_ciphertext.setText(CryptoUtil.encryptDes(plaintext, txt_key.getText()));
            lbl_status.setText("Đã mã hóa DES. " + HistoryDao.tryInsert("DESCS", "ENCRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "ENCRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_encryptActionPerformed

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_decryptActionPerformed
        try {
            txt_plaintext.setText(CryptoUtil.decryptDes(txt_ciphertext.getText(), txt_key.getText()));
            lbl_status.setText("Đã giải mã DES. " + HistoryDao.tryInsert("DESCS", "DECRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "DECRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, "Giải mã thất bại (sai khóa hoặc bản mã hỏng): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_decryptActionPerformed

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        String path = FileTextIO.saveText(this, txt_ciphertext, "descs_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu: " + path);
        }
    }//GEN-LAST:event_btn_saveActionPerformed

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_openActionPerformed
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở: " + path);
        }
    }//GEN-LAST:event_btn_openActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_DESCS().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_alicekey, btn_bobkey, btn_decrypt, btn_encrypt, btn_open, btn_save;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, lbl_status;
    private javax.swing.JScrollPane jScrollPane1, jScrollPane2;
    private javax.swing.JTextArea txt_ciphertext, txt_plaintext;
    private javax.swing.JTextField txt_key;
    // End of variables declaration//GEN-END:variables
}
