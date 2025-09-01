/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.util.List;
import model.Product;

/**
 *
 * @author Lenovo
 */
public class ProductMenuView {
    
    public void displayProducts(List<Product> listOfProducts){
        System.out.println("---- Nuestro catalogo ----");
        int contador = 1;
        for(Product element : listOfProducts){  
            System.out.println( contador + ". " + element.getName() + " - " + element.getPrice() + "$");
            contador ++;
        }
        System.out.println("0. Volver al menu anterior");
        System.out.println("---------------------");
        
    }
    
}
