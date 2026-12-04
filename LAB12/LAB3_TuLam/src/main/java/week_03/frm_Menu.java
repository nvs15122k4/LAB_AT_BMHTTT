package week_03;

/** Menu chính LAB 3 - Mã hóa khóa công khai. */
public class frm_Menu extends javax.swing.JFrame {

    private javax.swing.JButton btn_rsa, btn_ecc, btn_rsaaes, btn_signature, btn_sql, btn_history;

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
        setTitle("LAB 3 - Mã hóa khóa công khai");
        getContentPane().setLayout(null);

        javax.swing.JLabel t = new javax.swing.JLabel("LAB 3 - MÃ HÓA KHÓA CÔNG KHAI");
        t.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 20));
        t.setBounds(20, 12, 640, 38);
        getContentPane().add(t);
        javax.swing.JLabel s = new javax.swing.JLabel("Chọn một bài để mở form tương ứng (bài 3.1 chạy RSADemo.java bằng Run File):");
        s.setBounds(20, 56, 640, 22);
        getContentPane().add(s);

        btn_rsa = add("3.2 RSA (Swing)", 20, 94, evt -> new frm_RSA().setVisible(true));
        btn_ecc = add("3.3 ECC", 240, 94, evt -> new frm_ECC().setVisible(true));
        btn_rsaaes = add("3.4 RSA + AES", 20, 138, evt -> new frm_RSA_AES().setVisible(true));
        btn_signature = add("3.5 Chữ ký ECDSA", 240, 138, evt -> new frm_ECC_Signature().setVisible(true));
        btn_sql = add("Kết nối SQL Server", 20, 182, evt -> new frm_KetNoiSQL().setVisible(true));
        btn_history = add("Xem lịch sử", 240, 182, evt -> new frm_LichSu().setVisible(true));

        getContentPane().setPreferredSize(new java.awt.Dimension(480, 240));
        pack();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
