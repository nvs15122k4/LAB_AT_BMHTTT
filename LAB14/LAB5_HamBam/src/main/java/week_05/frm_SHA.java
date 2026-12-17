package week_05;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class frm_SHA extends javax.swing.JFrame {

    private JTextArea txt_plaintext, txt_sha1, txt_sha256, txt_sha512;
    private JButton btn_sha;
    private JLabel lbl_status;

    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        UiKit.frame(this, "SHA Hash", 660, 430, true);
        UiKit.title(this, "HỌ HÀM BĂM SHA (SHA-1, SHA-256, SHA-512)", 20, 10, 620);
        UiKit.label(this, "Plaintext:", 20, 56, 100, 22);
        txt_plaintext = UiKit.area(this, 120, 56, 520, 60, true, true);
        btn_sha = UiKit.button(this, "SHA Hash", 120, 124, 130);
        UiKit.label(this, "SHA-1:", 20, 168, 100, 22);
        txt_sha1 = UiKit.area(this, 120, 164, 520, 40, true, false);
        UiKit.label(this, "SHA-256:", 20, 216, 100, 22);
        txt_sha256 = UiKit.area(this, 120, 212, 520, 40, true, false);
        UiKit.label(this, "SHA-512:", 20, 264, 100, 22);
        txt_sha512 = UiKit.area(this, 120, 260, 520, 60, true, false);
        for (JTextArea a : new JTextArea[]{txt_sha1, txt_sha256, txt_sha512}) {
            a.setFont(new java.awt.Font("Monospaced", 0, 12));
        }
        lbl_status = UiKit.label(this, "Nhập văn bản rồi bấm SHA Hash.", 120, 335, 520, 36);
        btn_sha.addActionListener(evt -> btn_shaActionPerformed(evt));
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            txt_sha1.setText(SHAUtil.sha1(text));
            txt_sha256.setText(SHAUtil.sha256(text));
            txt_sha512.setText(SHAUtil.sha512(text));
            HistoryDao.tryInsertDigest("SHA-1", "TEXT", null, txt_sha1.getText());
            HistoryDao.tryInsertDigest("SHA-512", "TEXT", null, txt_sha512.getText());
            lbl_status.setText("<html>Độ dài: 40 / 64 / 128 ký tự HEX. "
                    + HistoryDao.tryInsertDigest("SHA-256", "TEXT", null, txt_sha256.getText()) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_SHA().setVisible(true));
    }
}
