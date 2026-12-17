package week_05;

import javax.swing.JButton;

public class frm_Menu extends javax.swing.JFrame {

    private JButton btn_md5, btn_sha, btn_file, btn_ssl, btn_bcrypt, btn_sql, btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        UiKit.frame(this, "LAB 5 - Hàm băm", 420, 420, false);
        UiKit.title(this, "LAB 5 - HÀM BĂM, CHỨNG CHỈ, BCRYPT", 20, 10, 390);
        btn_md5 = UiKit.button(this, "5.1 MD5", 60, 60, 300);
        btn_sha = UiKit.button(this, "5.2 SHA", 60, 100, 300);
        btn_file = UiKit.button(this, "5.3 File Hash", 60, 140, 300);
        btn_ssl = UiKit.button(this, "5.4 Chứng chỉ X.509", 60, 180, 300);
        btn_bcrypt = UiKit.button(this, "5.5 BCrypt", 60, 220, 300);
        btn_sql = UiKit.button(this, "Kết nối SQL Server", 60, 270, 300);
        btn_history = UiKit.button(this, "Xem lịch sử băm", 60, 310, 300);
        btn_md5.addActionListener(evt -> new frm_MD5().setVisible(true));
        btn_sha.addActionListener(evt -> new frm_SHA().setVisible(true));
        btn_file.addActionListener(evt -> new frm_FileHash().setVisible(true));
        btn_ssl.addActionListener(evt -> new frm_SSL().setVisible(true));
        btn_bcrypt.addActionListener(evt -> new frm_BCrypt().setVisible(true));
        btn_sql.addActionListener(evt -> new frm_KetNoiSQL().setVisible(true));
        btn_history.addActionListener(evt -> new frm_LichSu().setVisible(true));
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
