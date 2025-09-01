/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.IDiscountable;
import model.Purchase;

/**
 * Vista responsable de mostrar la boleta de una compra.
 */
public class ReceiptView {

    public void displayReceipt(Purchase purchase) {
        if (purchase == null) {
            System.out.println("No hay ninguna boleta para mostrar.");
            return;
        }

        System.out.println("\n========= BOLETA DE COMPRA =========");
        System.out.println("Gracias por su compra en Duoc Clothing Store!");
        System.out.println("------------------------------------");
        System.out.println("Producto: \t\tPrecio final: ");
        System.out.println("------------------------------------");

        for (IDiscountable item : purchase.getPurchasedItems()) {
            // Formateo para que los precios queden alineados
            System.out.printf("%-20s $%.2f%n", item.getName(), item.getPrice());
        }

        System.out.println("------------------------------------");
        System.out.printf("Total pagado:\t\t$%.2f%n", purchase.getTotalPaid());
        System.out.println("====================================\n");
    }
}