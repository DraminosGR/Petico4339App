package petico4339app;

import java.sql.*;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.table.DefaultTableModel;

/**
 * @author George Malamidis
 */
public class SpacesJDialog extends javax.swing.JDialog {

    /**
     * Creates new form SpacesJDialog
     */
    public SpacesJDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    public void insertSpaceAction() {
        String query = "INSERT INTO SPACES VALUES (?,?,?,?,?)";
        PreparedStatement insertStatement;
        
        String SID = jSectorIDTextField.getText();
        String spaceid = jSpaceIDTextField.getText();
        String Type = jTypeTextField.getText();
        String sqMtr = jSquareMetersTextField.getText();
        String maxCap = jMaxCapTextField.getText();
        
        try {
            insertStatement = PeticoJFrame.getCon().prepareStatement(query);
            insertStatement.setString(1, SID);
            insertStatement.setString(2, spaceid);
            insertStatement.setString(3, Type);
            insertStatement.setString(4, sqMtr);
            insertStatement.setString(5, maxCap);
            insertStatement.executeUpdate();
            insertStatement.close();
            showMessageDialog(this, "Επιτυχής εισαγωγή");
            
        } catch(SQLException ex) {
            showMessageDialog(this, ex.getMessage());
        }
    }
    
    public void updateSpaceAction() {
        String query = "UPDATE SPACES "
                +"SET SECTORID=" +jSectorIDTextField.getText()+ ", "
                +"TYPE='"+jTypeTextField.getText()+"', "
                +"SQUAREMETERS="+jSquareMetersTextField.getText()+", "
                +"MAXCAP="+jMaxCapTextField.getText()+"" + " " +
                "WHERE SPACEID="+jSectorIDTextField.getText()+"";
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
    
    public void deleteSpaceAction() {
        String query = "DELETE FROM SPACES " + "WHERE SPACEID='"+jSpaceIDTextField.getText()+"' AND SECTORID='"+jSectorIDTextField.getText()+"'";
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
    
    public void resetSpaceAction() {
        jSectorIDTextField.setText("");
        jSpaceIDTextField.setText("");
        jTypeTextField.setText("");
        jSquareMetersTextField.setText("");
        jMaxCapTextField.setText("");
    }
    
    public void loadSpace() {
        clearTable((DefaultTableModel) jTable.getModel());
        String query = "SELECT * FROM SPACES";
        System.out.println(query);
        Statement searchStatement;
        ResultSet searchRS;
        
        try {
            searchStatement = PeticoJFrame.getCon().createStatement(java.sql.ResultSet.TYPE_SCROLL_INSENSITIVE, java.sql.ResultSet.CONCUR_READ_ONLY);
            searchRS = searchStatement.executeQuery(query);
            while (searchRS.next()) {
                String SID = searchRS.getString("SectorID");
                String Spaceid = searchRS.getString("SpaceID");
                String Type = searchRS.getString("Type");
                String sqrMtr = searchRS.getString("SquareMeters");
                String MaxCap = searchRS.getString("MaxCap");
                
                DefaultTableModel model = (DefaultTableModel) jTable.getModel();
                model.addRow(new Object[] {SID,Spaceid,Type,sqrMtr,MaxCap});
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
        jSpaceIDTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 1));
        jTypeTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 2));
        jSquareMetersTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 3));
        jMaxCapTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 4));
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
        jSpaceIDTextField = new javax.swing.JTextField();
        jTypeTextField = new javax.swing.JTextField();
        jSquareMetersTextField = new javax.swing.JTextField();
        jMaxCapTextField = new javax.swing.JTextField();
        jInsertButton = new javax.swing.JButton();
        jUpdateButton = new javax.swing.JButton();
        jDeleteButton = new javax.swing.JButton();
        jLoadButton = new javax.swing.JButton();
        jResetButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Spaces Table");

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel1.setText("Sector ID");

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel2.setText("Space ID");

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel3.setText("Type");

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel4.setText("Square Meters");

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel5.setText("Max Capacity");

        jSectorIDTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jSpaceIDTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jTypeTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jSquareMetersTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jMaxCapTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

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
        jLoadButton.setText("Load Spaces");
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
                "SectorID", "SpaceID", "Type", "SquareMeters", "MaxCap"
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
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 694, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 105, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jSectorIDTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                            .addComponent(jSpaceIDTextField)
                            .addComponent(jTypeTextField)
                            .addComponent(jSquareMetersTextField)
                            .addComponent(jMaxCapTextField))
                        .addGap(0, 0, Short.MAX_VALUE))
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
                    .addComponent(jLabel2)
                    .addComponent(jSpaceIDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTypeTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jSquareMetersTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jMaxCapTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jInsertButton)
                    .addComponent(jUpdateButton)
                    .addComponent(jDeleteButton)
                    .addComponent(jLoadButton)
                    .addComponent(jResetButton))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLoadButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jLoadButtonActionPerformed
        loadSpace();
    }//GEN-LAST:event_jLoadButtonActionPerformed

    private void jInsertButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jInsertButtonActionPerformed
        insertSpaceAction();
    }//GEN-LAST:event_jInsertButtonActionPerformed

    private void jUpdateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jUpdateButtonActionPerformed
        updateSpaceAction();
    }//GEN-LAST:event_jUpdateButtonActionPerformed

    private void jDeleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jDeleteButtonActionPerformed
        deleteSpaceAction();
    }//GEN-LAST:event_jDeleteButtonActionPerformed

    private void jResetButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jResetButtonActionPerformed
        resetSpaceAction();
    }//GEN-LAST:event_jResetButtonActionPerformed

    private void jTableComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jTableComponentShown
        loadSpace();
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
            java.util.logging.Logger.getLogger(SpacesJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SpacesJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SpacesJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SpacesJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                SpacesJDialog dialog = new SpacesJDialog(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton jDeleteButton;
    private javax.swing.JButton jInsertButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JButton jLoadButton;
    private javax.swing.JTextField jMaxCapTextField;
    private javax.swing.JButton jResetButton;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jSectorIDTextField;
    private javax.swing.JTextField jSpaceIDTextField;
    private javax.swing.JTextField jSquareMetersTextField;
    private javax.swing.JTable jTable;
    private javax.swing.JTextField jTypeTextField;
    private javax.swing.JButton jUpdateButton;
    // End of variables declaration//GEN-END:variables
}
