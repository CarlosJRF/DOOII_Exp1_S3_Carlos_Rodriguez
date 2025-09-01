/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lenovo
 */
public class PercentageDiscountDecorator extends ProductDiscountDecorator{
    
    private double percentage;

    public PercentageDiscountDecorator(double percentage, IDiscountable decoratedProduct) {
        super(decoratedProduct);
        this.percentage = percentage;
    }
    
    @Override
    public double getPrice(){

        double originalPrice = super.getPrice(); 
        double priceDiscounted = originalPrice - (originalPrice * percentage);
        return priceDiscounted;
    }
    
    
    
}
