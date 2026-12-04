package week_01;

import javax.swing.JOptionPane;

/** Bài nâng cao 02: phân tích (tấn công) mật mã cổ điển. */
public class frm_TanCong extends javax.swing.JFrame {

    private javax.swing.JTextArea txt_cipher, txt_result;
    private javax.swing.JTextField txt_known_plain, txt_known_cipher;
    private javax.swing.JButton btn_bruteforce, btn_frequency, btn_known;
    private javax.swing.JLabel lbl_status;

    public frm_TanCong() {
        initComponents();
        setLocationRelativeTo(null);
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

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Phân tích mật mã cổ điển");
        getContentPane().setLayout(null);

        label("PHÂN TÍCH (TẤN CÔNG) MẬT MÃ CỔ ĐIỂN", 20, 12, 620, 34).setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
        label("Ciphertext:", 20, 58, 130, 22);
        txt_cipher = new javax.swing.JTextArea(2, 20);
        txt_cipher.setLineWrap(true);
        javax.swing.JScrollPane sp1 = new javax.swing.JScrollPane(txt_cipher);
        sp1.setBounds(150, 58, 480, 50);
        getContentPane().add(sp1);

        btn_bruteforce = button("Brute Force Caesar", 150, 118, 170);
        btn_bruteforce.addActionListener(evt -> btn_bruteforceActionPerformed(evt));
        btn_frequency = button("Frequency Analysis", 330, 118, 170);
        btn_frequency.addActionListener(evt -> btn_frequencyActionPerformed(evt));

        label("Bản rõ đã biết:", 20, 164, 130, 22);
        txt_known_plain = new javax.swing.JTextField("HELLO");
        txt_known_plain.setBounds(150, 161, 140, 28);
        getContentPane().add(txt_known_plain);
        label("Bản mã:", 305, 164, 60, 22);
        txt_known_cipher = new javax.swing.JTextField("RIJVS");
        txt_known_cipher.setBounds(365, 161, 140, 28);
        getContentPane().add(txt_known_cipher);
        btn_known = button("Known Plaintext (Vigenere)", 150, 200, 220);
        btn_known.addActionListener(evt -> btn_knownActionPerformed(evt));

        label("Kết quả:", 20, 246, 130, 22);
        txt_result = new javax.swing.JTextArea(3, 20);
        txt_result.setLineWrap(false);
        txt_result.setEditable(false);
        txt_result.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 13));
        javax.swing.JScrollPane sp2 = new javax.swing.JScrollPane(txt_result);
        sp2.setBounds(150, 246, 480, 250);
        getContentPane().add(sp2);

        lbl_status = label("Sẵn sàng.", 150, 504, 480, 22);

        getContentPane().setPreferredSize(new java.awt.Dimension(650, 540));
        pack();
    }

    private void btn_bruteforceActionPerformed(java.awt.event.ActionEvent evt) {
        String cipher = txt_cipher.getText().trim();
        if (cipher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext.");
            return;
        }
        txt_result.setText(AttackDemos.caesarBruteForce(cipher));
        txt_result.setCaretPosition(0);
        lbl_status.setText("Đã thử đủ 26 khóa Caesar.");
    }

    private void btn_frequencyActionPerformed(java.awt.event.ActionEvent evt) {
        String cipher = txt_cipher.getText().trim();
        if (cipher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext.");
            return;
        }
        txt_result.setText(AttackDemos.frequency(cipher));
        txt_result.setCaretPosition(0);
        lbl_status.setText("Đã thống kê tần suất chữ cái.");
    }

    private void btn_knownActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String key = AttackDemos.knownPlaintext(txt_known_plain.getText(), txt_known_cipher.getText());
            txt_result.setText("Khóa Vigenère suy ra từng vị trí: " + key
                    + "\nNếu khóa ngắn hơn bản rõ, khóa sẽ lặp lại (KEY KEY ...).");
            lbl_status.setText("Khóa suy ra: " + key);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_TanCong().setVisible(true));
    }
}
