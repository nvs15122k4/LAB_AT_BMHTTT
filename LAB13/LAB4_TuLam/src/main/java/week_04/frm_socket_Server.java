package week_04;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/** Socket Server - DH + AES-GCM (giao diện Swing dựng bằng mã, cùng tên biến như đề). */
public class frm_socket_Server extends javax.swing.JFrame {

    private ServerWorker worker;     // server chạy ở luồng nền

    private javax.swing.JTextField txt_port;
    private javax.swing.JTextArea txt_log;
    private javax.swing.JButton btn_start, btn_stop;
    private javax.swing.JLabel lbl_status;

    public frm_socket_Server() {
        initComponents();
        setLocationRelativeTo(null);
        btn_stop.setEnabled(false);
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
        setTitle("Socket Server - DH + AES-GCM");
        getContentPane().setLayout(null);

        label("TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)", 20, 12, 680, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        label("Port:", 20, 62, 60, 22);
        txt_port = field("12345", 80, 59, 100, true);
        btn_start = button("Start", 200, 58, 100);
        btn_start.addActionListener(evt -> btn_startActionPerformed(evt));
        btn_stop = button("Stop", 310, 58, 100);
        btn_stop.addActionListener(evt -> btn_stopActionPerformed(evt));
        label("Nhật ký: bản mã nhận được và bản rõ sau khi giải mã", 20, 98, 640, 22);
        txt_log = area(20, 122, 660, 260, false);
        lbl_status = label("Server chưa chạy.", 20, 394, 660, 24);

        getContentPane().setPreferredSize(new java.awt.Dimension(700, 430));
        pack();
    }

    /** Thêm một dòng vào ô nhật ký (an toàn khi gọi từ luồng nền). */
    private void log(String line) {
        SwingUtilities.invokeLater(() -> txt_log.append(line + "\n"));
    }

    private void btn_startActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btn_stopActionPerformed(java.awt.event.ActionEvent evt) {
        if (worker != null) {
            worker.stop();
        }
        btn_start.setEnabled(true);
        btn_stop.setEnabled(false);
        lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_socket_Server().setVisible(true));
    }
}
