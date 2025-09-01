/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Clase de instancia unica, aplicacion de patron singleton
 * @author Lenovo
 */
public class DiscountManager {
    
    
    private static DiscountManager instance;
    
    private double porcentajeDescuento;

    private DiscountManager(){
        
        this.porcentajeDescuento = 0.20;
    
}
    //Acceso a la instancia del DiscountManager
    public static DiscountManager getInstance(){
        if(instance == null){
            instance = new DiscountManager();
        }
        
        return instance;
    }
    
    
    //Metodo directo del DiscountManager para aplicar descuentos
    public double applyDiscount(double precio){  
        double descuento = precio * this.porcentajeDescuento;
        return precio - descuento;
        
    }
    
    
    //Metodo que aplica descuentos a traves de envolturas usando la interfaz IDiscountable
    public IDiscountable applyPercentageDiscount(IDiscountable product, double percentage){
        
        PercentageDiscountDecorator percentageDiscountDecoratorApplied = new PercentageDiscountDecorator(percentage, product);
        return percentageDiscountDecoratorApplied;
        
    }
    

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
}
