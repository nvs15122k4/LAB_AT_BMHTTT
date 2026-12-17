package week_05;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class frm_BCrypt extends javax.swing.JFrame {

    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_hash, btn_verify, btn_register, btn_login;
    private JTextArea txt_hash;
    private JLabel lbl_result, lbl_status;

    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        UiKit.frame(this, "BCrypt Password", 660, 360, true);
        UiKit.title(this, "BĂM MẬT KHẨU BẰNG BCRYPT", 20, 10, 620);
        UiKit.label(this, "Username:", 20, 56, 100, 22);
        txt_user = UiKit.field(this, "sinhvien01", 120, 53, 250, true);
        UiKit.label(this, "Password:", 20, 92, 100, 22);
        txt_password = new JPasswordField();
        txt_password.setBounds(120, 89, 250, 28);
        add(txt_password);
        UiKit.label(this, "(ít nhất 8 ký tự)", 380, 92, 250, 22);
        btn_hash = UiKit.button(this, "Hash Password", 120, 128, 140);
        btn_verify = UiKit.button(this, "Verify Password", 270, 128, 150);
        UiKit.label(this, "BCrypt hash:", 20, 176, 100, 22);
        txt_hash = UiKit.area(this, 120, 172, 520, 46, true, true);
        btn_register = UiKit.button(this, "Register SQL", 120, 228, 140);
        btn_login = UiKit.button(this, "Login SQL", 270, 228, 150);
        UiKit.label(this, "Kết quả:", 20, 276, 100, 22);
        lbl_result = UiKit.label(this, "", 120, 268, 380, 38);
        lbl_result.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        lbl_status = UiKit.label(this, "Nhập mật khẩu rồi bấm Hash Password.", 120, 312, 520, 36);
        btn_hash.addActionListener(evt -> btn_hashActionPerformed(evt));
        btn_verify.addActionListener(evt -> btn_verifyActionPerformed(evt));
        btn_register.addActionListener(evt -> btn_registerActionPerformed(evt));
        btn_login.addActionListener(evt -> btn_loginActionPerformed(evt));
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            long start = System.currentTimeMillis();
            String hash = BCryptUtil.hash(password);
            txt_hash.setText(hash);
            lbl_result.setText("");
            lbl_status.setText("Băm mất " + (System.currentTimeMillis() - start) + " ms. Bấm lại: chuỗi khác (salt mới).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Mật khẩu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = BCryptUtil.verify(password, txt_hash.getText().trim());
            lbl_result.setText(ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            UserDao.register(txt_user.getText(), password);
            lbl_result.setText("");
            lbl_status.setText("Đăng ký thành công (SQL Server chỉ lưu chuỗi BCrypt).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(), "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = UserDao.login(txt_user.getText(), password);
            lbl_result.setText(ok ? "ĐĂNG NHẬP THÀNH CÔNG" : "SAI USERNAME/MẬT KHẨU");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(), "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }
}
