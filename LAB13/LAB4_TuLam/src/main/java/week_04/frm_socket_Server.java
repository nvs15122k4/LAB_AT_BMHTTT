package week_04;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/** Socket Server - DH + AES-GCM (giao diện Swing dựng bằng mã, cùng tên biến như đề). */
public class frm_socket_Server extends javax.swing.JFrame {

    private ServerWorker worker;     // server chạy ở luồng nền


    public frm_socket_Server() {
        initComponents();
        setLocationRelativeTo(null);
        btn_stop.setEnabled(false);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_port = new javax.swing.JTextField();
        btn_start = new javax.swing.JButton();
        btn_stop = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_log = new javax.swing.JTextArea();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Socket Server - DH + AES-GCM");
        setPreferredSize(new java.awt.Dimension(716, 469));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18));
        jLabel1.setText("TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 680, 34);

        jLabel2.setText("Port:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 62, 60, 22);

        txt_port.setText("12345");
        getContentPane().add(txt_port);
        txt_port.setBounds(80, 59, 100, 28);

        btn_start.setText("Start");
        btn_start.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_startActionPerformed(evt);
            }
        });
        getContentPane().add(btn_start);
        btn_start.setBounds(200, 58, 100, 30);

        btn_stop.setText("Stop");
        btn_stop.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_stopActionPerformed(evt);
            }
        });
        getContentPane().add(btn_stop);
        btn_stop.setBounds(310, 58, 100, 30);

        jLabel3.setText("Nhật ký: bản mã nhận được và bản rõ sau khi giải mã");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 98, 640, 22);

        txt_log.setEditable(false);
        txt_log.setColumns(20);
        txt_log.setLineWrap(true);
        txt_log.setRows(2);

        jScrollPane1.setViewportView(txt_log);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 122, 660, 260);

        lbl_status.setText("Server chưa chạy.");
        getContentPane().add(lbl_status);
        lbl_status.setBounds(20, 394, 660, 24);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /** Thêm một dòng vào ô nhật ký (an toàn khi gọi từ luồng nền). */
    private void log(String line) {
        SwingUtilities.invokeLater(() -> txt_log.append(line + "\n"));
    }

    private void btn_startActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_startActionPerformed
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            worker = new ServerWorker(port, this::log);
            worker.start();
            btn_start.setEnabled(false);
            btn_stop.setEnabled(true);
            lbl_status.setText("Đang chạy ở cổng " + port + ". " + HistoryDao.tryInsert("Server", "START " + port, "SUCCESS"));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không mở được cổng: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_startActionPerformed

    private void btn_stopActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_stopActionPerformed
        if (worker != null) {
            worker.stop();
        }
        btn_start.setEnabled(true);
        btn_stop.setEnabled(false);
        lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));
    }//GEN-LAST:event_btn_stopActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_socket_Server().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_start, btn_stop;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, lbl_status;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt_log;
    private javax.swing.JTextField txt_port;
    // End of variables declaration//GEN-END:variables
}
