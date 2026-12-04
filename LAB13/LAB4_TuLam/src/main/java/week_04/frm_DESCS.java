package week_04;

import javax.swing.JOptionPane;

/** DESCS - DES với khóa Diffie-Hellman (giao diện Swing dựng bằng mã, cùng tên biến như đề). */
public class frm_DESCS extends javax.swing.JFrame {

    private javax.swing.JTextField txt_key;
    private javax.swing.JTextArea txt_plaintext, txt_ciphertext;
    private javax.swing.JButton btn_alicekey, btn_bobkey, btn_encrypt, btn_decrypt, btn_save, btn_open;
    private javax.swing.JLabel lbl_status;

    public frm_DESCS() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private javax.swing.JLabel label(String text, int x, int y, int w, int h) {
        javax.swing.JLabel l = new javax.swing.JLabel(text);
        l.setBounds(x, y, w, h);
        getContentPane().add(l);
        return l;
    }

    private javax.swing.JButton button(String text, int x, int y, int w) {
        javax.swing.JButton b = new javax.swing.JButton(text);
        b.setBounds(x, y, w, 30);
        getContentPane().add(b);
        return b;
    }

    private javax.swing.JTextArea area(int x, int y, int w, int h, boolean editable) {
        javax.swing.JTextArea t = new javax.swing.JTextArea(2, 20);
        t.setLineWrap(true);
        t.setEditable(editable);
        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(t);
        sp.setBounds(x, y, w, h);
        getContentPane().add(sp);
        return t;
    }

    private javax.swing.JTextField field(String text, int x, int y, int w, boolean editable) {
        javax.swing.JTextField t = new javax.swing.JTextField(text);
        t.setBounds(x, y, w, 28);
        t.setEditable(editable);
        getContentPane().add(t);
        return t;
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("DESCS - DES với khóa Diffie-Hellman");
        getContentPane().setLayout(null);

        label("MÃ HÓA DES BẰNG KHÓA CHUNG DIFFIE-HELLMAN", 20, 12, 640, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        label("Key (HEX):", 20, 62, 100, 22);
        txt_key = field("", 120, 59, 200, true);
        btn_alicekey = button("Open Alice's Key", 335, 58, 160);
        btn_alicekey.addActionListener(evt -> btn_alicekeyActionPerformed(evt));
        btn_bobkey = button("Open Bob's Key", 505, 58, 160);
        btn_bobkey.addActionListener(evt -> btn_bobkeyActionPerformed(evt));
        label("Plaintext:", 20, 100, 100, 22);
        txt_plaintext = area(20, 124, 640, 70, true);
        label("Ciphertext:", 20, 204, 100, 22);
        txt_ciphertext = area(20, 228, 640, 70, true);
        btn_encrypt = button("Encrypt", 20, 312, 100);
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));
        btn_decrypt = button("Decrypt", 130, 312, 100);
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));
        btn_save = button("Save to File", 240, 312, 130);
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        btn_open = button("Open File", 380, 312, 120);
        btn_open.addActionListener(evt -> btn_openActionPerformed(evt));
        lbl_status = label("Bấm Open Alice's Key hoặc Open Bob's Key.", 20, 354, 640, 40);
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 404));
        pack();
    }

    private void btn_alicekeyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_key.setText(LocalExchange.loadText("A.txt"));
            lbl_status.setText("Đã nạp khóa DES của Alice từ A.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_bobkeyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_key.setText(LocalExchange.loadText("B.txt"));
            lbl_status.setText("Đã nạp khóa DES của Bob từ B.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
        String plaintext = txt_plaintext.getText();
        try {
            txt_ciphertext.setText(CryptoUtil.encryptDes(plaintext, txt_key.getText()));
            lbl_status.setText("Đã mã hóa DES. " + HistoryDao.tryInsert("DESCS", "ENCRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "ENCRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_plaintext.setText(CryptoUtil.decryptDes(txt_ciphertext.getText(), txt_key.getText()));
            lbl_status.setText("Đã giải mã DES. " + HistoryDao.tryInsert("DESCS", "DECRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "DECRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, "Giải mã thất bại (sai khóa hoặc bản mã hỏng): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.saveText(this, txt_ciphertext, "descs_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu: " + path);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở: " + path);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_DESCS().setVisible(true));
    }
}
