/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Costumer;

/**
 *
 * @author Admin
 */
public class CostumerTableModel extends AbstractTableModel {
    private List<Costumer> costumers;
    private final String[] COLUMN_NAMES = {"Costumer ID","Name",
        "Date Reserved", "Pick up Date", "Status"};

    public CostumerTableModel(){
        this.costumers = new ArrayList<>();
    
    }
    
    @Override
    public int getRowCount() {
         return this.costumers.size();
        
         }

    @Override
    public int getColumnCount() {
         return this.COLUMN_NAMES.length;
        
        }

    @Override
    public String getColumnName(int index) {
      return COLUMN_NAMES[index]; 
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
         Costumer costumer = costumers.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> costumer.getCostumerId();
            case 1 -> costumer.getName();
            case 2 -> costumer.getReservedate();
            case 3 -> costumer.getPickupdate();
            case 4 -> costumer.getStatus();
            default -> null;
        };
        
        }
     public void setCostumer(List<Costumer> costumers){
        this.costumers = costumers;
        fireTableDataChanged();
    }
    
    public String getCostumerId(int rowIndex){
        return costumers.get(rowIndex).getCostumerId();
    }
}
