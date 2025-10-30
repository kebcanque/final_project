/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.IdGenerator;

/**
 *
 * @author Admin
 */
public class CostumerManager {
     private HashMap<String, Costumer> costumers;
    private final String FILE_PATH = "costumersslist.ser";

    public CostumerManager() {
        costumers = new HashMap();
    }
     
    public void addCostumer(Costumer costumer) {
        String s = costumer.getPickupdate().substring(0, 4);
        String id = IdGenerator.generateId(Integer.parseInt(s));
        if (costumers != null) {
            while (costumers.containsKey(id)) {
                id = IdGenerator.generateId(Integer.parseInt(s));
            }
        }
        costumer.setCostumerId(id);
        costumers.put(id, costumer);
    }
     public Costumer deleteCostumer(String id) {
        return costumers.remove(id);
    }
    
     public Costumer findCostumer(String id) {
        return costumers.get(id);
    }
    
      public HashMap<String, Costumer> findAll() {
        return costumers;
    }
     
      public void setCostumer(Costumer costumer){
        costumers.replace(costumer.getCostumerId(), costumer);
    }
     
      public void loadCostumers() {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(FILE_PATH);
            try (ObjectInputStream ois = new ObjectInputStream(fis)) {
                Object readObj = ois.readObject();
                this.costumers = (HashMap<String, Costumer>) readObj;
            }
            fis.close();
        } catch (IOException | ClassNotFoundException e) {
            Logger.getLogger(CostumerManager.class.getName()).log(Level.SEVERE, null, e);
        }
    }
     
     public int saveCostumers() {
        FileOutputStream fos = null;
        int errorCode = 0; 
        try {
            fos = new FileOutputStream(this.FILE_PATH);
            try ( ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                oos.writeObject(costumers);
            }
            fos.close();
        } catch (IOException e) {
            errorCode = 1;
            Logger.getLogger(CostumerManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return errorCode;
    }
     
     
     
     
     
}
