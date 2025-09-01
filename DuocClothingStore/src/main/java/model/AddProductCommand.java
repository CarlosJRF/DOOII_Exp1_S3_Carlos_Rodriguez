/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lenovo
 */
public class AddProductCommand implements Command {
    
    private ShoppingCart cart;
    private IDiscountable product;

    public AddProductCommand(ShoppingCart cart, IDiscountable product) {
        this.cart = cart;
        this.product = product;
    }

    @Override
    public void execute() {
        cart.addProduct(product);
    }
    
    
    
}
