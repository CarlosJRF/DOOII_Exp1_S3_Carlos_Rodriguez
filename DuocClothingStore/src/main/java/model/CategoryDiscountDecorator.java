/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Decorador concreto que aplica descuento por categoria de producto
 * @author Lenovo
 */
public class CategoryDiscountDecorator extends ProductDiscountDecorator {

 
    private String category;
    private double discountPercentage;

    public CategoryDiscountDecorator(IDiscountable decoratedProduct, String category, double discountPercentage) {
        super(decoratedProduct);
        this.category = category;
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double getPrice() {
        double originalPrice = super.getPrice();
        
        if (decoratedProduct instanceof Product && ((Product) decoratedProduct).getCategory().equalsIgnoreCase(this.category)) {
            return originalPrice * (1 - discountPercentage);
        }
        return originalPrice;
    }
}
    

