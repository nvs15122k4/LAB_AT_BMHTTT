package week_04;

import java.net.Socket;
import javax.swing.JOptionPane;

/** Socket Client - DH + AES-GCM (giao diện Swing dựng bằng mã, cùng tên biến như đề). */
public class frm_socket_Client extends javax.swing.JFrame {

    private SocketProtocol.Channel channel;   // null = chưa kết nối


    public frm_socket_Client() {
        initComponents();
        setLocationRelativeTo(null);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_host = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txt_port = new javax.swing.JTextField();
        btn_connect = new javax.swing.JButton();
        btn_disconnect = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_message = new javax.swing.JTextArea();
        btn_send = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_log = new javax.swing.JTextArea();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Socket Client - DH + AES-GCM");
        setPreferredSize(new java.awt.Dimension(716, 483));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18));
        jLabel1.setText("TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 680, 34);

        jLabel2.setText("Server IP:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 62, 70, 22);

        txt_host.setText("127.0.0.1");
        getContentPane().add(txt_host);
        txt_host.setBounds(95, 59, 150, 28);

        jLabel3.setText("Port:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(260, 62, 40, 22);

        txt_port.setText("12345");
        getContentPane().add(txt_port);
        txt_port.setBounds(300, 59, 80, 28);

        btn_connect.setText("Connect");
        btn_connect.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_connectActionPerformed(evt);
            }
        });
        getContentPane().add(btn_connect);
        btn_connect.setBounds(395, 58, 110, 30);

        btn_disconnect.setText("Disconnect");
        btn_disconnect.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_disconnectActionPerformed(evt);
            }
        });
        getContentPane().add(btn_disconnect);
        btn_disconnect.setBounds(515, 58, 120, 30);

        jLabel4.setText("Thông điệp:");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 98, 640, 22);

        txt_message.setColumns(20);
        txt_message.setLineWrap(true);
        txt_message.setRows(2);

        jScrollPane1.setViewportView(txt_message);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 122, 660, 70);

        btn_send.setText("Send to Server");
        btn_send.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_sendActionPerformed(evt);
            }
        });
        getContentPane().add(btn_send);
        btn_send.setBounds(20, 202, 160, 30);

        jLabel5.setText("Nhật ký phía Client:");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(20, 242, 640, 22);

        txt_log.setEditable(false);
        txt_log.setColumns(20);
        txt_log.setLineWrap(true);
        txt_log.setRows(2);

        jScrollPane2.setViewportView(txt_log);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(20, 266, 660, 130);

        lbl_status.setText("Chưa kết nối.");
        getContentPane().add(lbl_status);
        lbl_status.setBounds(20, 408, 660, 24);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_connectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_connectActionPerformed
        try {
            String host = txt_host.getText().trim();
            int port = Integer.parseInt(txt_port.getText().trim());
            Socket socket = new Socket(host, port);
            channel = SocketProtocol.client(socket);          // bắt tay Diffie-Hellman
            txt_log.append("Đã kết nối " + host + ":" + port + " | vân tay khóa AES = " + channel.keyFingerprint() + "\n");
            btn_connect.setEnabled(false);
            btn_send.setEnabled(true);
            btn_disconnect.setEnabled(true);
            lbl_status.setText("Đã kết nối. " + HistoryDao.tryInsert("Client", "CONNECT " + host + ":" + port, "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "CONNECT", "FAIL");
            JOptionPane.showMessageDialog(this, "Không kết nối được (Server đã Start chưa?): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_connectActionPerformed

    private void btn_sendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_sendActionPerformed
        String message = txt_message.getText();
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập thông điệp.");
            return;
        }
        try {
            String ciphertext = channel.send(message);
            txt_log.append("Đã gửi ciphertext: " + ciphertext + "\n");
            lbl_status.setText("Đã gửi " + message.length() + " ký tự. " + HistoryDao.tryInsert("Client", "SEND", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "SEND", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_sendActionPerformed

    private void btn_disconnectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_disconnectActionPerformed
        try {
            channel.close();
        } catch (Exception ex) {
            // bỏ qua lỗi khi đóng
        }
        channel = null;
        txt_log.append("Đã ngắt kết nối.\n");
        btn_connect.setEnabled(true);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
        lbl_status.setText("Đã ngắt kết nối. " + HistoryDao.tryInsert("Client", "DISCONNECT", "SUCCESS"));
    }//GEN-LAST:event_btn_disconnectActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_socket_Client().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_connect, btn_disconnect, btn_send;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, lbl_status;
    private javax.swing.JScrollPane jScrollPane1, jScrollPane2;
    private javax.swing.JTextArea txt_log, txt_message;
    private javax.swing.JTextField txt_host, txt_port;
    // End of variables declaration//GEN-END:variables
}
