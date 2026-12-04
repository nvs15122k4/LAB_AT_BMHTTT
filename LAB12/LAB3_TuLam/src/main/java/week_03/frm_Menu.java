package week_03;

/** Menu chính LAB 3 - Mã hóa khóa công khai. */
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
        btn_rsa = new javax.swing.JButton();
        btn_ecc = new javax.swing.JButton();
        btn_rsaaes = new javax.swing.JButton();
        btn_signature = new javax.swing.JButton();
        btn_sql = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 3 - Mã hóa khóa công khai");
        setPreferredSize(new java.awt.Dimension(496, 279));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 20));
        jLabel1.setText("LAB 3 - MÃ HÓA KHÓA CÔNG KHAI");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 640, 38);

        jLabel2.setText("Chọn một bài để mở form tương ứng (bài 3.1 chạy RSADemo.java bằng Run File):");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 56, 640, 22);

        btn_rsa.setText("3.2 RSA (Swing)");
        btn_rsa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_rsaActionPerformed(evt);
            }
        });
        getContentPane().add(btn_rsa);
        btn_rsa.setBounds(20, 94, 200, 30);

        btn_ecc.setText("3.3 ECC");
        btn_ecc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eccActionPerformed(evt);
            }
        });
        getContentPane().add(btn_ecc);
        btn_ecc.setBounds(240, 94, 200, 30);

        btn_rsaaes.setText("3.4 RSA + AES");
        btn_rsaaes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_rsaaesActionPerformed(evt);
            }
        });
        getContentPane().add(btn_rsaaes);
        btn_rsaaes.setBounds(20, 138, 200, 30);

        btn_signature.setText("3.5 Chữ ký ECDSA");
        btn_signature.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_signatureActionPerformed(evt);
            }
        });
        getContentPane().add(btn_signature);
        btn_signature.setBounds(240, 138, 200, 30);

        btn_sql.setText("Kết nối SQL Server");
        btn_sql.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_sqlActionPerformed(evt);
            }
        });
        getContentPane().add(btn_sql);
        btn_sql.setBounds(20, 182, 200, 30);

        btn_history.setText("Xem lịch sử");
        btn_history.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_historyActionPerformed(evt);
            }
        });
        getContentPane().add(btn_history);
        btn_history.setBounds(240, 182, 200, 30);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_rsaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_rsaActionPerformed
        new frm_RSA().setVisible(true);
    }//GEN-LAST:event_btn_rsaActionPerformed

    private void btn_eccActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eccActionPerformed
        new frm_ECC().setVisible(true);
    }//GEN-LAST:event_btn_eccActionPerformed

    private void btn_rsaaesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_rsaaesActionPerformed
        new frm_RSA_AES().setVisible(true);
    }//GEN-LAST:event_btn_rsaaesActionPerformed

    private void btn_signatureActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_signatureActionPerformed
        new frm_ECC_Signature().setVisible(true);
    }//GEN-LAST:event_btn_signatureActionPerformed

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
    private javax.swing.JButton btn_ecc, btn_history, btn_rsa, btn_rsaaes, btn_signature, btn_sql;
    private javax.swing.JLabel jLabel1, jLabel2;
    // End of variables declaration//GEN-END:variables
}
