package petico4339app;

import java.sql.*;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author George Malamidis
 */
public class BuildingJDialog extends javax.swing.JDialog {

    /**
     * Creates new form BuildingJDialog
     */
    public BuildingJDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    //Insert into Building
    public void insertBuildingAction() {
        //String query = "INSERT INTO BUILDING VALUES ('"+jBnameTextField.getText()+"', TO_DATE('"+jConstYearTextField.getText()+"','DD/MM/YYYY'), '"+jStreetTextField.getText()+"', "+jSNumTextField.getText()+", '"+jTownTextField.getText()+"', "+jZIPTextField.getText()+");"; AAAAAAAAAAAAA DEN DOULEUI EDO ALLA DOULEUI STIN SQL?????
        String query = "INSERT INTO BUILDING VALUES (?,?,?,?,?,?)";
        PreparedStatement insertStatement;
        
        String Bname = jBnameTextField.getText();
        String ConstYear = jConstYearTextField.getText();
        String Street = jStreetTextField.getText();
        String SNum = jSNumTextField.getText();
        String Town = jTownTextField.getText();
        String ZIP = jZIPTextField.getText();
        
        try {
            insertStatement = PeticoJFrame.getCon().prepareStatement(query);
            insertStatement.setString(1, Bname);
            insertStatement.setString(2, ConstYear);
            insertStatement.setString(3, Street);
            insertStatement.setString(4, SNum);
            insertStatement.setString(5, Town);
            insertStatement.setString(6, ZIP);
            insertStatement.executeUpdate();
            insertStatement.close();
            showMessageDialog(this, "Επιτυχής εισαγωγή");
            
        } catch(SQLException ex) {
            showMessageDialog(this, ex.getMessage());
        }
    }
    
