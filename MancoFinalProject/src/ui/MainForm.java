package ui;

import controller.CostumerController;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.UIManager;
import model.Costumer;

/**
 *
 * @author jheso
 */
public class MainForm extends javax.swing.JFrame {

    /**
     * Creates new form MainForm
     */
    public MainForm(CostumerController controller) {
        this.controller = controller;
        this.tableModel = new CostumerTableModel();

        initComponents();
        setUpDefaultDisplay();

        setupListTable();
        setUpRowSelectionListener();

        refreshCostumerList();

    }

    private void setUpDefaultDisplay(){
        this.jLabelstatus.setVisible(false);
        this.jLabelreserved.setVisible(false);
        this.jTextAreastatus.setVisible(false);
        this.jTextAreareserved.setVisible(false);
        
        this.jTextAreareserved.setEditable(false);

        this.jTextAreastatus.setText("");
        this.jTextAreareserved.setText("");
        this.jTextAreaname.setText("");
        this.jTextAreapickup.setText(""); 
        this.buttondelete.setEnabled(false);
        this.saveMode = "ADD";
    }

    private void setupListTable() {
        jTable1.setModel(tableModel);
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.setAutoCreateColumnsFromModel(true);
        jTable1.createDefaultColumnsFromModel();
        setupTableColumnWidths();
    }

