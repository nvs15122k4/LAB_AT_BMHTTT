package week_03;

import javax.swing.JOptionPane;

/** Form nhập thông tin kết nối Microsoft SQL Server (mật khẩu chỉ giữ trong bộ nhớ). */
public class frm_KetNoiSQL extends javax.swing.JFrame {


    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_server = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txt_port = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txt_database = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txt_user = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txt_password = new javax.swing.JPasswordField();
        btn_test = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kết nối Microsoft SQL Server");
        setPreferredSize(new java.awt.Dimension(506, 384));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18));
        jLabel1.setText("KẾT NỐI MICROSOFT SQL SERVER");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 450, 34);

        jLabel2.setText("Server:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 62, 100, 22);

        txt_server.setText("127.0.0.1");
        getContentPane().add(txt_server);
        txt_server.setBounds(130, 59, 320, 28);

        jLabel3.setText("Port:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 98, 100, 22);

        txt_port.setText("14333");
        getContentPane().add(txt_port);
        txt_port.setBounds(130, 95, 120, 28);

        jLabel4.setText("Database:");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 134, 100, 22);

        txt_database.setText("LAB3_MaHoaKhoaCongKhai");
        getContentPane().add(txt_database);
        txt_database.setBounds(130, 131, 320, 28);

        jLabel5.setText("User:");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(20, 170, 100, 22);

        txt_user.setText("lab3_user");
        getContentPane().add(txt_user);
        txt_user.setBounds(130, 167, 320, 28);

        jLabel6.setText("Password:");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(20, 206, 100, 22);

        getContentPane().add(txt_password);
        txt_password.setBounds(130, 203, 320, 28);

        btn_test.setText("Test Connection");
        btn_test.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_testActionPerformed(evt);
            }
        });
        getContentPane().add(btn_test);
        btn_test.setBounds(20, 250, 150, 30);

        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_historyActionPerformed(evt);
            }
        });
        getContentPane().add(btn_history);
        btn_history.setBounds(180, 250, 130, 30);

        lbl_status.setText("Chưa kết nối.");
        lbl_status.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        getContentPane().add(lbl_status);
        lbl_status.setBounds(20, 292, 450, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_testActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_testActionPerformed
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
    }//GEN-LAST:event_btn_testActionPerformed

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_historyActionPerformed
        new frm_LichSu().setVisible(true);
    }//GEN-LAST:event_btn_historyActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_history, btn_test;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6, lbl_status;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JTextField txt_database, txt_port, txt_server, txt_user;
    // End of variables declaration//GEN-END:variables
}
