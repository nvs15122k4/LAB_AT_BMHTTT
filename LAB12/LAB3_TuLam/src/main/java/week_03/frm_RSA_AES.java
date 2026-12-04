package week_03;

import javax.swing.JOptionPane;

/** RSA + AES Cipher - giao diện Swing dựng bằng mã (bố cục tuyệt đối, cùng tên biến như bảng điều khiển của đề). */
public class frm_RSA_AES extends javax.swing.JFrame {

    private final RSA_AES_Cipher hybrid = new RSA_AES_Cipher();

    public frm_RSA_AES() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_public = new javax.swing.JTextArea();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_private = new javax.swing.JTextArea();
        btn_generate = new javax.swing.JButton();
        btn_savekeys = new javax.swing.JButton();
        btn_loadkeys = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txt_plaintext = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txt_ciphertext = new javax.swing.JTextArea();
        btn_encrypt = new javax.swing.JButton();
        btn_decrypt = new javax.swing.JButton();
        btn_tamper = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("RSA + AES Cipher");
        setPreferredSize(new java.awt.Dimension(696, 613));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18));
        jLabel1.setText("HỆ MÃ LAI RSA + AES-GCM (VĂN BẢN DÀI)");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 640, 34);

        jLabel2.setText("Public key:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 54, 100, 22);

        txt_public.setEditable(false);
        txt_public.setColumns(20);
        txt_public.setLineWrap(true);
        txt_public.setRows(2);

        jScrollPane1.setViewportView(txt_public);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 76, 640, 46);

        jLabel3.setText("Private key:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 126, 100, 22);

        txt_private.setEditable(false);
        txt_private.setColumns(20);
        txt_private.setLineWrap(true);
        txt_private.setRows(2);

        jScrollPane2.setViewportView(txt_private);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(20, 148, 640, 46);

        btn_generate.setText("Generate Keys");
        btn_generate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_generateActionPerformed(evt);
            }
        });
        getContentPane().add(btn_generate);
        btn_generate.setBounds(20, 198, 140, 30);

        btn_savekeys.setText("Save Keys");
        btn_savekeys.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_savekeysActionPerformed(evt);
            }
        });
        getContentPane().add(btn_savekeys);
        btn_savekeys.setBounds(170, 198, 120, 30);

        btn_loadkeys.setText("Load Keys");
        btn_loadkeys.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_loadkeysActionPerformed(evt);
            }
        });
        getContentPane().add(btn_loadkeys);
        btn_loadkeys.setBounds(300, 198, 120, 30);

        jLabel4.setText("Plaintext:");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 244, 100, 22);

        txt_plaintext.setColumns(20);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setRows(2);

        jScrollPane3.setViewportView(txt_plaintext);

        getContentPane().add(jScrollPane3);
        jScrollPane3.setBounds(20, 268, 640, 90);

        jLabel5.setText("Ciphertext:");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(20, 364, 100, 22);

        txt_ciphertext.setColumns(20);
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setRows(2);

        jScrollPane4.setViewportView(txt_ciphertext);

        getContentPane().add(jScrollPane4);
        jScrollPane4.setBounds(20, 388, 640, 90);

        btn_encrypt.setText("Encrypt");
        btn_encrypt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_encryptActionPerformed(evt);
            }
        });
        getContentPane().add(btn_encrypt);
        btn_encrypt.setBounds(20, 488, 110, 30);

        btn_decrypt.setText("Decrypt");
        btn_decrypt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_decryptActionPerformed(evt);
            }
        });
        getContentPane().add(btn_decrypt);
        btn_decrypt.setBounds(140, 488, 110, 30);

        btn_tamper.setText("Sửa 1 ký tự bản mã");
        btn_tamper.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tamperActionPerformed(evt);
            }
        });
        getContentPane().add(btn_tamper);
        btn_tamper.setBounds(260, 488, 180, 30);

        lbl_status.setText("Bấm Generate Keys hoặc Load Keys.");
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        getContentPane().add(lbl_status);
        lbl_status.setBounds(20, 528, 640, 36);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /** Hiện khóa công khai / khóa riêng (Base64) lên form. */
    private void showKeys() {
        txt_public.setText(hybrid.getPublicKeyBase64());
        txt_private.setText(hybrid.getPrivateKeyBase64());
        txt_public.setCaretPosition(0);
        txt_private.setCaretPosition(0);
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_generateActionPerformed
        try {
            hybrid.generateKeys();
            showKeys();
            lbl_status.setText("Đã tạo cặp khóa mới. Bản mã/chữ ký cũ sẽ không dùng được với khóa mới.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được khóa: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_generateActionPerformed

    private void btn_savekeysActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_savekeysActionPerformed
        if (txt_public.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chưa có khóa để lưu.");
            return;
        }
        String content = CryptoSupport.toKeyFile(txt_public.getText(), txt_private.getText());
        String path = FileTextIO.saveString(this, content, "rsa_aes_keys.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu khóa vào: " + path + " (giữ bí mật dòng PRIVATE).");
        }
    }//GEN-LAST:event_btn_savekeysActionPerformed

    private void btn_loadkeysActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_loadkeysActionPerformed
        String content = FileTextIO.openString(this);
        if (content == null) {
            return;
        }
        try {
            String[] keys = CryptoSupport.fromKeyFile(content);
            hybrid.loadKeys(keys[0], keys[1]);
            txt_public.setText(keys[0]);
            txt_private.setText(keys[1]);
            lbl_status.setText("Đã nạp khóa từ tệp.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Tệp khóa không hợp lệ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_loadkeysActionPerformed

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_encryptActionPerformed
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String ciphertext = hybrid.encrypt(plaintext);
            txt_ciphertext.setText(ciphertext);
            txt_ciphertext.setCaretPosition(0);
            lbl_status.setText("<html>Đã mã hóa RSA-AES (" + ciphertext.length() + " ký tự Base64). "
                    + HistoryDao.tryInsert("RSA-AES", "ENCRYPT", plaintext.length(), true) + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("RSA-AES", "ENCRYPT", plaintext.length(), false);
            JOptionPane.showMessageDialog(this, "Mã hóa thất bại: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_encryptActionPerformed

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_decryptActionPerformed
        String ciphertext = txt_ciphertext.getText();
        if (ciphertext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }
        try {
            String plaintext = hybrid.decrypt(ciphertext);
            txt_plaintext.setText(plaintext);
            txt_plaintext.setCaretPosition(0);
            lbl_status.setText("<html>Đã giải mã RSA-AES. " + HistoryDao.tryInsert("RSA-AES", "DECRYPT", ciphertext.length(), true) + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("RSA-AES", "DECRYPT", ciphertext.length(), false);
            lbl_status.setText("Giải mã RSA-AES THẤT BẠI (sai khóa hoặc bản mã bị sửa).");
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai khóa riêng hoặc bản mã bị sửa.\n" + ex,
                    "Giải mã thất bại", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_decryptActionPerformed

    private void btn_tamperActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tamperActionPerformed
        String c = txt_ciphertext.getText();
        if (c.length() < 400) {
            JOptionPane.showMessageDialog(this, "Hãy Encrypt trước.");
            return;
        }
        int i = c.length() / 2;                         // một ký tự ở giữa phần dữ liệu AES
        char replaced = c.charAt(i) == 'A' ? 'B' : 'A';
        txt_ciphertext.setText(c.substring(0, i) + replaced + c.substring(i + 1));
        lbl_status.setText("Đã sửa ký tự thứ " + i + " của bản mã. Bấm Decrypt để xem AES-GCM phát hiện.");
    }//GEN-LAST:event_btn_tamperActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_RSA_AES().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_decrypt, btn_encrypt, btn_generate, btn_loadkeys, btn_savekeys, btn_tamper;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, lbl_status;
    private javax.swing.JScrollPane jScrollPane1, jScrollPane2, jScrollPane3, jScrollPane4;
    private javax.swing.JTextArea txt_ciphertext, txt_plaintext, txt_private, txt_public;
    // End of variables declaration//GEN-END:variables
}
