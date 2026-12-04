package week_04;

import java.security.KeyPair;
import java.security.PublicKey;
import javax.swing.JOptionPane;

/** Bob - Diffie-Hellman (giao diện Swing dựng bằng mã, cùng tên biến như bảng điều khiển của đề). */
public class frm_Bob extends javax.swing.JFrame {

    private KeyPair myKeys;       // cặp khóa DH của Bob (khóa riêng chỉ nằm trong bộ nhớ)
    private PublicKey peerKey;    // khóa công khai của Alice
    private byte[] secret;        // bí mật chung


    public frm_Bob() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btn_generate = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_mykey = new javax.swing.JTextArea();
        btn_display = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_peerkey = new javax.swing.JTextArea();
        btn_secret = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txt_secret = new javax.swing.JTextArea();
        jLabel7 = new javax.swing.JLabel();
        txt_fingerprint = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        btn_encryptkey = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txt_deskey = new javax.swing.JTextField();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Bob - Diffie-Hellman");
        setPreferredSize(new java.awt.Dimension(696, 635));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18));
        jLabel1.setText("BOB - TRAO ĐỔI KHÓA DIFFIE-HELLMAN");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 640, 34);

        btn_generate.setText("Bob's Key Generate");
        btn_generate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_generateActionPerformed(evt);
            }
        });
        getContentPane().add(btn_generate);
        btn_generate.setBounds(20, 58, 200, 30);

        jLabel2.setText("→ lưu data_lab4\\B.pub");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(230, 63, 250, 22);

        jLabel3.setText("Bob public key:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 98, 130, 22);

        txt_mykey.setEditable(false);
        txt_mykey.setColumns(20);
        txt_mykey.setLineWrap(true);
        txt_mykey.setRows(2);

        jScrollPane1.setViewportView(txt_mykey);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 120, 640, 50);

        btn_display.setText("Alice's Key Display");
        btn_display.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_displayActionPerformed(evt);
            }
        });
        getContentPane().add(btn_display);
        btn_display.setBounds(20, 182, 200, 30);

        jLabel4.setText("← đọc data_lab4\\A.pub");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(230, 187, 250, 22);

        jLabel5.setText("Alice public key:");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(20, 222, 130, 22);

        txt_peerkey.setEditable(false);
        txt_peerkey.setColumns(20);
        txt_peerkey.setLineWrap(true);
        txt_peerkey.setRows(2);

        jScrollPane2.setViewportView(txt_peerkey);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(20, 244, 640, 50);

        btn_secret.setText("Make Secret Key");
        btn_secret.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_secretActionPerformed(evt);
            }
        });
        getContentPane().add(btn_secret);
        btn_secret.setBounds(20, 306, 200, 30);

        jLabel6.setText("Shared secret:");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(20, 346, 120, 22);

        txt_secret.setEditable(false);
        txt_secret.setColumns(20);
        txt_secret.setLineWrap(true);
        txt_secret.setRows(2);

        jScrollPane3.setViewportView(txt_secret);

        getContentPane().add(jScrollPane3);
        jScrollPane3.setBounds(20, 368, 640, 50);

        jLabel7.setText("Vân tay SHA-256:");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(20, 430, 130, 22);

        txt_fingerprint.setEditable(false);
        getContentPane().add(txt_fingerprint);
        txt_fingerprint.setBounds(150, 427, 200, 28);

        jLabel8.setText("(so sánh với form bên kia: phải giống nhau)");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(360, 430, 300, 22);

        btn_encryptkey.setText("Encrypt Secret Key");
        btn_encryptkey.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_encryptkeyActionPerformed(evt);
            }
        });
        getContentPane().add(btn_encryptkey);
        btn_encryptkey.setBounds(20, 466, 200, 30);

        jLabel9.setText("→ tạo khóa DES, lưu data_lab4\\B.txt");
        getContentPane().add(jLabel9);
        jLabel9.setBounds(230, 471, 400, 22);

        jLabel10.setText("Khóa DES (HEX):");
        getContentPane().add(jLabel10);
        jLabel10.setBounds(20, 510, 130, 22);

        txt_deskey.setEditable(false);
        getContentPane().add(txt_deskey);
        txt_deskey.setBounds(150, 507, 200, 28);

        lbl_status.setText("Sẵn sàng.");
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        getContentPane().add(lbl_status);
        lbl_status.setBounds(20, 546, 640, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_generateActionPerformed
        try {
            PublicKey aliceKey = LocalExchange.loadPublicKey("A.pub");
            myKeys = CryptoUtil.generateDhKeyPair(aliceKey);       // Bob dùng CÙNG p, g của Alice
            LocalExchange.savePublicKey("B.pub", myKeys.getPublic());
            txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));
            txt_mykey.setCaretPosition(0);
            secret = null;
            txt_secret.setText("");
            txt_fingerprint.setText("");
            txt_deskey.setText("");
            lbl_status.setText("<html>Đã tạo khóa Bob, lưu " + LocalExchange.path("B.pub") + " "
                    + HistoryDao.tryInsert("Bob", "GENERATE_KEY", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "GENERATE_KEY", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_generateActionPerformed

    private void btn_displayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_displayActionPerformed
        try {
            peerKey = LocalExchange.loadPublicKey("A.pub");
            txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded()));
            txt_peerkey.setCaretPosition(0);
            lbl_status.setText("Đã đọc khóa công khai của Alice. " + HistoryDao.tryInsert("Bob", "READ_A.PUB", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "READ_A.PUB", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_displayActionPerformed

    private void btn_secretActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_secretActionPerformed
        if (myKeys == null || peerKey == null) {
            JOptionPane.showMessageDialog(this, "Cần bấm Bob's Key Generate và Alice's Key Display trước.");
            return;
        }
        try {
            secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey);
            txt_secret.setText(CryptoUtil.toHex(secret));
            txt_secret.setCaretPosition(0);
            txt_fingerprint.setText(CryptoUtil.fingerprint(secret));
            lbl_status.setText("Bí mật chung " + secret.length + " byte. " + HistoryDao.tryInsert("Bob", "MAKE_SECRET", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "MAKE_SECRET", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_secretActionPerformed

    private void btn_encryptkeyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_encryptkeyActionPerformed
        if (secret == null) {
            JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");
            return;
        }
        try {
            String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret));
            LocalExchange.saveText("B.txt", desKey);
            txt_deskey.setText(desKey);
            lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path("B.txt") + " "
                    + HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_encryptkeyActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Bob().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_display, btn_encryptkey, btn_generate, btn_secret;
    private javax.swing.JLabel jLabel1, jLabel10, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6, jLabel7, jLabel8, jLabel9, lbl_status;
    private javax.swing.JScrollPane jScrollPane1, jScrollPane2, jScrollPane3;
    private javax.swing.JTextArea txt_mykey, txt_peerkey, txt_secret;
    private javax.swing.JTextField txt_deskey, txt_fingerprint;
    // End of variables declaration//GEN-END:variables
}
