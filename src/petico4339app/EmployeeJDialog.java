package petico4339app;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.table.DefaultTableModel;

/**
 * @author George Malamidis
 */
public class EmployeeJDialog extends javax.swing.JDialog {

    /**
     * Creates new form EmployeeJDialog
     */
    public EmployeeJDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    public void insertEmployeeAction() {
        String query = "INSERT INTO EMPLOYEE VALUES (?,?,?,?)";
        PreparedStatement insertStatement;
        
        String afm = jAFMTextField.getText();
        String fullname = jFullNameTextField.getText();
        String title = jTitleTextField.getText();
        String recdate = jRecDateTextField.getText();
        
        try {
            insertStatement = PeticoJFrame.getCon().prepareStatement(query);
            insertStatement.setString(1, afm);
            insertStatement.setString(2, fullname);
            insertStatement.setString(3, title);
            insertStatement.setString(4, recdate);
            insertStatement.executeUpdate();
            insertStatement.close();
            showMessageDialog(this, "Επιτυχής εισαγωγή");
            
        } catch(SQLException ex) {
            showMessageDialog(this, ex.getMessage());
        }
    }
    
    public void updateEmployeeAction() {
        String query = "UPDATE EMPLOYEE "
                +"SET FULLNAME='" +jFullNameTextField.getText()+ "', "
                +"TITLE='"+jTitleTextField.getText()+"', "
                +"RECRUITMENTDATE=" + "TO_DATE('"+jRecDateTextField.getText()+"','YYYY/MM/DD')" + " " +
                "WHERE AFM="+jAFMTextField.getText()+"";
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
    
    public void deleteEmployeeAction() {
        String query = "DELETE FROM EMPLOYEE " + "WHERE AFM='"+jAFMTextField.getText()+"'";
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
    
    public void resetEmployeeAction() {
        jAFMTextField.setText("");
        jFullNameTextField.setText("");
        jTitleTextField.setText("");
        jRecDateTextField.setText("");
    }
    
    public void loadEmployee() {
        clearTable((DefaultTableModel) jTable.getModel());
        String query = "SELECT * FROM EMPLOYEE";
        System.out.println(query);
        Statement searchStatement;
        ResultSet searchRS;
        
        try {
            searchStatement = PeticoJFrame.getCon().createStatement(java.sql.ResultSet.TYPE_SCROLL_INSENSITIVE, java.sql.ResultSet.CONCUR_READ_ONLY);
            searchRS = searchStatement.executeQuery(query);
            while (searchRS.next()) {
                String afm = searchRS.getString("AFM");
                String fname = searchRS.getString("FullName");
                String title = searchRS.getString("Title");
                String recdate = searchRS.getString("RecruitmentDate");
                
                DefaultTableModel model = (DefaultTableModel) jTable.getModel();
                model.addRow(new Object[] {afm,fname,title,recdate});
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
        jAFMTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 0));
        jFullNameTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 1));
        jTitleTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 2));
        jRecDateTextField.setText(""+jTable.getModel().getValueAt(jTable.getSelectedRow(), 3));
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
        jAFMTextField = new javax.swing.JTextField();
        jFullNameTextField = new javax.swing.JTextField();
        jTitleTextField = new javax.swing.JTextField();
        jRecDateTextField = new javax.swing.JTextField();
        jInsertButton = new javax.swing.JButton();
        jUpdateButton = new javax.swing.JButton();
        jDeleteButton = new javax.swing.JButton();
        jResetButton = new javax.swing.JButton();
        jLoadButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Employee Table");

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel1.setText("ΑΦΜ");

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel2.setText("Full Name");

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel3.setText("Title");

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel4.setText("Recruitment Date");

        jAFMTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jFullNameTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jTitleTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jRecDateTextField.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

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

        jLoadButton.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLoadButton.setText("Load Employees");
        jLoadButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jLoadButtonActionPerformed(evt);
            }
        });

        jTable.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "AFM", "FullName", "Title", "RecruitmentDate"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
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
                        .addComponent(jInsertButton)
                        .addGap(18, 18, 18)
                        .addComponent(jUpdateButton)
                        .addGap(18, 18, 18)
                        .addComponent(jDeleteButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLoadButton)
                        .addGap(18, 18, 18)
                        .addComponent(jResetButton))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jTitleTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 115, Short.MAX_VALUE)
                                .addComponent(jFullNameTextField)
                                .addComponent(jAFMTextField))
                            .addComponent(jRecDateTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jAFMTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jFullNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTitleTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jRecDateTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(51, 51, 51)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jInsertButton)
                    .addComponent(jUpdateButton)
                    .addComponent(jDeleteButton)
                    .addComponent(jResetButton)
                    .addComponent(jLoadButton))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jInsertButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jInsertButtonActionPerformed
        insertEmployeeAction();
    }//GEN-LAST:event_jInsertButtonActionPerformed

    private void jUpdateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jUpdateButtonActionPerformed
        updateEmployeeAction();
    }//GEN-LAST:event_jUpdateButtonActionPerformed

    private void jDeleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jDeleteButtonActionPerformed
        deleteEmployeeAction();
    }//GEN-LAST:event_jDeleteButtonActionPerformed

    private void jLoadButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jLoadButtonActionPerformed
        loadEmployee();
    }//GEN-LAST:event_jLoadButtonActionPerformed

    private void jResetButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jResetButtonActionPerformed
        resetEmployeeAction();
    }//GEN-LAST:event_jResetButtonActionPerformed

    private void jTableComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jTableComponentShown
        loadEmployee();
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
            java.util.logging.Logger.getLogger(EmployeeJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EmployeeJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EmployeeJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EmployeeJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                EmployeeJDialog dialog = new EmployeeJDialog(new javax.swing.JFrame(), true);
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
    private javax.swing.JTextField jAFMTextField;
    private javax.swing.JButton jDeleteButton;
    private javax.swing.JTextField jFullNameTextField;
    private javax.swing.JButton jInsertButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JButton jLoadButton;
    private javax.swing.JTextField jRecDateTextField;
    private javax.swing.JButton jResetButton;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable;
    private javax.swing.JTextField jTitleTextField;
    private javax.swing.JButton jUpdateButton;
    // End of variables declaration//GEN-END:variables
}
