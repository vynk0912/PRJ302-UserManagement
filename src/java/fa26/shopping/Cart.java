/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fa26.shopping;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author anhho
 */
public class Cart {

    private Map<String, Product> cart;

    public Cart() {
    }

    public Cart(Map<String, Product> cart) {
        this.cart = cart;
    }

    public Map<String, Product> getCart() {
        return cart;
    }

    public void setCart(Map<String, Product> cart) {
        this.cart = cart;
    }

    public boolean add(Product product) {
        boolean check = false;
        try {
            if (this.cart == null) {
                this.cart = new HashMap<>();
            }
            String key = product.getId() + "";
            if (this.cart.containsKey(key)) {
                int currentQuantity = this.cart.get(key).getQuantity();
                product.setQuantity(currentQuantity + product.getQuantity());
            }
            this.cart.put(key, product);
            check = true;
        } catch (Exception e) {
        }
        return check;
    }

    public boolean edit(String id, int quantity) {
        boolean check = false;
        try {
            if (this.cart != null && this.cart.containsKey(id) && quantity > 0) {
                this.cart.get(id).setQuantity(quantity);
                check = true;
            }
        } catch (Exception e) {
        }
        return check;
    }

    public boolean remove(String id) {
        boolean check = false;
        try {
            if (this.cart != null && this.cart.containsKey(id)) {
                this.cart.remove(id);
                check = true;
            }
        } catch (Exception e) {
        }
        return check;
    }

}
