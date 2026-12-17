package week_05;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class frm_KetNoiSQL extends javax.swing.JFrame {

    private JTextField txt_server, txt_port, txt_database, txt_user;
    private JPasswordField txt_password;
    private JButton btn_test, btn_history;
    private JLabel lbl_status;

    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        UiKit.frame(this, "Kết nối Microsoft SQL Server", 500, 360, true);
        UiKit.title(this, "KẾT NỐI MICROSOFT SQL SERVER", 20, 10, 450);
        UiKit.label(this, "Server:", 20, 60, 100, 22);
        txt_server = UiKit.field(this, "127.0.0.1", 130, 57, 320, true);
        UiKit.label(this, "Port:", 20, 98, 100, 22);
        txt_port = UiKit.field(this, "14333", 130, 95, 120, true);
        UiKit.label(this, "Database:", 20, 136, 100, 22);
        txt_database = UiKit.field(this, "LAB5_HamBam", 130, 133, 320, true);
        UiKit.label(this, "User:", 20, 174, 100, 22);
        txt_user = UiKit.field(this, "lab5_user", 130, 171, 320, true);
        UiKit.label(this, "Password:", 20, 212, 100, 22);
        txt_password = new JPasswordField();
        txt_password.setBounds(130, 209, 320, 28);
        add(txt_password);
        btn_test = UiKit.button(this, "Test Connection", 130, 252, 150);
        btn_history = UiKit.button(this, "Xem lịch sử", 290, 252, 130);
        lbl_status = UiKit.label(this, "Chưa kết nối.", 20, 298, 450, 40);
        btn_test.addActionListener(evt -> btn_testActionPerformed(evt));
        btn_history.addActionListener(evt -> btn_historyActionPerformed(evt));
    }

    private void btn_testActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                    txt_user.getText().trim(), txt_password.getPassword());
            lbl_status.setText("<html>" + DbConfig.test() + "</html>");
        } catch (Exception ex) {
            DbConfig.clear();
            lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
        }
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }
}
