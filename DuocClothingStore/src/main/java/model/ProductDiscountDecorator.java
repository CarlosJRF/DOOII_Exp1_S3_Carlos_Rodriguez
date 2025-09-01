/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lenovo
 */
public abstract class ProductDiscountDecorator implements IDiscountable{
    
    protected IDiscountable decoratedProduct;

    public ProductDiscountDecorator(IDiscountable decoratedProduct) {
        this.decoratedProduct = decoratedProduct;
    }
    
    @Override
    public double getPrice(){
        return decoratedProduct.getPrice();
    }
    
    @Override
    public String getName(){
        return decoratedProduct.getName();
    }
    
    
    
}
