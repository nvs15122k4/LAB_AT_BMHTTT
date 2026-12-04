package week_01;

/** Cửa sổ chính: mở từng form của bài lab (chạy khi Run Project / F6). */
public class frm_Menu extends javax.swing.JFrame {


    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btn_caesar = new javax.swing.JButton();
        btn_vigenere = new javax.swing.JButton();
        btn_railfence = new javax.swing.JButton();
        btn_playfair = new javax.swing.JButton();
        btn_transposition = new javax.swing.JButton();
        btn_autokey = new javax.swing.JButton();
        btn_tonghop = new javax.swing.JButton();
        btn_tancong = new javax.swing.JButton();
        btn_sql = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 1 - Mã hóa đối xứng cổ điển");
        setPreferredSize(new java.awt.Dimension(696, 309));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 20));
        jLabel1.setText("LAB 1 - MÃ HÓA ĐỐI XỨNG CỔ ĐIỂN");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 14, 640, 38);

        jLabel2.setText("Chọn một bài để mở form tương ứng:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 58, 640, 22);

        btn_caesar.setText("1.1 Caesar");
        btn_caesar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_caesarActionPerformed(evt);
            }
        });
        getContentPane().add(btn_caesar);
        btn_caesar.setBounds(20, 90, 200, 30);

        btn_vigenere.setText("1.2 Vigenère");
        btn_vigenere.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_vigenereActionPerformed(evt);
            }
        });
        getContentPane().add(btn_vigenere);
        btn_vigenere.setBounds(240, 90, 200, 30);

        btn_railfence.setText("1.3 Rail Fence");
        btn_railfence.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_railfenceActionPerformed(evt);
            }
        });
        getContentPane().add(btn_railfence);
        btn_railfence.setBounds(460, 90, 200, 30);

        btn_playfair.setText("1.4 Playfair");
        btn_playfair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_playfairActionPerformed(evt);
            }
        });
        getContentPane().add(btn_playfair);
        btn_playfair.setBounds(20, 130, 200, 30);

        btn_transposition.setText("1.5 Transposition");
        btn_transposition.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_transpositionActionPerformed(evt);
            }
        });
        getContentPane().add(btn_transposition);
        btn_transposition.setBounds(240, 130, 200, 30);

        btn_autokey.setText("1.6 Autokey");
        btn_autokey.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_autokeyActionPerformed(evt);
            }
        });
        getContentPane().add(btn_autokey);
        btn_autokey.setBounds(460, 130, 200, 30);

        btn_tonghop.setText("Nâng cao 01 - Tổng hợp");
        btn_tonghop.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tonghopActionPerformed(evt);
            }
        });
        getContentPane().add(btn_tonghop);
        btn_tonghop.setBounds(20, 180, 200, 30);

        btn_tancong.setText("Nâng cao 02 - Tấn công");
        btn_tancong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tancongActionPerformed(evt);
            }
        });
        getContentPane().add(btn_tancong);
        btn_tancong.setBounds(240, 180, 200, 30);

        btn_sql.setText("Kết nối SQL Server");
        btn_sql.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_sqlActionPerformed(evt);
            }
        });
        getContentPane().add(btn_sql);
        btn_sql.setBounds(460, 180, 200, 30);

        jLabel3.setText("Mỗi form mở ra là một cửa sổ riêng; đóng form con không làm tắt chương trình.");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 228, 640, 22);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_caesarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_caesarActionPerformed
        new frm_Caesar().setVisible(true);
    }//GEN-LAST:event_btn_caesarActionPerformed

    private void btn_vigenereActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_vigenereActionPerformed
        new frm_Vigenere().setVisible(true);
    }//GEN-LAST:event_btn_vigenereActionPerformed

    private void btn_railfenceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_railfenceActionPerformed
        new frm_RailFence().setVisible(true);
    }//GEN-LAST:event_btn_railfenceActionPerformed

    private void btn_playfairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_playfairActionPerformed
        new frm_Playfair().setVisible(true);
    }//GEN-LAST:event_btn_playfairActionPerformed

    private void btn_transpositionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_transpositionActionPerformed
        new frm_Transposition().setVisible(true);
    }//GEN-LAST:event_btn_transpositionActionPerformed

    private void btn_autokeyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_autokeyActionPerformed
        new frm_Autokey().setVisible(true);
    }//GEN-LAST:event_btn_autokeyActionPerformed

    private void btn_tonghopActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tonghopActionPerformed
        new frm_TongHop().setVisible(true);
    }//GEN-LAST:event_btn_tonghopActionPerformed

    private void btn_tancongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tancongActionPerformed
        new frm_TanCong().setVisible(true);
    }//GEN-LAST:event_btn_tancongActionPerformed

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_sqlActionPerformed
        new frm_KetNoiSQL().setVisible(true);
    }//GEN-LAST:event_btn_sqlActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_autokey, btn_caesar, btn_playfair, btn_railfence, btn_sql, btn_tancong, btn_tonghop, btn_transposition, btn_vigenere;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3;
    // End of variables declaration//GEN-END:variables
}
