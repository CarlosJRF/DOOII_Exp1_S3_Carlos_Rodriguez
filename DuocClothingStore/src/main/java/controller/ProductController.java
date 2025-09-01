/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import java.util.Scanner;
import model.AddProductCommand;
import model.CategoryDiscountDecorator;
import model.Command;
import model.DiscountManager;
import model.IDiscountable;
import model.Product;
import model.ShoppingCart;
import view.ProductMenuView;

public class ProductController {

    private final ShoppingCart cart;
    private final List<Product> listOfProduct;
    private final Scanner sc;
    private final ProductMenuView productMenuView;

    public ProductController(ShoppingCart cart, List<Product> listOfProduct, Scanner sc) {
        this.cart = cart;
        this.listOfProduct = listOfProduct;
        this.sc = sc;
        this.productMenuView = new ProductMenuView();
    }

    public void handleProductMenu() {
        boolean productMenuRunning = true;
        while (productMenuRunning) {
            productMenuView.displayProducts(listOfProduct);
            System.out.println("Seleccione un producto (0 para volver al menú principal):");
            int userSelection = sc.nextInt();

            if (userSelection == 0) {
                productMenuRunning = false; // Salimos del submenú
            } else {
                addProductToCart(userSelection);
            }
        }
    }

    private void addProductToCart(int selection) {
        int productIndex = selection - 1;
        if (productIndex >= 0 && productIndex < listOfProduct.size()) {
            Product productToAdd = listOfProduct.get(productIndex);
            
            // Invocamos la instancia unica del DiscountManager
            DiscountManager manager = DiscountManager.getInstance();
            
            // Aplicamos el decorator para el descuento
            IDiscountable discountedProduct = manager.applyPercentageDiscount(productToAdd, 0.1);

            //Si el producto es de la categoria con descuento especial agregamos otro decorador
            if (productToAdd.getCategory().equalsIgnoreCase("jackets")) {
            System.out.println("¡Descuento especial del 10% adicional aplicado a la chaqueta!");
            // Envolvemos el producto ya descontado con el nuevo decorador de categoría
            discountedProduct = new CategoryDiscountDecorator(discountedProduct, "jackets", 0.10);
        }
            
            // Usamos el Command para agregar el producto
            Command addCommand = new AddProductCommand(cart, discountedProduct);
            addCommand.execute();
            
            System.out.println("¡'" + productToAdd.getName() + "' ha sido añadido al carrito!");
        } else {
            System.out.println("Opción inválida, por favor intente de nuevo.");
        }
    }
}