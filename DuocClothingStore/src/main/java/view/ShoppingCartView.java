/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.util.List;
import model.IDiscountable;

/**
 *
 * @author Lenovo
 */
public class ShoppingCartView {
    
    public void displayCart(List<IDiscountable> cart){
        if(cart == null){
            System.out.println("El carrito esta vacio, agrege productos para continuar");
        }else{
            System.out.println("----: Carrito :----");
        double totalPrice = 0;
        for(IDiscountable element : cart){
            System.out.println(element.getName() + " " + element.getPrice());
            totalPrice = totalPrice + element.getPrice();
        }
        System.out.println("Total a pagar: " + totalPrice);
            
        }
        
    }
    
}
