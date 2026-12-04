package week_02;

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
        btn_des = new javax.swing.JButton();
        btn_tripledes = new javax.swing.JButton();
        btn_aes = new javax.swing.JButton();
        btn_rc4 = new javax.swing.JButton();
        btn_twofish = new javax.swing.JButton();
        btn_aesctr = new javax.swing.JButton();
        btn_sql = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 2 - Mã hóa đối xứng hiện đại");
        setPreferredSize(new java.awt.Dimension(696, 309));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 20));
        jLabel1.setText("LAB 2 - MÃ HÓA ĐỐI XỨNG HIỆN ĐẠI");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 14, 640, 38);

        jLabel2.setText("Chọn một bài để mở form tương ứng:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 58, 640, 22);

        btn_des.setText("2.1 DES");
        btn_des.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_desActionPerformed(evt);
            }
        });
        getContentPane().add(btn_des);
        btn_des.setBounds(20, 90, 200, 30);

        btn_tripledes.setText("2.2 TripleDES");
        btn_tripledes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tripledesActionPerformed(evt);
            }
        });
        getContentPane().add(btn_tripledes);
        btn_tripledes.setBounds(240, 90, 200, 30);

        btn_aes.setText("2.3 AES + Login");
        btn_aes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_aesActionPerformed(evt);
            }
        });
        getContentPane().add(btn_aes);
        btn_aes.setBounds(460, 90, 200, 30);

        btn_rc4.setText("2.4 RC4");
        btn_rc4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_rc4ActionPerformed(evt);
            }
        });
        getContentPane().add(btn_rc4);
        btn_rc4.setBounds(20, 130, 200, 30);

        btn_twofish.setText("2.5 Twofish");
        btn_twofish.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_twofishActionPerformed(evt);
            }
        });
        getContentPane().add(btn_twofish);
        btn_twofish.setBounds(240, 130, 200, 30);

        btn_aesctr.setText("2.6 Nâng cao - AES-CTR");
        btn_aesctr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_aesctrActionPerformed(evt);
            }
        });
        getContentPane().add(btn_aesctr);
        btn_aesctr.setBounds(460, 130, 200, 30);

        btn_sql.setText("Kết nối SQL Server");
        btn_sql.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_sqlActionPerformed(evt);
            }
        });
        getContentPane().add(btn_sql);
        btn_sql.setBounds(20, 180, 200, 30);

        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_historyActionPerformed(evt);
            }
        });
        getContentPane().add(btn_history);
        btn_history.setBounds(240, 180, 200, 30);

        jLabel3.setText("Bài nâng cao 02 (AES-CBC) viết bằng Python: chạy tệp aes_cbc_gui.py.");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 228, 640, 22);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_desActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_desActionPerformed
        new frm_DES().setVisible(true);
    }//GEN-LAST:event_btn_desActionPerformed

    private void btn_tripledesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tripledesActionPerformed
        new frm_TripleDES().setVisible(true);
    }//GEN-LAST:event_btn_tripledesActionPerformed

    private void btn_aesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_aesActionPerformed
        new frm_AES().setVisible(true);
    }//GEN-LAST:event_btn_aesActionPerformed

    private void btn_rc4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_rc4ActionPerformed
        new frm_RC4().setVisible(true);
    }//GEN-LAST:event_btn_rc4ActionPerformed

    private void btn_twofishActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_twofishActionPerformed
        new frm_Twofish().setVisible(true);
    }//GEN-LAST:event_btn_twofishActionPerformed

    private void btn_aesctrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_aesctrActionPerformed
        new frm_AES_CTR().setVisible(true);
    }//GEN-LAST:event_btn_aesctrActionPerformed

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_sqlActionPerformed
        new frm_KetNoiSQL().setVisible(true);
    }//GEN-LAST:event_btn_sqlActionPerformed

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_historyActionPerformed
        new frm_LichSu().setVisible(true);
    }//GEN-LAST:event_btn_historyActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_aes, btn_aesctr, btn_des, btn_history, btn_rc4, btn_sql, btn_tripledes, btn_twofish;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3;
    // End of variables declaration//GEN-END:variables
}
