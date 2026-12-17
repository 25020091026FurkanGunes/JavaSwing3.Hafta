/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package kutuphane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Ecrin Erva
 */
public class KitapEkrani extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(KitapEkrani.class.getName());

    /**
     * Creates new form KitapEkrani
     */
 public KitapEkrani() {
    initComponents();
    tabloyuGuncelle();

    setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);

    addWindowListener(new java.awt.event.WindowAdapter() {
        @Override
        public void windowClosed(java.awt.event.WindowEvent e) {
            AnaEkran.anaEkran.setVisible(true);
            AnaEkran.anaEkran.sayilariGuncelle();
        }
    });
}
private void tabloyuGuncelle() {

    DefaultTableModel model =
        (DefaultTableModel) tblKitaplar.getModel();

    model.setRowCount(0);

    for (Kitap kitap : AnaEkran.kitaplar) {
        model.addRow(new Object[]{
            kitap.getKitapNo(),
            kitap.getKitapAdi(),
            kitap.getYazar(),
            kitap.getYayinevi(),
            kitap.getDurum()
        });
    }
}
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtKitapNo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtKitapAdi = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtYazar = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtYayinevi = new javax.swing.JTextField();
        btnKitapEkle = new javax.swing.JButton();
        btnKitapSil = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKitaplar = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("KİTAP İŞLEMLERİ");
        jLabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jLabel1.setOpaque(true);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel2.setText("Kitap No");

        txtKitapNo.addActionListener(this::txtKitapNoActionPerformed);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel3.setText("Kitap Adı");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel4.setText("Yazar");

        txtYazar.addActionListener(this::txtYazarActionPerformed);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel5.setText("Yayınevi");

        btnKitapEkle.setBackground(new java.awt.Color(204, 0, 51));
        btnKitapEkle.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnKitapEkle.setForeground(new java.awt.Color(255, 255, 255));
        btnKitapEkle.setText("Kitap Ekle");
        btnKitapEkle.setOpaque(true);
        btnKitapEkle.addActionListener(this::btnKitapEkleActionPerformed);

        btnKitapSil.setBackground(new java.awt.Color(204, 0, 51));
        btnKitapSil.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnKitapSil.setForeground(new java.awt.Color(255, 255, 255));
        btnKitapSil.setText("Kitap Sil");
        btnKitapSil.setOpaque(true);
        btnKitapSil.addActionListener(this::btnKitapSilActionPerformed);

        tblKitaplar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Kitap No", "Kitap Adı", "Yazar", "Yayınevi", "Durum"
            }
        ));
        jScrollPane1.setViewportView(tblKitaplar);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel6.setText("Kayıtlı Kitaplar");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtKitapNo, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel5)
                                            .addComponent(jLabel6))
                                        .addGap(109, 109, 109))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(txtYayinevi, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtYazar, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtKitapAdi))
                                        .addGap(61, 61, 61)))
                                .addGap(9, 9, 9)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnKitapSil, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnKitapEkle, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addGap(26, 26, 26)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKitapNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtKitapAdi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnKitapEkle))
                .addGap(18, 18, 18)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtYazar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnKitapSil))
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtYayinevi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtYazarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtYazarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtYazarActionPerformed

    private void txtKitapNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKitapNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKitapNoActionPerformed

    private void btnKitapSilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKitapSilActionPerformed
String no = txtKitapNo.getText().trim();

if (no.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Kitap numarasını girin!");
    return;
}

boolean bulundu = false;

for (int i = 0; i < AnaEkran.kitaplar.size(); i++) {

    if (AnaEkran.kitaplar.get(i).getKitapNo().equals(no)) {

        if (AnaEkran.kitaplar.get(i).getDurum().equals("Ödünçte")) {
            JOptionPane.showMessageDialog(this, "Ödünçteki kitap silinemez!");
            return;
        }

        AnaEkran.kitaplar.remove(i);
        bulundu = true;
        break;
    }
}

if (bulundu) {
    tabloyuGuncelle();
    JOptionPane.showMessageDialog(this, "Kitap silindi!");
} else {
    JOptionPane.showMessageDialog(this, "Kitap bulunamadı!");
}        // TODO add your handling code here:
    }//GEN-LAST:event_btnKitapSilActionPerformed

    private void btnKitapEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKitapEkleActionPerformed
String no = txtKitapNo.getText().trim();
String ad = txtKitapAdi.getText().trim();
String yazar = txtYazar.getText().trim();
String yayinevi = txtYayinevi.getText().trim();

if (no.isEmpty() || ad.isEmpty() || yazar.isEmpty() || yayinevi.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Tüm alanları doldurun!");
    return;
}

for (Kitap kitap : AnaEkran.kitaplar) {
    if (kitap.getKitapNo().equals(no)) {
        JOptionPane.showMessageDialog(this, "Bu kitap zaten kayıtlı!");
        return;
    }
}

Kitap yeniKitap = new Kitap(no, ad, yazar, yayinevi);
AnaEkran.kitaplar.add(yeniKitap);

tabloyuGuncelle();

txtKitapNo.setText("");
txtKitapAdi.setText("");
txtYazar.setText("");
txtYayinevi.setText("");

JOptionPane.showMessageDialog(this, "Kitap başarıyla eklendi!");        // TODO add your handling code here:
    }//GEN-LAST:event_btnKitapEkleActionPerformed

     
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new KitapEkrani().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKitapEkle;
    private javax.swing.JButton btnKitapSil;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblKitaplar;
    private javax.swing.JTextField txtKitapAdi;
    private javax.swing.JTextField txtKitapNo;
    private javax.swing.JTextField txtYayinevi;
    private javax.swing.JTextField txtYazar;
    // End of variables declaration//GEN-END:variables
}
