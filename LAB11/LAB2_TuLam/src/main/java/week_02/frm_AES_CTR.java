package week_02;

import javax.swing.JOptionPane;

/** Bài nâng cao 01: AES-256 chế độ CTR (Key và Nonce sinh ngẫu nhiên, Base64). */
public class frm_AES_CTR extends javax.swing.JFrame {

    private javax.swing.JTextArea txt_plaintext, txt_ciphertext;
    private javax.swing.JTextField txt_key, txt_nonce;
    private javax.swing.JButton btn_genkey, btn_gennonce, btn_encrypt, btn_decrypt, btn_save, btn_open;
    private javax.swing.JLabel lbl_status;

    public frm_AES_CTR() {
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

    private javax.swing.JTextArea area(int y) {
        javax.swing.JTextArea t = new javax.swing.JTextArea(3, 20);
        t.setLineWrap(true);
        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(t);
        sp.setBounds(20, y, 570, 70);
        getContentPane().add(sp);
        return t;
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("AES-CTR Cipher");
        getContentPane().setLayout(null);

        label("BÀI NÂNG CAO 01 - AES-256 CHẾ ĐỘ CTR", 20, 12, 570, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        label("Plaintext:", 20, 54, 100, 22);
        txt_plaintext = area(78);
        label("Key (Base64):", 20, 162, 100, 22);
        txt_key = new javax.swing.JTextField("");
        txt_key.setBounds(130, 159, 420, 28);
        getContentPane().add(txt_key);
        btn_genkey = button("Generate Key", 560, 158, 140);
        btn_genkey.addActionListener(evt -> btn_genkeyActionPerformed(evt));
        label("Nonce (Base64):", 20, 200, 110, 22);
        txt_nonce = new javax.swing.JTextField("");
        txt_nonce.setBounds(130, 197, 420, 28);
        getContentPane().add(txt_nonce);
        btn_gennonce = button("Generate Nonce", 560, 196, 140);
        btn_gennonce.addActionListener(evt -> btn_gennonceActionPerformed(evt));
        label("Ciphertext:", 20, 238, 100, 22);
        txt_ciphertext = area(262);

        btn_encrypt = button("Encrypt", 20, 342, 100);
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));
        btn_decrypt = button("Decrypt", 130, 342, 100);
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));
        btn_save = button("Save File", 240, 342, 120);
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        btn_open = button("Open File", 370, 342, 120);
        btn_open.addActionListener(evt -> btn_openActionPerformed(evt));
        lbl_status = label("Sẵn sàng.", 20, 384, 680, 36);
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        getContentPane().setPreferredSize(new java.awt.Dimension(720, 434));
        pack();
    }

    private void btn_genkeyActionPerformed(java.awt.event.ActionEvent evt) {
        txt_key.setText(AESCTRCipher.newKey());
        lbl_status.setText("Đã tạo khóa ngẫu nhiên 256 bit.");
    }

    private void btn_gennonceActionPerformed(java.awt.event.ActionEvent evt) {
        txt_nonce.setText(AESCTRCipher.newNonce());
        lbl_status.setText("Đã tạo nonce ngẫu nhiên 96 bit. Mỗi lần mã hóa nên tạo nonce mới.");
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String ciphertext = AESCTRCipher.encrypt(plaintext, txt_key.getText(), txt_nonce.getText());
            txt_ciphertext.setText(ciphertext);
            lbl_status.setText("<html>Đã mã hóa AES-CTR. " + HistoryDao.tryInsert("AES-CTR", "ENCRYPT", null,
                    plaintext.length(), ciphertext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Mã hóa thất bại:\n" + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {
        String ciphertext = txt_ciphertext.getText();
        if (ciphertext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }
        try {
            String plaintext = AESCTRCipher.decrypt(ciphertext, txt_key.getText(), txt_nonce.getText());
            txt_plaintext.setText(plaintext);
            lbl_status.setText("<html>Đã giải mã AES-CTR. " + HistoryDao.tryInsert("AES-CTR", "DECRYPT", null,
                    ciphertext.length(), plaintext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai Key hoặc bản mã bị sửa.\n" + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (txt_ciphertext.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Chưa có bản mã để lưu.");
            return;
        }
        String content = AESCTRCipher.toFile(txt_nonce.getText(), txt_ciphertext.getText());
        String path = FileTextIO.saveString(this, content, "aes_ctr_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu nonce + bản mã (không lưu Key) vào: " + path);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        String content = FileTextIO.openString(this);
        if (content == null) {
            return;
        }
        try {
            String[] parts = AESCTRCipher.fromFile(content);
            txt_nonce.setText(parts[0]);
            txt_ciphertext.setText(parts[1]);
            lbl_status.setText("Đã mở tệp. Nhập đúng Key rồi bấm Decrypt.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Tệp không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_AES_CTR().setVisible(true));
    }
}
