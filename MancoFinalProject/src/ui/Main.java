package ui;

import controller.CostumerController;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import model.CostumerManager;
import java.util.logging.Logger;
import java.util.logging.Level;


public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, "Error setting System Look and Feel", ex);
        }

        
        CostumerManager costumerManager = new CostumerManager();
        costumerManager.loadCostumers();

        CostumerController controller = new CostumerController(costumerManager);
        
        java.awt.EventQueue.invokeLater(() -> {
            MainForm view = new MainForm(controller); 
            
            controller.setView(view);                                  
            view.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                    costumerManager.saveCostumers();
                    System.exit(0);
                }
            });
            view.setVisible(true);
        });
        
        
        
        
    }
      
}
