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
import util.IdGenerator;
import java.util.logging.Logger;
import java.util.logging.Level;
/**
 *
 * @author User
 */
public class ShopManager {
     private HashMap<String, Shop> shops; //list of tasks
    private final String FILE_PATH = "shopslist.ser";
    
    public ShopManager() {
        shops = new HashMap();
    }
    
     public void addShop(Shop shop) {
       
        String s = shop.getOrdered_date().substring(0, 4);
        
        String id = IdGenerator.generateId(Integer.parseInt(s));
       
        if (shops != null) {
            while (shops.containsKey(id)) {
                id = IdGenerator.generateId(Integer.parseInt(s));
            }
        }
        shop.setCode(id);
       
        shops.put(id, shop);
    }
     
     
     public Shop deleteShop(String id) {
    
        return shops.remove(id);
    }

    
    public Shop findShop(String id) {
        return shops.get(id);
    }

     public HashMap<String, Shop> findAll() {
        return shops;
    }
    
      public void setShop(Shop shop){
    
        shops.replace(shop.getCode(), shop);
    }
     
      public void loadShops() {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(FILE_PATH);
            try (ObjectInputStream ois = new ObjectInputStream(fis)) {
                Object readObj = ois.readObject();
                this.shops = (HashMap<String, Shop>) readObj;
            }
            fis.close();
        } catch (IOException | ClassNotFoundException e) {
            Logger.getLogger(ShopManager.class.getName()).log(Level.SEVERE, null, e);
        }
    }
      
       public int saveShops() {
        FileOutputStream fos = null;
        int errorCode = 0; 
        try {
            fos = new FileOutputStream(this.FILE_PATH);
            
            try ( ObjectOutputStream oos = new ObjectOutputStream(fos)) {
               
                oos.writeObject(shops);
            }
            fos.close();
        } catch (IOException e) {
            errorCode = 1;
            Logger.getLogger(ShopManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return errorCode;
    }
       
}
