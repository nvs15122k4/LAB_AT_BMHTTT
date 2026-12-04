package week_04;

import java.net.Socket;
import javax.swing.JOptionPane;

/** Socket Client - DH + AES-GCM (giao diện Swing dựng bằng mã, cùng tên biến như đề). */
public class frm_socket_Client extends javax.swing.JFrame {

    private SocketProtocol.Channel channel;   // null = chưa kết nối

    private javax.swing.JTextField txt_host, txt_port;
    private javax.swing.JTextArea txt_message, txt_log;
    private javax.swing.JButton btn_connect, btn_disconnect, btn_send;
    private javax.swing.JLabel lbl_status;

    public frm_socket_Client() {
        initComponents();
        setLocationRelativeTo(null);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
    }

    private javax.swing.JLabel label(String text, int x, int y, int w, int h) {
        javax.swing.JLabel l = new javax.swing.JLabel(text);
        l.setBounds(x, y, w, h);
        getContentPane().add(l);
        return l;
    }

    private javax.swing.JButton button(String text, int x, int y, int w) {
        javax.swing.JButton b = new javax.swing.JButton(text);
        b.setBounds(x, y, w, 30);
        getContentPane().add(b);
        return b;
    }

    private javax.swing.JTextArea area(int x, int y, int w, int h, boolean editable) {
        javax.swing.JTextArea t = new javax.swing.JTextArea(2, 20);
        t.setLineWrap(true);
        t.setEditable(editable);
        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(t);
        sp.setBounds(x, y, w, h);
        getContentPane().add(sp);
        return t;
    }

    private javax.swing.JTextField field(String text, int x, int y, int w, boolean editable) {
        javax.swing.JTextField t = new javax.swing.JTextField(text);
        t.setBounds(x, y, w, 28);
        t.setEditable(editable);
        getContentPane().add(t);
        return t;
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Socket Client - DH + AES-GCM");
        getContentPane().setLayout(null);

        label("TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)", 20, 12, 680, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        label("Server IP:", 20, 62, 70, 22);
        txt_host = field("127.0.0.1", 95, 59, 150, true);
        label("Port:", 260, 62, 40, 22);
        txt_port = field("12345", 300, 59, 80, true);
        btn_connect = button("Connect", 395, 58, 110);
        btn_connect.addActionListener(evt -> btn_connectActionPerformed(evt));
        btn_disconnect = button("Disconnect", 515, 58, 120);
        btn_disconnect.addActionListener(evt -> btn_disconnectActionPerformed(evt));
        label("Thông điệp:", 20, 98, 640, 22);
        txt_message = area(20, 122, 660, 70, true);
        btn_send = button("Send to Server", 20, 202, 160);
        btn_send.addActionListener(evt -> btn_sendActionPerformed(evt));
        label("Nhật ký phía Client:", 20, 242, 640, 22);
        txt_log = area(20, 266, 660, 130, false);
        lbl_status = label("Chưa kết nối.", 20, 408, 660, 24);

        getContentPane().setPreferredSize(new java.awt.Dimension(700, 444));
        pack();
    }

    private void btn_connectActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btn_sendActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btn_disconnectActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_socket_Client().setVisible(true));
    }
}