    //Update Building
    public void updateBuildingAction() {
        String query = "UPDATE BUILDING "
                +"SET CONSTYEAR=" + "TO_DATE('"+jConstYearTextField.getText()+"','YYYY/MM/DD'), "
                +"STREET='"+jStreetTextField.getText()+"', "
                +"SNUM='"+jSNumTextField.getText()+"', "
                +"TOWN='"+jTownTextField.getText()+"', "
                +"ZIP='"+jZIPTextField.getText()+"'" + " " +
                "WHERE BNAME='"+jBnameTextField.getText()+"'";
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
    
    //Delete Building
    public void deleteBuildingAction() {
        String query = "DELETE FROM BUILDING " + "WHERE BNAME='"+jBnameTextField.getText()+"'";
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
    
    public void resetBuildingAction() {
        jBnameTextField.setText("");
        jConstYearTextField.setText("");
        jStreetTextField.setText("");
        jSNumTextField.setText("");
        jTownTextField.setText("");
        jZIPTextField.setText("");
    }
    
    public void loadBuilding() {
        clearTable((DefaultTableModel) jTable.getModel());
        String query = "SELECT * FROM BUILDING";
        System.out.println(query);
        Statement searchStatement;
        ResultSet searchRS;
        
        try {
            searchStatement = PeticoJFrame.getCon().createStatement(java.sql.ResultSet.TYPE_SCROLL_INSENSITIVE, java.sql.ResultSet.CONCUR_READ_ONLY);
            searchRS = searchStatement.executeQuery(query);
            while (searchRS.next()) {
                String Bname = searchRS.getString("BName");
                String ConstYear = searchRS.getString("ConstYear");
                String Street = searchRS.getString("Street");
                String Snum = searchRS.getString("SNum");
                String Town = searchRS.getString("Town");
                String ZIP = searchRS.getString("ZIP");
                
                DefaultTableModel model = (DefaultTableModel) jTable.getModel();
                model.addRow(new Object[] {Bname,ConstYear,Street,Snum,Town,ZIP});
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
        jBnameTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 0));
        jConstYearTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 1));
        jStreetTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 2));
        jSNumTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 3));
        jTownTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 4));
        jZIPTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 5));
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jBNameLabel = new javax.swing.JLabel();
        jConstYearLabel = new javax.swing.JLabel();
        jStreetLabel = new javax.swing.JLabel();
        jSNumLabel = new javax.swing.JLabel();
        jTownLabel = new javax.swing.JLabel();
        jZIPLabel = new javax.swing.JLabel();
        jBnameTextField = new javax.swing.JTextField();
        jConstYearTextField = new javax.swing.JTextField();
        jStreetTextField = new javax.swing.JTextField();
        jSNumTextField = new javax.swing.JTextField();
        jTownTextField = new javax.swing.JTextField();
        jZIPTextField = new javax.swing.JTextField();
        jInsertButton = new javax.swing.JButton();
        jUpdateButton = new javax.swing.JButton();
        jDeleteButton = new javax.swing.JButton();
        jResetButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();
        jLoadButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Building Table");

        jBNameLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jBNameLabel.setText("Building Name");

        jConstYearLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jConstYearLabel.setText("Construction Year");

        jStreetLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jStreetLabel.setText("Street");

        jSNumLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jSNumLabel.setText("Street Number");

        jTownLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jTownLabel.setText("Town");

        jZIPLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jZIPLabel.setText("ZIP");

        jBnameTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jConstYearTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jStreetTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jSNumTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jTownTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jZIPTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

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
                "BName", "ConstYear", "Street", "SNum", "Town", "ZIP"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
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

        jLoadButton.setText("Load Buildings");
        jLoadButton.setActionCommand("Load Building");
        jLoadButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jLoadButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jInsertButton)
                        .addGap(18, 18, 18)
                        .addComponent(jUpdateButton)
                        .addGap(18, 18, 18)
                        .addComponent(jDeleteButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLoadButton)
                        .addGap(18, 18, 18)
                        .addComponent(jResetButton)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jBNameLabel)
                            .addComponent(jStreetLabel)
                            .addComponent(jSNumLabel)
                            .addComponent(jTownLabel)
                            .addComponent(jZIPLabel)
                            .addComponent(jConstYearLabel))
                        .addGap(68, 68, 68)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jConstYearTextField)
                            .addComponent(jStreetTextField)
                            .addComponent(jZIPTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
                            .addComponent(jTownTextField)
                            .addComponent(jSNumTextField)
                            .addComponent(jBnameTextField))
                        .addGap(386, 386, 386))))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBnameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jConstYearLabel)
                    .addComponent(jConstYearTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jStreetLabel)
                    .addComponent(jStreetTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSNumLabel)
                    .addComponent(jSNumTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTownLabel)
                    .addComponent(jTownTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jZIPLabel)
                    .addComponent(jZIPTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jInsertButton)
                    .addComponent(jUpdateButton)
                    .addComponent(jDeleteButton)
                    .addComponent(jResetButton)
                    .addComponent(jLoadButton))
                .addGap(48, 48, 48)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jInsertButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jInsertButtonActionPerformed
        insertBuildingAction();
    }//GEN-LAST:event_jInsertButtonActionPerformed

    private void jUpdateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jUpdateButtonActionPerformed
        updateBuildingAction();
    }//GEN-LAST:event_jUpdateButtonActionPerformed

    private void jDeleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jDeleteButtonActionPerformed
        deleteBuildingAction();
    }//GEN-LAST:event_jDeleteButtonActionPerformed

    private void jResetButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jResetButtonActionPerformed
        resetBuildingAction();
    }//GEN-LAST:event_jResetButtonActionPerformed

    private void jLoadButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jLoadButtonActionPerformed
        loadBuilding();
    }//GEN-LAST:event_jLoadButtonActionPerformed

    private void jTableComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jTableComponentShown
        loadBuilding();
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
            java.util.logging.Logger.getLogger(BuildingJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BuildingJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BuildingJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BuildingJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                BuildingJDialog dialog = new BuildingJDialog(new javax.swing.JFrame(), true);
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
    private javax.swing.JLabel jBNameLabel;
    private javax.swing.JTextField jBnameTextField;
    private javax.swing.JLabel jConstYearLabel;
    private javax.swing.JTextField jConstYearTextField;
    private javax.swing.JButton jDeleteButton;
    private javax.swing.JButton jInsertButton;
    private javax.swing.JButton jLoadButton;
    private javax.swing.JButton jResetButton;
    private javax.swing.JLabel jSNumLabel;
    private javax.swing.JTextField jSNumTextField;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel jStreetLabel;
    private javax.swing.JTextField jStreetTextField;
    private javax.swing.JTable jTable;
    private javax.swing.JLabel jTownLabel;
    private javax.swing.JTextField jTownTextField;
    private javax.swing.JButton jUpdateButton;
    private javax.swing.JLabel jZIPLabel;
    private javax.swing.JTextField jZIPTextField;
    // End of variables declaration//GEN-END:variables
}