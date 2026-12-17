package week_05;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class frm_MD5 extends javax.swing.JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_md5;
    private JTextField txt_hash;
    private JLabel lbl_status;

    public frm_MD5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        UiKit.frame(this, "MD5 Hash", 640, 300, true);
        UiKit.title(this, "HÀM BĂM MD5", 20, 10, 620);
        UiKit.label(this, "Plaintext:", 20, 56, 100, 22);
        txt_plaintext = UiKit.area(this, 120, 56, 480, 70, true, true);
        btn_md5 = UiKit.button(this, "MD5 Hash", 120, 136, 130);
        UiKit.label(this, "(kết quả: 128 bit = 32 ký tự HEX)", 260, 140, 340, 22);
        UiKit.label(this, "MD5:", 20, 180, 100, 22);
        txt_hash = UiKit.field(this, "", 120, 177, 480, false);
        txt_hash.setFont(new java.awt.Font("Monospaced", 0, 12));
        lbl_status = UiKit.label(this, "Nhập văn bản rồi bấm MD5 Hash.", 120, 215, 480, 36);
        btn_md5.addActionListener(evt -> btn_md5ActionPerformed(evt));
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            String hash = MD5Util.md5(text);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Độ dài " + hash.length() + " ký tự HEX. "
                    + HistoryDao.tryInsertDigest("MD5", "TEXT", null, hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_MD5().setVisible(true));
    }
}
