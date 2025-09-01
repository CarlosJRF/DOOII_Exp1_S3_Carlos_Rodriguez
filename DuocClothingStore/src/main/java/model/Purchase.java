/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.List;

/**
 * Representa una compra finalizada, almacenando los productos y el total.
 */
public class Purchase {

    private final List<IDiscountable> purchasedItems;
    private final double totalPaid;

    public Purchase(List<IDiscountable> purchasedItems, double totalPaid) {
        this.purchasedItems = purchasedItems;
        this.totalPaid = totalPaid;
    }

    public List<IDiscountable> getPurchasedItems() {
        return purchasedItems;
    }

    public double getTotalPaid() {
        return totalPaid;
    }
}
