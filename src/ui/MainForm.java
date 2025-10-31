/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;
import controller.ShopController;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.UIManager;
import model.Shop;

/**
 *
 * @author User
 */
public class MainForm extends javax.swing.JFrame {


    
    public MainForm(ShopController controller) {
         this.controller = controller;
        this.tableModel = new ShopTableModel();
                
        initComponents();
        setUpDefaultDisplay();
        
        setupListTable();
        setUpRowSelectionListener();        
        
        refreshShopList();
        
    }
  private void setUpDefaultDisplay(){
        //default labels and textfield visibility
        this.jLabelstatus.setVisible(false);
        this.jLabelordereddate.setVisible(false);
        this.jTextFieldstatus.setVisible(false);
        this.jTextordered.setVisible(false);
        //default textfield text
        this.jTextFieldstatus.setText("");
        this.jTextordered.setText("");
        this.jTextordered.setText("");
        this.jTextarrived.setText("");
        
        //default buttons
        this.jButtoncancel.setEnabled(false);
        //default action for save is add
        this.saveMode = "ADD";
    }
    
     private void setupListTable() {
        //set the modified tablemodel
        jTableListofShop.setModel(tableModel);
        //This forces the JTable to use the names from taskTableModel.getColumnName(int)
        jTableListofShop.getTableHeader().setReorderingAllowed(false);
        // IMPORTANT: Tell the JTable to use the model's column names
        jTableListofShop.setAutoCreateColumnsFromModel(true);
        //need this line if the column count changed:
        jTableListofShop.createDefaultColumnsFromModel();
        setupTableColumnWidths();
    }
     
