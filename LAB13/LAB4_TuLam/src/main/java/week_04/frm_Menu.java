package week_04;

/** Menu chính LAB 4 - Diffie-Hellman và TCP Socket. */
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
        btn_alice = new javax.swing.JButton();
        btn_bob = new javax.swing.JButton();
        btn_descs = new javax.swing.JButton();
        btn_server = new javax.swing.JButton();
        btn_client = new javax.swing.JButton();
        btn_sql = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 4 - Diffie-Hellman và Socket");
        setPreferredSize(new java.awt.Dimension(706, 279));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 20));
        jLabel1.setText("LAB 4 - DIFFIE-HELLMAN VÀ TCP SOCKET");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 12, 640, 38);

        jLabel2.setText("Chọn form cần mở (có thể mở nhiều form cùng lúc):");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 56, 640, 22);

        btn_alice.setText("4.1 Alice");
        btn_alice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_aliceActionPerformed(evt);
            }
        });
        getContentPane().add(btn_alice);
        btn_alice.setBounds(20, 94, 200, 30);

        btn_bob.setText("4.1 Bob");
        btn_bob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_bobActionPerformed(evt);
            }
        });
        getContentPane().add(btn_bob);
        btn_bob.setBounds(240, 94, 200, 30);

        btn_descs.setText("4.1 DESCS");
        btn_descs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_descsActionPerformed(evt);
            }
        });
        getContentPane().add(btn_descs);
        btn_descs.setBounds(460, 94, 200, 30);

        btn_server.setText("4.2 Socket Server");
        btn_server.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_serverActionPerformed(evt);
            }
        });
        getContentPane().add(btn_server);
        btn_server.setBounds(20, 138, 200, 30);

        btn_client.setText("4.2 Socket Client");
        btn_client.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_clientActionPerformed(evt);
            }
        });
        getContentPane().add(btn_client);
        btn_client.setBounds(240, 138, 200, 30);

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

    private void btn_aliceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_aliceActionPerformed
        new frm_Alice().setVisible(true);
    }//GEN-LAST:event_btn_aliceActionPerformed

    private void btn_bobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_bobActionPerformed
        new frm_Bob().setVisible(true);
    }//GEN-LAST:event_btn_bobActionPerformed

    private void btn_descsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_descsActionPerformed
        new frm_DESCS().setVisible(true);
    }//GEN-LAST:event_btn_descsActionPerformed

    private void btn_serverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_serverActionPerformed
        new frm_socket_Server().setVisible(true);
    }//GEN-LAST:event_btn_serverActionPerformed

    private void btn_clientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_clientActionPerformed
        new frm_socket_Client().setVisible(true);
    }//GEN-LAST:event_btn_clientActionPerformed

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
    private javax.swing.JButton btn_alice, btn_bob, btn_client, btn_descs, btn_history, btn_server, btn_sql;
    private javax.swing.JLabel jLabel1, jLabel2;
    // End of variables declaration//GEN-END:variables
}
