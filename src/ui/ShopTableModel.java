/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Shop;

/**
 *
 * @author User
 */
public class ShopTableModel extends AbstractTableModel {
     private List<Shop> shops;
    private final String[] COLUMN_NAMES = {"CODE","Item Description",
        "Ordered Date", "Arrived Date", "Status"};
    
    public ShopTableModel(){
        this.shops = new ArrayList<>();
    }    

    @Override
    public int getRowCount() {
    return this.shops.size();  
    }

    @Override
    public String getColumnName(int index) {
       return COLUMN_NAMES[index]; 
    }

    @Override
    public int getColumnCount() {
     return this.COLUMN_NAMES.length;    
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Shop shop = shops.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> shop.getCode();
            case 1 -> shop.getItem_description();
            case 2 -> shop.getOrdered_date();
            case 3 -> shop.getArrived_date();
            case 4 -> shop.getStatus();
            default -> null;
        };
    }
     public void setTasks(List<Shop> tasks){
        this.shops = tasks;
        fireTableDataChanged();
    }
    
    public String getTaskId(int rowIndex){
        return shops.get(rowIndex).getCode();
    }
}
