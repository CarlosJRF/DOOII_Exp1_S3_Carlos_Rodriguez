/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Command;
import model.IDiscountable;
import model.Purchase;
import model.RemoveProductCommand;
import model.ShoppingCart;
import view.ShoppingCartView;

public class CartController {

    private final ShoppingCart cart;
    private final Scanner sc;
    private final ShoppingCartView cartView;

    public CartController(ShoppingCart cart, Scanner sc) {
        this.cart = cart;
        this.sc = sc;
        this.cartView = new ShoppingCartView();
    }

    public void displayCart() {
        cartView.displayCart(cart.getItems());
    }

    public void handleRemoveProduct() {
    // verifica si el carrito está vacío
    if (cart.getItems().isEmpty()) {
        System.out.println("El carrito está vacío. No hay productos para eliminar.");
        return; 
    }

    // Muestra los productos del carrito con un número para que el usuario elija
    System.out.println("---- Seleccione un producto para eliminar ----");
    for (int i = 0; i < cart.getItems().size(); i++) {
        System.out.println((i + 1) + ". " + cart.getItems().get(i).getName());
    }
    System.out.println("0. Cancelar");

    System.out.print("Ingrese el numero del producto a eliminar: ");
    int selection = sc.nextInt();

    if (selection == 0) {
        System.out.println("Operación cancelada.");
        return;
    }

    int productIndex = selection - 1;

    // Validamos la selección del usuario
    if (productIndex >= 0 && productIndex < cart.getItems().size()) {
        IDiscountable productToRemove = cart.getItems().get(productIndex);
        
        // Creamos y ejecutamos el comando
        Command removeCommand = new RemoveProductCommand(cart, productToRemove);
        removeCommand.execute();
        
        System.out.println("¡'" + productToRemove.getName() + "' ha sido eliminado del carrito!");
    } else {
        System.out.println("Selección invalida.");
    }
}

public Purchase handleCheckout() {
    if (cart.getItems().isEmpty()) {
        System.out.println("El carrito está vacío. Agregue productos para comprar.");
        return null;
    }

    System.out.println("---- Resumen de la Compra ----");
    displayCart(); // Mostramos el carrito una última vez

    System.out.print("¿Desea confirmar la compra? (s/n): ");
    String confirmation = sc.next();

    if (confirmation.equalsIgnoreCase("s")) {
        double total = cart.calculateTotal();
        // Creamos una copia de la lista de items para la boleta
        List<IDiscountable> purchasedItems = new ArrayList<>(cart.getItems());
        
        Purchase newPurchase = new Purchase(purchasedItems, total);
        
        System.out.println("¡Compra realizada con exito!");
        
        // Vaciamos el carrito
        cart.clearCart();
        
        return newPurchase;
    } else {
        System.out.println("Compra cancelada.");
        return null;
    }
}
}
