/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class ShoppingCart {
    
    private List<IDiscountable> items;

    public ShoppingCart(List<IDiscountable> items) {
        this.items = items;
    }
    
    public ShoppingCart() {
        this.items = new ArrayList<>();
    }
    
    public void addProduct (IDiscountable product){
        items.add(product);
    }
    
    public void removeProduct (IDiscountable product){
        items.remove(product);
    }

    public List<IDiscountable> getItems() {
        return items;
    }

    public void setItems(List<IDiscountable> items) {
        this.items = items;
    }
    
    public double calculateTotal() {
    double total = 0;
    for (IDiscountable item : items) {
        total += item.getPrice();
    }
    return total;
    }

    public void clearCart() {
    items.clear();
    }
    
    
}
