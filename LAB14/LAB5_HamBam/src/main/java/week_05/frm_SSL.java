package week_05;

import java.security.cert.X509Certificate;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class frm_SSL extends javax.swing.JFrame {

    private X509Certificate certificate; // chứng chỉ vừa tạo
    private JTextField txt_cn, txt_o, txt_ou, txt_l, txt_st, txt_c;
    private JButton btn_generate, btn_save;
    private JTextArea txt_info, txt_certificate;
    private JLabel lbl_status;

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        UiKit.frame(this, "X.509 Certificate", 680, 620, true);
        UiKit.title(this, "CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)", 20, 10, 640);
        UiKit.label(this, "CN (tên miền):", 20, 56, 100, 22);
        txt_cn = UiKit.field(this, "lab5.local", 125, 53, 200, true);
        UiKit.label(this, "O (tổ chức):", 345, 56, 90, 22);
        txt_o = UiKit.field(this, "Truong Dai hoc", 435, 53, 230, true);
        UiKit.label(this, "OU (đơn vị):", 20, 92, 100, 22);
        txt_ou = UiKit.field(this, "Khoa CNTT", 125, 89, 200, true);
        UiKit.label(this, "L (thành phố):", 345, 92, 90, 22);
        txt_l = UiKit.field(this, "Ho Chi Minh", 435, 89, 230, true);
        UiKit.label(this, "ST (tỉnh):", 20, 128, 100, 22);
        txt_st = UiKit.field(this, "Ho Chi Minh", 125, 125, 200, true);
        UiKit.label(this, "C (quốc gia):", 345, 128, 90, 22);
        txt_c = UiKit.field(this, "VN", 435, 125, 60, true);
        btn_generate = UiKit.button(this, "Generate Certificate", 125, 166, 180);
        btn_save = UiKit.button(this, "Save Certificate", 315, 166, 160);
        UiKit.label(this, "Thông tin:", 20, 214, 100, 22);
        txt_info = UiKit.area(this, 125, 210, 540, 150, true, false);
        UiKit.label(this, "PEM:", 20, 376, 100, 22);
        txt_certificate = UiKit.area(this, 125, 372, 540, 170, false, false);
        txt_certificate.setFont(new java.awt.Font("Monospaced", 0, 12));
        lbl_status = UiKit.label(this, "Nhập thông tin chủ thể rồi bấm Generate Certificate.", 125, 552, 540, 40);
        btn_generate.addActionListener(evt -> btn_generateActionPerformed(evt));
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            certificate = SSLUtil.generate(txt_cn.getText(), txt_o.getText(), txt_ou.getText(),
                    txt_l.getText(), txt_st.getText(), txt_c.getText());
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. " + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(), "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_SSL().setVisible(true));
    }
}
