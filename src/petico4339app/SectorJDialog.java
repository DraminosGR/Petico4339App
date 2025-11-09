package petico4339app;

import java.sql.*;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author George Malamidis
 */
public class SectorJDialog extends javax.swing.JDialog {

    /**
     * Creates new form SectorJDialog
     */
    public SectorJDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    public void insertSectorAction() {
        String query = "INSERT INTO SECTOR VALUES (?,?,?,?,?)";
        PreparedStatement insertStatement;
        
        String SID = jSectorIDTextField.getText();
        String Bname = jBNameTextField.getText();
        String SName = jSectorNameTextField.getText();
        String AvSpace = jAvailableSpaceTextField.getText();
        String OcSpace = jOccupiedSpaceTextField.getText();
        
        try {
            insertStatement = PeticoJFrame.getCon().prepareStatement(query);
            insertStatement.setString(1, SID);
            insertStatement.setString(2, Bname);
            insertStatement.setString(3, SName);
            insertStatement.setString(4, AvSpace);
            insertStatement.setString(5, OcSpace);
            insertStatement.executeUpdate();
            insertStatement.close();
            showMessageDialog(this, "Επιτυχής εισαγωγή");
            
        } catch(SQLException ex) {
            showMessageDialog(this, ex.getMessage());
        }
    }
    
    public void updateSectorAction() {
        String query = "UPDATE SECTOR "
                +"SET BNAME='" +jBNameTextField.getText()+ "', "
                +"SECTORNAME='"+jSectorNameTextField.getText()+"', "
                +"AVAILABLESPACE="+jAvailableSpaceTextField.getText()+", "
                +"OCCUPIEDSPACE="+jOccupiedSpaceTextField.getText()+"" + " " +
                "WHERE SECTORID="+jSectorIDTextField.getText()+"";
        System.out.println(query);
        Statement updateStatement;
        
        try {
            updateStatement = PeticoJFrame.getCon().createStatement();
            updateStatement.executeUpdate(query);
            updateStatement.close();
            showMessageDialog(this, "Επιτυχής ενημέρωση");
        } catch (SQLException ex) {
            showMessageDialog(this, ex);
        }
                
    }
    
    public void deleteSectorAction() {
        String query = "DELETE FROM SECTOR " + "WHERE SECTORID='"+jSectorIDTextField.getText()+"' AND BNAME='"+jBNameTextField.getText()+"'";
        System.out.println(query);
        Statement deleteStatement;
        
        try {
            deleteStatement = PeticoJFrame.getCon().createStatement();
            deleteStatement.executeUpdate(query);
            deleteStatement.close();
            showMessageDialog(this, "Επιτυχής διαγραφή");
        } catch (SQLException ex) {
            showMessageDialog(this, ex);
        }
    }
    
    public void resetSectorAction() {
        jSectorIDTextField.setText("");
        jBNameTextField.setText("");
        jSectorNameTextField.setText("");
        jAvailableSpaceTextField.setText("");
        jOccupiedSpaceTextField.setText("");
    }
    
    public void loadSector() {
        clearTable((DefaultTableModel) jTable.getModel());
        String query = "SELECT * FROM SECTOR";
        System.out.println(query);
        Statement searchStatement;
        ResultSet searchRS;
        
        try {
            searchStatement = PeticoJFrame.getCon().createStatement(java.sql.ResultSet.TYPE_SCROLL_INSENSITIVE, java.sql.ResultSet.CONCUR_READ_ONLY);
            searchRS = searchStatement.executeQuery(query);
            while (searchRS.next()) {
                String SID = searchRS.getString("SectorID");
                String Bname = searchRS.getString("BName");
                String SectorName = searchRS.getString("SectorName");
                String AvSpace = searchRS.getString("AvailableSpace");
                String OcSpace = searchRS.getString("OccupiedSpace");
                
                DefaultTableModel model = (DefaultTableModel) jTable.getModel();
                model.addRow(new Object[] {SID,Bname,SectorName,AvSpace,OcSpace});
            }
            
            if (searchRS.first())
                jTable.changeSelection(0, 0, false, false);
            
            searchRS.close();
            searchStatement.close();
        } catch (SQLException ex) {
            showMessageDialog(this, ex);
        }
    }
    
    public void clearTable(DefaultTableModel model) {
        int numrows = model.getRowCount();
        for(int i=numrows -1; i>=0; i--)
            model.removeRow(i);
    }
    