      public void refreshShopList(){
        String savedSelectedId = this.selectedTaskId; //selectedTaskId is the props
        System.out.println("Selected Item  code:" + savedSelectedId);
                
        List<Shop> shops = controller.getAllShop();
        for (Shop shop : shops) {
            System.out.println(shop);
        }
        //2. Update the JTableModel to 
        this.tableModel.setTasks(shops);
        
        if (savedSelectedId != null) {
            int newModelRow = -1;
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (savedSelectedId.equals(tableModel.getTaskId(i))) {
                    newModelRow = i;
                    break;
                }
            }
            if (newModelRow != -1) {
                int newTableRow = jTableListofShop.convertRowIndexToView(newModelRow);
                jTableListofShop.setRowSelectionInterval(newTableRow, newTableRow);                
            } else {
                this.selectedTaskId = null;
                setUpDefaultDisplay();
            }
        }
    }
     
      private void setupTableColumnWidths(){
        // Ensure the TableModel is set before calling this method!
        javax.swing.table.TableColumnModel columnModel = jTableListofShop.getColumnModel();

        // Column 0: ID (Short, hidden or very narrow)
        columnModel.getColumn(0).setPreferredWidth(70);
        // Optional: Make the ID column hidden or very small
        columnModel.getColumn(0).setMaxWidth(70);
        columnModel.getColumn(0).setMinWidth(70);

        // Column 1: Task Description (The main content, should be wide)
        columnModel.getColumn(1).setPreferredWidth(300);
        columnModel.getColumn(1).setWidth(180);
        
        // Column 2: Done (DeadLine, should be narrow)
        columnModel.getColumn(2).setPreferredWidth(70);
        columnModel.getColumn(2).setWidth(122);
       
        columnModel.getColumn(2).setMinWidth(70);
        
        // Column 3: Done (DeadLine, should be narrow)
        columnModel.getColumn(3).setPreferredWidth(300);
        columnModel.getColumn(3).setWidth(122);
  
        columnModel.getColumn(3).setMinWidth(70);
    
        // Column 3: Done (Status, should be narrow)
        columnModel.getColumn(4).setPreferredWidth(50);
        columnModel.getColumn(4).setMaxWidth(70); 
        columnModel.getColumn(4).setMinWidth(50);
    
        // Optional: Disable auto-resize to give full control to preferred widths
        jTableListofShop.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_LAST_COLUMN);
        // The default AUTO_RESIZE_SUBSEQUENT_COLUMNS might also work, but AUTO_RESIZE_LAST_COLUMN 
        // is often best when you've manually set all other column sizes.
    }
     
      private void setUpRowSelectionListener(){
        jTableListofShop.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = jTableListofShop.getSelectedRow();
                //if row is selected
                if (selectedRow != -1) {
                    int modelRow = jTableListofShop.convertRowIndexToModel(selectedRow);
                    String taskId = this.tableModel.getTaskId(modelRow);
                    Shop selectedTask = controller.getShopDetails(taskId);
                    displaySelectedTask(selectedTask);
                }
            } else {
                setUpDefaultDisplay();
            }
        });        
    }
     
       private void displaySelectedTask(Shop shop){
        this.jTextdescription.setText(shop.getItem_description());
        this.jTextarrived.setText(shop.getArrived_date());
        this.selectedTaskId = shop.getCode();
        this.jTextFieldstatus.setText(shop.getStatus());
        this.jTextordered.setText(shop.getOrdered_date());
        
        //make some fields visible for editing
        this.jLabelitemdescription.setVisible(true);
        this.jLabelordereddate.setVisible(true);
        this.jTextordered.setVisible(true);
        this.jTextFieldstatus.setVisible(true);
        
        //enables the delete button
        this.jButtoncancel.setEnabled(true);
        //change save button to update
        this.saveMode = "UPDATE";
        System.out.println("SaveMode:" + saveMode);
    }
    
    
    private void addShop(){
        //check fields
        String desc = this.jTextdescription.getText();
        String deadline = this.jTextarrived.getText();
        String status = this.jTextFieldstatus.getText();
        boolean success = false;
        //show error message if fields are empty
        //saveMode = "ADD"
        if (this.saveMode.equalsIgnoreCase("ADD")) {
            if (desc.trim().isEmpty() || deadline.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All Fields are required", "Add Item", 0);
                return;
            }
            //call the controller handler
            controller.handleAddShop(desc, deadline);
            success = true;
            JOptionPane.showMessageDialog(this, "Item Successfully added", "Add Item", 1);
        } else if(this.saveMode.equalsIgnoreCase("UPDATE")){
            boolean res = controller.handleUpdateShop(this.selectedTaskId, desc, deadline, status);
            if (res) {
                JOptionPane.showMessageDialog(this, "Item Successfully Updated", "Update Item", 1);
                success = true;
            } else {
                JOptionPane.showMessageDialog(this, "An error occured while updating Item", "Update Item", 0);
            }
        }     
        
       //clear fields and return display to default if success
        if (success) {
            this.jTableListofShop.clearSelection();
            setUpDefaultDisplay();
            this.selectedTaskId = null;
        }       
    }
     
     private void deleteShop(){
        if (this.selectedTaskId != null) {
            int confirmDeletion = JOptionPane.showConfirmDialog(
                    this, 
                    "Are you sure you want to delete this Item? This cannot be undone.",
                    "Confirm Item Deletion", 
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            //if response is yes
            if (confirmDeletion == JOptionPane.YES_OPTION) {
                boolean success = controller.handleDeleteShop(this.selectedTaskId);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Item Successfully Deleted", "Item Deletion", 1);
                    //clear the display
                    this.jTableListofShop.clearSelection();
                } else { //error message if deletion failed
                    JOptionPane.showMessageDialog(this, "An error occured while deleting the Item", "Item Deletion", 0);
                }
            } else {
                //do nothing
            }
        }
    }
            
     
     
     
     
     
     
     
     
     
     
     
     
     
     
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabelitemdescription = new javax.swing.JLabel();
        jLabelordereddate = new javax.swing.JLabel();
        jLabelarrivedcreated = new javax.swing.JLabel();
        jTextdescription = new javax.swing.JTextField();
        jTextordered = new javax.swing.JTextField();
        jTextarrived = new javax.swing.JTextField();
        jButtonorder = new javax.swing.JButton();
        jButtoncancel = new javax.swing.JButton();
        jLabelstatus = new javax.swing.JLabel();
        jTextFieldstatus = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableListofShop = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 153, 51));
        jLabel1.setText("Online Shopping System");

        jLabelitemdescription.setText("Item Desription");

        jLabelordereddate.setText("Ordered Date");

        jLabelarrivedcreated.setText("Arrived Date");

        jButtonorder.setBackground(new java.awt.Color(153, 153, 153));
        jButtonorder.setForeground(new java.awt.Color(204, 102, 0));
        jButtonorder.setText("Order");
        jButtonorder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonorderActionPerformed(evt);
            }
        });

        jButtoncancel.setBackground(new java.awt.Color(153, 153, 153));
        jButtoncancel.setForeground(new java.awt.Color(204, 102, 0));
        jButtoncancel.setText("Cancel");
        jButtoncancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtoncancelActionPerformed(evt);
            }
        });

        jLabelstatus.setText("Status");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jTextdescription)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelitemdescription)
                            .addComponent(jLabelstatus))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jTextFieldstatus)
                                .addGap(18, 18, 18)
                                .addComponent(jButtonorder, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButtoncancel, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelordereddate)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jTextordered)
                                        .addGap(5, 5, 5)))
                                .addGap(9, 9, 9)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelarrivedcreated)
                                    .addComponent(jTextarrived, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelitemdescription)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextdescription, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextordered, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextarrived, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabelordereddate)
                        .addComponent(jLabelarrivedcreated, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelstatus)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButtonorder)
                        .addComponent(jButtoncancel))
                    .addComponent(jTextFieldstatus))
                .addGap(29, 29, 29))
        );

        jPanel3.setBackground(new java.awt.Color(153, 153, 153));
        jPanel3.setForeground(new java.awt.Color(153, 153, 153));

        jTableListofShop.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "CODE", "Item Description", "Ordered Date", "Arrived Date", "Status"
            }
        ));
        jTableListofShop.setPreferredSize(new java.awt.Dimension(500, 80));
        jScrollPane1.setViewportView(jTableListofShop);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(124, 124, 124)
                        .addComponent(jLabel1)
                        .addGap(0, 100, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonorderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonorderActionPerformed
        System.out.println("Button Clicked");
        addShop();
    }//GEN-LAST:event_jButtonorderActionPerformed

    private void jButtoncancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtoncancelActionPerformed
        System.out.println("Delete is clicked!");
        deleteShop();
    }//GEN-LAST:event_jButtoncancelActionPerformed

    
   private ShopController controller;
    private ShopTableModel tableModel;
    private String selectedTaskId;
    private String saveMode;

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtoncancel;
    private javax.swing.JButton jButtonorder;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelarrivedcreated;
    private javax.swing.JLabel jLabelitemdescription;
    private javax.swing.JLabel jLabelordereddate;
    private javax.swing.JLabel jLabelstatus;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableListofShop;
    private javax.swing.JTextField jTextFieldstatus;
    private javax.swing.JTextField jTextarrived;
    private javax.swing.JTextField jTextdescription;
    private javax.swing.JTextField jTextordered;
    // End of variables declaration//GEN-END:variables
}
