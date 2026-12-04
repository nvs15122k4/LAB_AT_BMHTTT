package week_01;

import javax.swing.JOptionPane;

/** Bài nâng cao 02: phân tích (tấn công) mật mã cổ điển. */
public class frm_TanCong extends javax.swing.JFrame {


    public frm_TanCong() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_cipher = new javax.swing.JTextArea();
        btn_bruteforce = new javax.swing.JButton();
        btn_frequency = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        txt_known_plain = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txt_known_cipher = new javax.swing.JTextField();
        btn_known = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txt_result = new javax.swing.JTextArea();
        lbl_status = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Phân tích mật mã cổ điển");
        setPreferredSize(new java.awt.Dimension(666, 579));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18));
        jLabel1.setText("PHÂN TÍCH (TẤN CÔNG) MẬT MÃ CỔ ĐIỂN");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 620, 34);

        jLabel2.setText("Ciphertext:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 58, 130, 22);

        txt_cipher.setColumns(20);
        txt_cipher.setLineWrap(true);
        txt_cipher.setRows(2);

        jScrollPane1.setViewportView(txt_cipher);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(150, 58, 480, 50);

        btn_bruteforce.setText("Brute Force Caesar");
        btn_bruteforce.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_bruteforceActionPerformed(evt);
            }
        });
        getContentPane().add(btn_bruteforce);
        btn_bruteforce.setBounds(150, 118, 170, 30);

        btn_frequency.setText("Frequency Analysis");
        btn_frequency.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_frequencyActionPerformed(evt);
            }
        });
        getContentPane().add(btn_frequency);
        btn_frequency.setBounds(330, 118, 170, 30);

        jLabel3.setText("Bản rõ đã biết:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 164, 130, 22);

        txt_known_plain.setText("HELLO");
        getContentPane().add(txt_known_plain);
        txt_known_plain.setBounds(150, 161, 140, 28);

        jLabel4.setText("Bản mã:");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(305, 164, 60, 22);

        txt_known_cipher.setText("RIJVS");
        getContentPane().add(txt_known_cipher);
        txt_known_cipher.setBounds(365, 161, 140, 28);

        btn_known.setText("Known Plaintext (Vigenere)");
        btn_known.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_knownActionPerformed(evt);
            }
        });
        getContentPane().add(btn_known);
        btn_known.setBounds(150, 200, 220, 30);

        jLabel5.setText("Kết quả:");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(20, 246, 130, 22);

        txt_result.setEditable(false);
        txt_result.setColumns(20);
        txt_result.setRows(3);

        jScrollPane2.setViewportView(txt_result);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(150, 246, 480, 250);

        lbl_status.setText("Sẵn sàng.");
        getContentPane().add(lbl_status);
        lbl_status.setBounds(150, 504, 480, 22);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_bruteforceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_bruteforceActionPerformed
        String cipher = txt_cipher.getText().trim();
        if (cipher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext.");
            return;
        }
        txt_result.setText(AttackDemos.caesarBruteForce(cipher));
        txt_result.setCaretPosition(0);
        lbl_status.setText("Đã thử đủ 26 khóa Caesar.");
    }//GEN-LAST:event_btn_bruteforceActionPerformed

    private void btn_frequencyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_frequencyActionPerformed
        String cipher = txt_cipher.getText().trim();
        if (cipher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext.");
            return;
        }
        txt_result.setText(AttackDemos.frequency(cipher));
        txt_result.setCaretPosition(0);
        lbl_status.setText("Đã thống kê tần suất chữ cái.");
    }//GEN-LAST:event_btn_frequencyActionPerformed

    private void btn_knownActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_knownActionPerformed
        try {
            String key = AttackDemos.knownPlaintext(txt_known_plain.getText(), txt_known_cipher.getText());
            txt_result.setText("Khóa Vigenère suy ra từng vị trí: " + key
                    + "\nNếu khóa ngắn hơn bản rõ, khóa sẽ lặp lại (KEY KEY ...).");
            lbl_status.setText("Khóa suy ra: " + key);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_knownActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_TanCong().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_bruteforce, btn_frequency, btn_known;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, lbl_status;
    private javax.swing.JScrollPane jScrollPane1, jScrollPane2;
    private javax.swing.JTextArea txt_cipher, txt_result;
    private javax.swing.JTextField txt_known_cipher, txt_known_plain;
    // End of variables declaration//GEN-END:variables
}