    public void refreshCostumerList(){
        String savedSelectedId = this.selectedTaskId; 
        System.out.println("Selected costumer id:" + savedSelectedId);

        List<Costumer> costumers = controller.getAllCostumer();
        for (Costumer costumer : costumers) {
            System.out.println(costumer);
        }
        this.tableModel.setCostumer(costumers);

        if (savedSelectedId != null) {
            int newModelRow = -1;
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (savedSelectedId.equals(tableModel.getCostumerId(i))) {
                    newModelRow = i;
                    break;
                }
            }
            if (newModelRow != -1) {
                int newTableRow = jTable1.convertRowIndexToView(newModelRow);
                jTable1.setRowSelectionInterval(newTableRow, newTableRow);
            } else {
                this.selectedTaskId = null;
                setUpDefaultDisplay();
            }
        }
    }

    private void setupTableColumnWidths(){
        javax.swing.table.TableColumnModel columnModel = jTable1.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(70);
        columnModel.getColumn(0).setMaxWidth(70);
        columnModel.getColumn(0).setMinWidth(70);
        columnModel.getColumn(1).setPreferredWidth(200);

        columnModel.getColumn(2).setPreferredWidth(70);
        columnModel.getColumn(2).setMaxWidth(70);
        columnModel.getColumn(2).setMinWidth(70);

        columnModel.getColumn(3).setPreferredWidth(70);
        columnModel.getColumn(3).setMaxWidth(70);
        columnModel.getColumn(3).setMinWidth(70);

        columnModel.getColumn(4).setPreferredWidth(50);
        columnModel.getColumn(4).setMaxWidth(70);
        columnModel.getColumn(4).setMinWidth(50);

        jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_LAST_COLUMN);
    }

    private void setUpRowSelectionListener(){
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = jTable1.getSelectedRow();
                if (selectedRow != -1) {
                    int modelRow = jTable1.convertRowIndexToModel(selectedRow);
                    String costumerId = this.tableModel.getCostumerId(modelRow);
                    Costumer selectedTask = controller.getCostumerDetails(costumerId);
                    displaySelectedTask(selectedTask);
                } else {
                    setUpDefaultDisplay();
                }
            }
        });
    }

    private void displaySelectedTask(Costumer costumer){
        this.jTextAreaname.setText(costumer.getName());
        this.jTextAreapickup.setText(costumer.getPickupdate());
        this.selectedTaskId = costumer.getCostumerId();
        this.jTextAreastatus.setText(costumer.getStatus());
        this.jTextAreareserved.setText(costumer.getReservedate());

        this.jLabelstatus.setVisible(true);
        this.jLabelreserved.setVisible(true);
        this.jTextAreareserved.setVisible(true);
        this.jTextAreastatus.setVisible(true);

        this.buttondelete.setEnabled(true);
        this.saveMode = "UPDATE";
        System.out.println("SaveMode:" + saveMode);
    }

    private void addCostumer(){
        String desc = this.jTextAreaname.getText();
        String deadline = this.jTextAreapickup.getText();
        String status = this.jTextAreastatus.getText();
        boolean success = false;
        
        if (this.saveMode.equalsIgnoreCase("ADD")) {
            if (desc.trim().isEmpty() || deadline.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All Fields are required", "Add Costumer", JOptionPane.WARNING_MESSAGE);
                return;
            }
            controller.handleAddCostumer(desc, deadline);
            success = true;
            JOptionPane.showMessageDialog(this, "Costumer Successfully added", "Add Costumer", JOptionPane.INFORMATION_MESSAGE);
        } else if(this.saveMode.equalsIgnoreCase("UPDATE")){
            if (desc.trim().isEmpty() || deadline.trim().isEmpty() || status.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All Fields are required for update", "Update Costumer", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            boolean res = controller.handleUpdateCostumer(this.selectedTaskId, desc, deadline, status);
            if (res) {
                JOptionPane.showMessageDialog(this, "Costumer Successfully Updated", "Update Costumer", JOptionPane.INFORMATION_MESSAGE);
                success = true;
            } else {
                JOptionPane.showMessageDialog(this, "An error occured while updating costumer", "Update Costumer", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (success) {
            this.jTable1.clearSelection();
            setUpDefaultDisplay();
            this.selectedTaskId = null;
            refreshCostumerList(); 
        }
    }

    private void deleteCostumer(){
        if (this.selectedTaskId != null) {
            int confirmDeletion = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this Costumer? This cannot be undone.",
                    "Confirm Costumer Deletion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (confirmDeletion == JOptionPane.YES_OPTION) {
                boolean success = controller.handleDeleteCostumer(this.selectedTaskId);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Costumer Successfully Deleted", "Costumer Deletion", JOptionPane.INFORMATION_MESSAGE);
                    this.jTable1.clearSelection();
                    setUpDefaultDisplay(); 
                    refreshCostumerList(); 
                } else { 
                    JOptionPane.showMessageDialog(this, "An error occured while deleting the costumer", "Costumer Deletion", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabelname = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextAreaname = new javax.swing.JTextArea();
        jLabelreserved = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextAreareserved = new javax.swing.JTextArea();
        jLabelpickup = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTextAreapickup = new javax.swing.JTextArea();
        jLabelstatus = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTextAreastatus = new javax.swing.JTextArea();
        buttonsave = new java.awt.Button();
        buttondelete = new java.awt.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(800, 500));

        jPanel1.setBackground(new java.awt.Color(102, 102, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(800, 500));

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Customer Reservation System");

        jPanel2.setBackground(new java.awt.Color(102, 102, 102));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Reservation List", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Costumer ID", "Name", "Date Reserved", "Pick up Date", "Status"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(51, 51, 51));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Costumer Info", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        jPanel3.setForeground(new java.awt.Color(255, 255, 255));

        jLabelname.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelname.setForeground(new java.awt.Color(255, 255, 255));
        jLabelname.setText("Name");

        jTextAreaname.setColumns(20);
        jTextAreaname.setRows(5);
        jScrollPane2.setViewportView(jTextAreaname);

        jLabelreserved.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelreserved.setForeground(new java.awt.Color(255, 255, 255));
        jLabelreserved.setText("Date Reserved");

        jTextAreareserved.setColumns(20);
        jTextAreareserved.setRows(5);
        jScrollPane3.setViewportView(jTextAreareserved);

        jLabelpickup.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelpickup.setForeground(new java.awt.Color(255, 255, 255));
        jLabelpickup.setText("Pick up Date");

        jTextAreapickup.setColumns(20);
        jTextAreapickup.setRows(5);
        jScrollPane4.setViewportView(jTextAreapickup);

        jLabelstatus.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelstatus.setForeground(new java.awt.Color(255, 255, 255));
        jLabelstatus.setText("Status");

        jTextAreastatus.setColumns(20);
        jTextAreastatus.setRows(5);
        jScrollPane5.setViewportView(jTextAreastatus);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 423, Short.MAX_VALUE)
                    .addComponent(jScrollPane3)
                    .addComponent(jScrollPane4)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelname)
                            .addComponent(jLabelreserved)
                            .addComponent(jLabelpickup)
                            .addComponent(jLabelstatus))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane5))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jLabelname)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabelreserved)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabelpickup)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabelstatus)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(56, 56, 56))
        );

        buttonsave.setBackground(new java.awt.Color(153, 255, 102));
        buttonsave.setLabel("SAVE");
        buttonsave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonsaveActionPerformed(evt);
            }
        });

        buttondelete.setBackground(new java.awt.Color(255, 51, 51));
        buttondelete.setLabel("DELETE");
        buttondelete.setName(""); // NOI18N
        buttondelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttondeleteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(12, 12, 12))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(92, 92, 92)
                        .addComponent(buttonsave, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(65, 65, 65)
                        .addComponent(buttondelete, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(249, 249, 249)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(buttonsave, javax.swing.GroupLayout.DEFAULT_SIZE, 47, Short.MAX_VALUE)
                            .addComponent(buttondelete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(0, 49, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 943, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 494, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buttondeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttondeleteActionPerformed
  System.out.println("Delete is clicked!");
        deleteCostumer();
    }//GEN-LAST:event_buttondeleteActionPerformed

    private void buttonsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonsaveActionPerformed
 System.out.println("Button Clicked");
        addCostumer();
    }//GEN-LAST:event_buttonsaveActionPerformed
    private CostumerController controller;
    private CostumerTableModel tableModel;
    private String selectedTaskId;
    private String saveMode;
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private java.awt.Button buttondelete;
    private java.awt.Button buttonsave;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelname;
    private javax.swing.JLabel jLabelpickup;
    private javax.swing.JLabel jLabelreserved;
    private javax.swing.JLabel jLabelstatus;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextAreaname;
    private javax.swing.JTextArea jTextAreapickup;
    private javax.swing.JTextArea jTextAreareserved;
    private javax.swing.JTextArea jTextAreastatus;
    // End of variables declaration//GEN-END:variables
}
