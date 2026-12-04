package week_04;

/** Menu chính LAB 4 - Diffie-Hellman và TCP Socket. */
public class frm_Menu extends javax.swing.JFrame {

    private javax.swing.JButton btn_alice, btn_bob, btn_descs, btn_server, btn_client, btn_sql, btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private javax.swing.JButton add(String text, int x, int y, java.awt.event.ActionListener l) {
        javax.swing.JButton b = new javax.swing.JButton(text);
        b.setBounds(x, y, 200, 30);
        b.addActionListener(l);
        getContentPane().add(b);
        return b;
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 4 - Diffie-Hellman và Socket");
        getContentPane().setLayout(null);

        javax.swing.JLabel t = new javax.swing.JLabel("LAB 4 - DIFFIE-HELLMAN VÀ TCP SOCKET");
        t.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 20));
        t.setBounds(20, 12, 640, 38);
        getContentPane().add(t);
        javax.swing.JLabel s = new javax.swing.JLabel("Chọn form cần mở (có thể mở nhiều form cùng lúc):");
        s.setBounds(20, 56, 640, 22);
        getContentPane().add(s);

        btn_alice = add("4.1 Alice", 20, 94, evt -> new frm_Alice().setVisible(true));
        btn_bob = add("4.1 Bob", 240, 94, evt -> new frm_Bob().setVisible(true));
        btn_descs = add("4.1 DESCS", 460, 94, evt -> new frm_DESCS().setVisible(true));
        btn_server = add("4.2 Socket Server", 20, 138, evt -> new frm_socket_Server().setVisible(true));
        btn_client = add("4.2 Socket Client", 240, 138, evt -> new frm_socket_Client().setVisible(true));
        btn_sql = add("Kết nối SQL Server", 20, 182, evt -> new frm_KetNoiSQL().setVisible(true));
        btn_history = add("Xem lịch sử", 240, 182, evt -> new frm_LichSu().setVisible(true));

        getContentPane().setPreferredSize(new java.awt.Dimension(690, 240));
        pack();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
