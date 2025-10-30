/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import model.Costumer;
import model.CostumerManager;
import ui.MainForm;


public class CostumerController {
    private final CostumerManager model;
    private MainForm view;
    
    
    public CostumerController(CostumerManager model) {
        this.model = model;
    }
    
    public void setView(MainForm view){
    this.view = view;
    }
    
    public void handleAddCostumer(String name, String pickup) {
        if (name.trim().isEmpty() || pickup.trim().isEmpty()) {
            return;
        }
        Costumer costumer = new Costumer();
        costumer.setName(name);
        costumer.setPickupdate(pickup);
        this.model.addCostumer(costumer);
        this.model.saveCostumers();
        if (this.view != null) {
            this.view.refreshCostumerList();
        }
    }
    
    public boolean handleDeleteCostumer(String id) {
        Costumer costumer = this.model.deleteCostumer(id);
        if (costumer != null) {
            this.model.saveCostumers();
            System.out.println("Deleted Task: " + costumer.getName());
            if (this.view != null) {
                this.view.refreshCostumerList();
            }
            return true;
        } else {
            System.out.println("Costumer not found");
            return false;
        }
    }

    public boolean handleUpdateCostumer(String id, String name, String pickup, String status) {
        if (name.trim().isEmpty() || pickup.trim().isEmpty()
                || status.trim().isEmpty()) {
            return false;
        }
        Costumer costumer = this.model.findCostumer(id);
        if (costumer == null) {
            return false;
        }
        costumer.setName(name);
        costumer.setPickupdate(pickup);
        costumer.setStatus(status);
        this.model.saveCostumers();
        if (this.view != null) {
            this.view.refreshCostumerList();
        }
        return true;
    }
    
     public List<Costumer> getAllCostumer() {
        Collection<Costumer> costumersFromMap = this.model.findAll().values();
        ArrayList<Costumer> costumerList = new ArrayList<>(costumersFromMap);
        return costumerList;
    }

    public Costumer getCostumerDetails(String id) {
        return this.model.findCostumer(id);
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

}
