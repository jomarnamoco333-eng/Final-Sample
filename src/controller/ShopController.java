/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import model.Shop;
import model.ShopManager;
import ui.MainForm;

/**
 *
 * @author User
 */
public class ShopController {
    
    
      private final ShopManager model;
    private MainForm view;

    public ShopController(ShopManager model) {
        this.model = model;
    }

    public void setView(MainForm view) {
        this.view = view;
    }

    public void handleAddShop(String item_description, String arrived_date) {
  
        if (item_description.trim().isEmpty() || arrived_date.trim().isEmpty()) {
            return;
        }

        Shop shop = new Shop();
        shop.setItem_description(item_description);
        shop.setArrived_date(arrived_date);

        this.model.addShop(shop);

        this.model.saveShops();
   
        if (this.view != null) {
            this.view.refreshShopList();
        }
    }

    public boolean handleDeleteShop(String id) {
   
        Shop shop = this.model.deleteShop(id);
        if (shop != null) {
            this.model.saveShops();
  
            System.out.println("Deleted Task: " + shop.getItem_description());
  
            if (this.view != null) {
                this.view.refreshShopList();
            }
            return true;
        } else {
            System.out.println("Item not found");
            return false;
        }
    }

    public boolean handleUpdateShop(String code, String item_description, String arrive_date, String status) {
     
        if (item_description.trim().isEmpty() || arrive_date.trim().isEmpty()
                || status.trim().isEmpty()) {
            return false;
        }
   
        Shop shop = this.model.findShop(code);
    
        if (shop == null) {
            return false;
        }

        shop.setItem_description(item_description);
        shop.setArrived_date(arrive_date);
        shop.setStatus(status);

        this.model.saveShops();
    
        if (this.view != null) {
            this.view.refreshShopList();
        }
        return true;
    }

    public List<Shop> getAllShop() {
 
        Collection<Shop> tasksFromMap = this.model.findAll().values();

        ArrayList<Shop> taskList = new ArrayList<>(tasksFromMap);
        return taskList;
    }

   
    public Shop getShopDetails(String id) {
        return this.model.findShop(id);
    }
}
