package week_02;

import javax.swing.JOptionPane;

/** Twofish Cipher - giao diện Swing dựng bằng mã (bố cục tuyệt đối, cùng tên biến như bảng điều khiển của đề). */
public class frm_Twofish extends javax.swing.JFrame {
    private javax.swing.JTextField txt_iv;
    private javax.swing.JButton btn_iv;

    private javax.swing.JTextArea txt_plaintext, txt_ciphertext;
    private javax.swing.JTextField txt_key;
    private javax.swing.JButton btn_encrypt, btn_decrypt, btn_save, btn_open;
    private javax.swing.JLabel lbl_status;

    public frm_Twofish() {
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
        setTitle("Twofish Cipher");
        getContentPane().setLayout(null);

        label("MẬT MÃ TWOFISH (CBC)", 20, 12, 570, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        label("Plaintext:", 20, 54, 100, 22);
        txt_plaintext = area(78);
        label("Key:", 20, 158, 100, 22);
        txt_key = new javax.swing.JTextField("Twofish@Lab2");
        txt_key.setBounds(120, 155, 220, 28);
        getContentPane().add(txt_key);
        label("Mật khẩu bất kỳ (khóa = SHA-256)", 350, 158, 330, 22);
        label("IV (HEX):", 20, 194, 100, 22);
        txt_iv = new javax.swing.JTextField("");
        txt_iv.setBounds(120, 191, 330, 28);
        getContentPane().add(txt_iv);
        btn_iv = button("Generate IV", 460, 190, 130);
        btn_iv.addActionListener(evt -> btn_ivActionPerformed(evt));
        label("Ciphertext:", 20, 230, 100, 22);
        txt_ciphertext = area(254);
        btn_encrypt = button("Encrypt", 20, 334, 100);
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));
        btn_decrypt = button("Decrypt", 130, 334, 100);
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));
        btn_save = button("Save File", 240, 334, 120);
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        btn_open = button("Open File", 370, 334, 120);
        btn_open.addActionListener(evt -> btn_openActionPerformed(evt));
        lbl_status = label("Sẵn sàng.", 20, 376, 570, 36);
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        getContentPane().setPreferredSize(new java.awt.Dimension(710, 426));
        pack();
    }

    private void btn_ivActionPerformed(java.awt.event.ActionEvent evt) {
        txt_iv.setText(TwofishCipher.newIv());
        lbl_status.setText("Đã tạo IV ngẫu nhiên 16 byte. Giữ nguyên IV này để giải mã.");
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String ciphertext = TwofishCipher.encrypt(plaintext, txt_key.getText(), txt_iv.getText());
            txt_ciphertext.setText(ciphertext);
            lbl_status.setText("<html>Đã mã hóa Twofish. " + HistoryDao.tryInsert("Twofish", "ENCRYPT", null,
                    plaintext.length(), ciphertext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Mã hóa thất bại:\n" + ex.getMessage() + "",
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
            String plaintext = TwofishCipher.decrypt(ciphertext, txt_key.getText(), txt_iv.getText());
            txt_plaintext.setText(plaintext);
            lbl_status.setText("<html>Đã giải mã Twofish. " + HistoryDao.tryInsert("Twofish", "DECRYPT", null,
                    ciphertext.length(), plaintext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai Key hoặc bản mã bị sửa.\n" + ex.getMessage() + "",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (txt_ciphertext.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Chưa có bản mã để lưu.");
            return;
        }
        String content = TwofishCipher.toFile(txt_iv.getText(), txt_ciphertext.getText());
        String path = FileTextIO.saveString(this, content, "twofish_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu IV + bản mã vào: " + path);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        String content = FileTextIO.openString(this);
        if (content == null) {
            return;
        }
        try {
            String[] parts = TwofishCipher.fromFile(content);
            txt_iv.setText(parts[0]);
            txt_ciphertext.setText(parts[1]);
            lbl_status.setText("Đã mở tệp, khôi phục IV và bản mã. Nhập đúng Key rồi bấm Decrypt.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Tệp không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Twofish().setVisible(true));
    }
}
