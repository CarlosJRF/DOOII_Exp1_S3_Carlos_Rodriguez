/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Product;
import model.Purchase;
import model.ShoppingCart;
import view.PrincipalMenuView;
import view.ReceiptView;

public class MenuController {

    private final Scanner sc;
    private final ShoppingCart cart;
    private final List<Product> listOfProduct;
    private final ProductController productController;
    private final CartController cartController;
    private final ReceiptView receiptView;
    private Purchase lastPurchase;

    public MenuController() {
        this.sc = new Scanner(System.in);
        this.cart = new ShoppingCart();
        this.listOfProduct = new ArrayList<>();
        // Inicializamos los otros controladores, pasándoles las dependencias que necesitan
        this.productController = new ProductController(cart, listOfProduct, sc);
        this.cartController = new CartController(cart, sc);
        this.receiptView = new ReceiptView();
        
        // Cargamos los productos iniciales
        loadProducts();
    }

    private void loadProducts() {
        Product pants = new Product("Pantalones", 12000.00, "pants");
        Product tShirts = new Product("Poleras", 8000.00, "tShirts");
        Product jackets = new Product("Chaquetas", 30000.00, "jackets");
        listOfProduct.add(pants);
        listOfProduct.add(tShirts);
        listOfProduct.add(jackets);
    }

    private void showLastReceipt() {
    receiptView.displayReceipt(lastPurchase);
    }

    public void start() {
        PrincipalMenuView principalMenu = new PrincipalMenuView();
        boolean running = true;

        while (running) {
            principalMenu.displayMenu();
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    // Delegamos al ProductController
                    productController.handleProductMenu();
                    break;
                case 2:
                    // Delegamos al CartController
                    cartController.displayCart();
                    break;
                case 3:
                    //Remueve producto delega a cartController
                    cartController.handleRemoveProduct();
                    break;
                case 4:
                    //Ejecuta una compra, tomando los productos seleccionados esto a traves de cartController
                    Purchase completedPurchase = cartController.handleCheckout();
                    //Chequea que no este vacio
                    if (completedPurchase != null) {
                    this.lastPurchase = completedPurchase; // Guardamos la compra
                    receiptView.displayReceipt(this.lastPurchase); // Mostramos la boleta inmediatamente
                    }
                    break;
                case 5:
                    showLastReceipt();
                    break;
                case 0:
                    System.out.println("Salir");
                    running = false;
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }
    }
}
