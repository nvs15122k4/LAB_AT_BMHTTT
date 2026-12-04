package week_03;

import javax.swing.JOptionPane;

/** Form nhập thông tin kết nối Microsoft SQL Server (mật khẩu chỉ giữ trong bộ nhớ). */
public class frm_KetNoiSQL extends javax.swing.JFrame {

    private javax.swing.JTextField txt_server, txt_port, txt_database, txt_user;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JButton btn_test, btn_history;
    private javax.swing.JLabel lbl_status;

    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private javax.swing.JLabel label(String text, int x, int y, int w, int h) {
        javax.swing.JLabel l = new javax.swing.JLabel(text);
        l.setBounds(x, y, w, h);
        getContentPane().add(l);
        return l;
    }

    private <T extends javax.swing.JTextField> T field(T f, int x, int y, int w) {
        f.setBounds(x, y, w, 28);
        getContentPane().add(f);
        return f;
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kết nối Microsoft SQL Server");
        getContentPane().setLayout(null);

        label("KẾT NỐI MICROSOFT SQL SERVER", 20, 12, 450, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        label("Server:", 20, 62, 100, 22);
        txt_server = field(new javax.swing.JTextField("127.0.0.1"), 130, 59, 320);
        label("Port:", 20, 98, 100, 22);
        txt_port = field(new javax.swing.JTextField("14333"), 130, 95, 120);
        label("Database:", 20, 134, 100, 22);
        txt_database = field(new javax.swing.JTextField("LAB3_MaHoaKhoaCongKhai"), 130, 131, 320);
        label("User:", 20, 170, 100, 22);
        txt_user = field(new javax.swing.JTextField("lab3_user"), 130, 167, 320);
        label("Password:", 20, 206, 100, 22);
        txt_password = field(new javax.swing.JPasswordField(""), 130, 203, 320);

        btn_test = new javax.swing.JButton("Test Connection");
        btn_test.setBounds(20, 250, 150, 30);
        btn_test.addActionListener(evt -> btn_testActionPerformed(evt));
        getContentPane().add(btn_test);
        btn_history = new javax.swing.JButton("Xem lịch sử");
        btn_history.setBounds(180, 250, 130, 30);
        btn_history.addActionListener(evt -> btn_historyActionPerformed(evt));
        getContentPane().add(btn_history);

        lbl_status = label("Chưa kết nối.", 20, 292, 450, 40);
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        getContentPane().setPreferredSize(new java.awt.Dimension(490, 345));
        pack();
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
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }
}
