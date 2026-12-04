package week_04;

import java.security.KeyPair;
import java.security.PublicKey;
import javax.swing.JOptionPane;

/** Bob - Diffie-Hellman (giao diện Swing dựng bằng mã, cùng tên biến như bảng điều khiển của đề). */
public class frm_Bob extends javax.swing.JFrame {

    private KeyPair myKeys;       // cặp khóa DH của Bob (khóa riêng chỉ nằm trong bộ nhớ)
    private PublicKey peerKey;    // khóa công khai của Alice
    private byte[] secret;        // bí mật chung

    private javax.swing.JTextArea txt_mykey, txt_peerkey, txt_secret;
    private javax.swing.JTextField txt_fingerprint, txt_deskey;
    private javax.swing.JButton btn_generate, btn_display, btn_secret, btn_encryptkey;
    private javax.swing.JLabel lbl_status;

    public frm_Bob() {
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
        setTitle("Bob - Diffie-Hellman");
        getContentPane().setLayout(null);

        label("BOB - TRAO ĐỔI KHÓA DIFFIE-HELLMAN", 20, 12, 640, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        btn_generate = button("Bob's Key Generate", 20, 58, 200);
        btn_generate.addActionListener(evt -> btn_generateActionPerformed(evt));
        label("→ lưu data_lab4\\B.pub", 230, 63, 250, 22);
        label("Bob public key:", 20, 98, 130, 22);
        txt_mykey = area(20, 120, 640, 50, false);
        btn_display = button("Alice's Key Display", 20, 182, 200);
        btn_display.addActionListener(evt -> btn_displayActionPerformed(evt));
        label("← đọc data_lab4\\A.pub", 230, 187, 250, 22);
        label("Alice public key:", 20, 222, 130, 22);
        txt_peerkey = area(20, 244, 640, 50, false);
        btn_secret = button("Make Secret Key", 20, 306, 200);
        btn_secret.addActionListener(evt -> btn_secretActionPerformed(evt));
        label("Shared secret:", 20, 346, 120, 22);
        txt_secret = area(20, 368, 640, 50, false);
        label("Vân tay SHA-256:", 20, 430, 130, 22);
        txt_fingerprint = field("", 150, 427, 200, false);
        label("(so sánh với form bên kia: phải giống nhau)", 360, 430, 300, 22);
        btn_encryptkey = button("Encrypt Secret Key", 20, 466, 200);
        btn_encryptkey.addActionListener(evt -> btn_encryptkeyActionPerformed(evt));
        label("→ tạo khóa DES, lưu data_lab4\\B.txt", 230, 471, 400, 22);
        label("Khóa DES (HEX):", 20, 510, 130, 22);
        txt_deskey = field("", 150, 507, 200, false);
        lbl_status = label("Sẵn sàng.", 20, 546, 640, 40);
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 596));
        pack();
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btn_displayActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            peerKey = LocalExchange.loadPublicKey("A.pub");
            txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded()));
            txt_peerkey.setCaretPosition(0);
            lbl_status.setText("Đã đọc khóa công khai của Alice. " + HistoryDao.tryInsert("Bob", "READ_A.PUB", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "READ_A.PUB", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_secretActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btn_encryptkeyActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Bob().setVisible(true));
    }
}