    public void tableClickAction() {
        jSectorIDTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 0));
        jBNameTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 1));
        jSectorNameTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 2));
        jAvailableSpaceTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 3));
        jOccupiedSpaceTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 4));
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jSectorIDTextField = new javax.swing.JTextField();
        jBNameTextField = new javax.swing.JTextField();
        jSectorNameTextField = new javax.swing.JTextField();
        jAvailableSpaceTextField = new javax.swing.JTextField();
        jOccupiedSpaceTextField = new javax.swing.JTextField();
        jInsertButton = new javax.swing.JButton();
        jUpdateButton = new javax.swing.JButton();
        jDeleteButton = new javax.swing.JButton();
        jLoadButton = new javax.swing.JButton();
        jResetButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Sector Table");

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel1.setText("Sector ID");

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel2.setText("Building Name");

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel3.setText("Sector Name");

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel4.setText("Available Space");

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel5.setText("Occupied Space");

        jSectorIDTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jBNameTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jSectorNameTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jSectorNameTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jSectorNameTextFieldActionPerformed(evt);
            }
        });

        jAvailableSpaceTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jOccupiedSpaceTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jOccupiedSpaceTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jOccupiedSpaceTextFieldActionPerformed(evt);
            }
        });

        jInsertButton.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jInsertButton.setText("Insert");
        jInsertButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jInsertButtonActionPerformed(evt);
            }
        });

        jUpdateButton.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jUpdateButton.setText("Update");
        jUpdateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jUpdateButtonActionPerformed(evt);
            }
        });

        jDeleteButton.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jDeleteButton.setText("Delete");
        jDeleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jDeleteButtonActionPerformed(evt);
            }
        });

        jLoadButton.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLoadButton.setText("Load Sectors");
        jLoadButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jLoadButtonActionPerformed(evt);
            }
        });

        jResetButton.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jResetButton.setText("Reset");
        jResetButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jResetButtonActionPerformed(evt);
            }
        });

        jTable.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "SectorID", "BName", "SectorName", "AvailableSpace", "OccupiedSpace"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableMouseClicked(evt);
            }
        });
        jTable.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                jTableComponentShown(evt);
            }
        });
        jScrollPane1.setViewportView(jTable);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 680, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jSectorIDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jBNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jSectorNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jAvailableSpaceTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jOccupiedSpaceTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 437, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jInsertButton)
                        .addGap(18, 18, 18)
                        .addComponent(jUpdateButton)
                        .addGap(18, 18, 18)
                        .addComponent(jDeleteButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLoadButton)
                        .addGap(18, 18, 18)
                        .addComponent(jResetButton)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jSectorIDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jSectorNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jAvailableSpaceTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jOccupiedSpaceTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jInsertButton)
                    .addComponent(jUpdateButton)
                    .addComponent(jDeleteButton)
                    .addComponent(jLoadButton)
                    .addComponent(jResetButton))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jOccupiedSpaceTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jOccupiedSpaceTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jOccupiedSpaceTextFieldActionPerformed

    private void jInsertButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jInsertButtonActionPerformed
        insertSectorAction();
    }//GEN-LAST:event_jInsertButtonActionPerformed

    private void jSectorNameTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jSectorNameTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jSectorNameTextFieldActionPerformed

    private void jUpdateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jUpdateButtonActionPerformed
        updateSectorAction();
    }//GEN-LAST:event_jUpdateButtonActionPerformed

    private void jDeleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jDeleteButtonActionPerformed
        deleteSectorAction();
    }//GEN-LAST:event_jDeleteButtonActionPerformed

    private void jLoadButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jLoadButtonActionPerformed
        loadSector();
    }//GEN-LAST:event_jLoadButtonActionPerformed

    private void jResetButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jResetButtonActionPerformed
        resetSectorAction();
    }//GEN-LAST:event_jResetButtonActionPerformed

    private void jTableComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jTableComponentShown
        loadSector();
    }//GEN-LAST:event_jTableComponentShown

    private void jTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableMouseClicked
        tableClickAction();
    }//GEN-LAST:event_jTableMouseClicked

    /**
     * @param args the command line arguments
     */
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(SectorJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SectorJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SectorJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SectorJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                SectorJDialog dialog = new SectorJDialog(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField jAvailableSpaceTextField;
    private javax.swing.JTextField jBNameTextField;
    private javax.swing.JButton jDeleteButton;
    private javax.swing.JButton jInsertButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JButton jLoadButton;
    private javax.swing.JTextField jOccupiedSpaceTextField;
    private javax.swing.JButton jResetButton;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jSectorIDTextField;
    private javax.swing.JTextField jSectorNameTextField;
    private javax.swing.JTable jTable;
    private javax.swing.JButton jUpdateButton;
    // End of variables declaration//GEN-END:variables
}