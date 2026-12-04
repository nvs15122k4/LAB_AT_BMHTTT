package week_03;

import javax.swing.JOptionPane;

/** ECDSA Signature - giao diện Swing dựng bằng mã (bố cục tuyệt đối, cùng tên biến như bảng điều khiển của đề). */
public class frm_ECC_Signature extends javax.swing.JFrame {

    private javax.swing.JTextArea txt_public, txt_private, txt_message, txt_signature;
    private javax.swing.JButton btn_generate, btn_savekeys, btn_loadkeys, btn_sign, btn_verify;
    private javax.swing.JLabel lbl_status, lbl_result;
    private final ECCSignature ecdsa = new ECCSignature();

    public frm_ECC_Signature() {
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
        setTitle("ECDSA Signature");
        getContentPane().setLayout(null);

        label("CHỮ KÝ SỐ ECDSA (SHA256withECDSA)", 20, 12, 640, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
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
        label("Message:", 20, 244, 100, 22);
        txt_message = area(268, 56, true);
        label("Signature:", 20, 330, 100, 22);
        txt_signature = area(354, 56, true);
        btn_sign = button("Sign", 20, 420, 110);
        btn_sign.addActionListener(evt -> btn_signActionPerformed(evt));
        btn_verify = button("Verify", 140, 420, 110);
        btn_verify.addActionListener(evt -> btn_verifyActionPerformed(evt));
        lbl_result = label("", 270, 416, 300, 38);
        lbl_result.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 20));
        lbl_status = label("Bấm Generate Keys hoặc Load Keys.", 20, 466, 640, 36);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 512));
        pack();
    }

    /** Hiện khóa công khai / khóa riêng (Base64) lên form. */
    private void showKeys() {
        txt_public.setText(ecdsa.getPublicKeyBase64());
        txt_private.setText(ecdsa.getPrivateKeyBase64());
        txt_public.setCaretPosition(0);
        txt_private.setCaretPosition(0);
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            ecdsa.generateKeys();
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
        String path = FileTextIO.saveString(this, content, "ecdsa_keys.txt");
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
            ecdsa.loadKeys(keys[0], keys[1]);
            txt_public.setText(keys[0]);
            txt_private.setText(keys[1]);
            lbl_status.setText("Đã nạp khóa từ tệp.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Tệp khóa không hợp lệ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_signActionPerformed(java.awt.event.ActionEvent evt) {
        String message = txt_message.getText();
        try {
            txt_signature.setText(ecdsa.sign(message));
            lbl_result.setText("");
            lbl_status.setText("<html>Đã ký bằng KHÓA RIÊNG. " + HistoryDao.tryInsert("ECDSA", "SIGN", message.length(), true) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ký thất bại: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        String message = txt_message.getText();
        try {
            boolean ok = ecdsa.verify(message, txt_signature.getText());
            lbl_result.setText(ok ? "VALID" : "INVALID");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
            lbl_status.setText("<html>Đã xác minh bằng KHÓA CÔNG KHAI. " + HistoryDao.tryInsert("ECDSA", "VERIFY", message.length(), ok) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Xác minh thất bại: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_ECC_Signature().setVisible(true));
    }
}
