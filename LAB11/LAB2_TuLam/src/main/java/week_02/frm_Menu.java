package week_02;

/** Cửa sổ chính: mở từng form của bài lab (chạy khi Run Project / F6). */
public class frm_Menu extends javax.swing.JFrame {

    private javax.swing.JButton btn_des, btn_tripledes, btn_aes, btn_rc4, btn_twofish, btn_aesctr, btn_sql, btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private javax.swing.JButton button(String text, int x, int y, Runnable open) {
        javax.swing.JButton b = new javax.swing.JButton(text);
        b.setBounds(x, y, 200, 30);
        b.addActionListener(evt -> open.run());
        getContentPane().add(b);
        return b;
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 2 - Mã hóa đối xứng hiện đại");
        getContentPane().setLayout(null);

        javax.swing.JLabel t = new javax.swing.JLabel("LAB 2 - MÃ HÓA ĐỐI XỨNG HIỆN ĐẠI");
        t.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 20));
        t.setBounds(20, 14, 640, 38);
        getContentPane().add(t);
        javax.swing.JLabel s = new javax.swing.JLabel("Chọn một bài để mở form tương ứng:");
        s.setBounds(20, 58, 640, 22);
        getContentPane().add(s);

        btn_des = button("2.1 DES", 20, 90, () -> new frm_DES().setVisible(true));
        btn_tripledes = button("2.2 TripleDES", 240, 90, () -> new frm_TripleDES().setVisible(true));
        btn_aes = button("2.3 AES + Login", 460, 90, () -> new frm_AES().setVisible(true));
        btn_rc4 = button("2.4 RC4", 20, 130, () -> new frm_RC4().setVisible(true));
        btn_twofish = button("2.5 Twofish", 240, 130, () -> new frm_Twofish().setVisible(true));
        btn_aesctr = button("2.6 Nâng cao - AES-CTR", 460, 130, () -> new frm_AES_CTR().setVisible(true));
        btn_sql = button("Kết nối SQL Server", 20, 180, () -> new frm_KetNoiSQL().setVisible(true));
        btn_history = button("Xem lịch sử", 240, 180, () -> new frm_LichSu().setVisible(true));

        javax.swing.JLabel n = new javax.swing.JLabel("Bài nâng cao 02 (AES-CBC) viết bằng Python: chạy tệp aes_cbc_gui.py.");
        n.setBounds(20, 228, 640, 22);
        getContentPane().add(n);

        getContentPane().setPreferredSize(new java.awt.Dimension(680, 270));
        pack();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
