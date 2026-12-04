package week_03;

import javax.swing.JOptionPane;

/** RSA + AES Cipher - giao diện Swing dựng bằng mã (bố cục tuyệt đối, cùng tên biến như bảng điều khiển của đề). */
public class frm_RSA_AES extends javax.swing.JFrame {

    private javax.swing.JTextArea txt_public, txt_private, txt_plaintext, txt_ciphertext;
    private javax.swing.JButton btn_generate, btn_savekeys, btn_loadkeys, btn_encrypt, btn_decrypt, btn_tamper;
    private javax.swing.JLabel lbl_status;
    private final RSA_AES_Cipher hybrid = new RSA_AES_Cipher();

    public frm_RSA_AES() {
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

    private javax.swing.JTextArea area(int y, int h, boolean editable) {
        javax.swing.JTextArea t = new javax.swing.JTextArea(2, 20);
        t.setLineWrap(true);
        t.setEditable(editable);
        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(t);
        sp.setBounds(20, y, 640, h);
        getContentPane().add(sp);
        return t;
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("RSA + AES Cipher");
        getContentPane().setLayout(null);

        label("HỆ MÃ LAI RSA + AES-GCM (VĂN BẢN DÀI)", 20, 12, 640, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        label("Public key:", 20, 54, 100, 22);
        txt_public = area(76, 46, false);
        label("Private key:", 20, 126, 100, 22);
        txt_private = area(148, 46, false);
        btn_generate = button("Generate Keys", 20, 198, 140);
        btn_generate.addActionListener(evt -> btn_generateActionPerformed(evt));
        btn_savekeys = button("Save Keys", 170, 198, 120);
        btn_savekeys.addActionListener(evt -> btn_savekeysActionPerformed(evt));
        btn_loadkeys = button("Load Keys", 300, 198, 120);
        btn_loadkeys.addActionListener(evt -> btn_loadkeysActionPerformed(evt));
        label("Plaintext:", 20, 244, 100, 22);
        txt_plaintext = area(268, 90, true);
        label("Ciphertext:", 20, 364, 100, 22);
        txt_ciphertext = area(388, 90, true);
        btn_encrypt = button("Encrypt", 20, 488, 110);
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));
        btn_decrypt = button("Decrypt", 140, 488, 110);
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));
        btn_tamper = button("Sửa 1 ký tự bản mã", 260, 488, 180);
        btn_tamper.addActionListener(evt -> btn_tamperActionPerformed(evt));
        lbl_status = label("Bấm Generate Keys hoặc Load Keys.", 20, 528, 640, 36);
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 574));
        pack();
    }

    /** Hiện khóa công khai / khóa riêng (Base64) lên form. */
    private void showKeys() {
        txt_public.setText(hybrid.getPublicKeyBase64());
        txt_private.setText(hybrid.getPrivateKeyBase64());
        txt_public.setCaretPosition(0);
        txt_private.setCaretPosition(0);
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            hybrid.generateKeys();
            showKeys();
            lbl_status.setText("Đã tạo cặp khóa mới. Bản mã/chữ ký cũ sẽ không dùng được với khóa mới.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được khóa: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_savekeysActionPerformed(java.awt.event.ActionEvent evt) {
        if (txt_public.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chưa có khóa để lưu.");
            return;
        }
        String content = CryptoSupport.toKeyFile(txt_public.getText(), txt_private.getText());
        String path = FileTextIO.saveString(this, content, "rsa_aes_keys.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu khóa vào: " + path + " (giữ bí mật dòng PRIVATE).");
        }
    }

    private void btn_loadkeysActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btn_tamperActionPerformed(java.awt.event.ActionEvent evt) {
        String c = txt_ciphertext.getText();
        if (c.length() < 400) {
            JOptionPane.showMessageDialog(this, "Hãy Encrypt trước.");
            return;
        }
        int i = c.length() / 2;                         // một ký tự ở giữa phần dữ liệu AES
        char replaced = c.charAt(i) == 'A' ? 'B' : 'A';
        txt_ciphertext.setText(c.substring(0, i) + replaced + c.substring(i + 1));
        lbl_status.setText("Đã sửa ký tự thứ " + i + " của bản mã. Bấm Decrypt để xem AES-GCM phát hiện.");
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_RSA_AES().setVisible(true));
    }
}
