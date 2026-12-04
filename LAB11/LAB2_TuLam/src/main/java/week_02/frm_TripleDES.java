package week_02;

import javax.swing.JOptionPane;

/** TripleDES Cipher - giao diện Swing dựng bằng mã (bố cục tuyệt đối, cùng tên biến như bảng điều khiển của đề). */
public class frm_TripleDES extends javax.swing.JFrame {

    private javax.swing.JTextArea txt_plaintext, txt_ciphertext;
    private javax.swing.JTextField txt_key;
    private javax.swing.JButton btn_encrypt, btn_decrypt, btn_save, btn_open;
    private javax.swing.JLabel lbl_status;

    public frm_TripleDES() {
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
        setTitle("TripleDES Cipher");
        getContentPane().setLayout(null);

        label("MẬT MÃ TRIPLEDES (3DES)", 20, 12, 570, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        label("Plaintext:", 20, 54, 100, 22);
        txt_plaintext = area(78);
        label("Key:", 20, 158, 100, 22);
        txt_key = new javax.swing.JTextField("123456789012345678901234");
        txt_key.setBounds(120, 155, 220, 28);
        getContentPane().add(txt_key);
        label("Đúng 24 ký tự (24 byte)", 350, 158, 330, 22);
        label("Ciphertext:", 20, 192, 100, 22);
        txt_ciphertext = area(216);
        btn_encrypt = button("Encrypt", 20, 296, 100);
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));
        btn_decrypt = button("Decrypt", 130, 296, 100);
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));
        btn_save = button("Save File", 240, 296, 120);
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        btn_open = button("Open File", 370, 296, 120);
        btn_open.addActionListener(evt -> btn_openActionPerformed(evt));
        lbl_status = label("Sẵn sàng.", 20, 338, 570, 36);
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        getContentPane().setPreferredSize(new java.awt.Dimension(710, 388));
        pack();
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String ciphertext = TripleDESCipher.encrypt(plaintext, txt_key.getText());
            txt_ciphertext.setText(ciphertext);
            lbl_status.setText("<html>Đã mã hóa TripleDES. " + HistoryDao.tryInsert("TripleDES", "ENCRYPT", null,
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
            String plaintext = TripleDESCipher.decrypt(ciphertext, txt_key.getText());
            txt_plaintext.setText(plaintext);
            lbl_status.setText("<html>Đã giải mã TripleDES. " + HistoryDao.tryInsert("TripleDES", "DECRYPT", null,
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
        String path = FileTextIO.saveText(this, txt_ciphertext, "tripledes_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu tệp: " + path);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở tệp: " + path);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_TripleDES().setVisible(true));
    }
}
