package com.sqabatch24.javadasar;

import java.util.ArrayList;
import java.util.Scanner;

public class App 
{
    public static void main( String[] args ) {
        Product produk01 = new Product();
        produk01.setId("P001");
        produk01.setName("Produk 1");
        produk01.setPrice(25000);

        Product produk02 = new Product();
        produk02.setId("P002");
        produk02.setName("Produk 2");
        produk02.setPrice(10500);

        Product produk03 = new Product();
        produk03.setId("P003");
        produk03.setName("Produk 3");
        produk03.setPrice(94500);

        /* Cart cart1 = new Cart();
        cart1.setProduct(produk01);
        cart1.setQuantity(2);
        cart1.setSubtotal();

        Cart cart2 = new Cart();
        cart2.setProduct(produk02);
        cart2.setQuantity(1);
        cart2.setSubtotal();

        Cart cart3 = new Cart();
        cart3.setProduct(produk03);
        cart3.setQuantity(5);
        cart3.setSubtotal(); */

        Cart[] carts = {
            new Cart(produk01, 2),
            new Cart(produk02, 1),
            new Cart(produk03, 5)
        };

        Payment paymentSummary = new Payment(carts);

        paymentSummary.summary(); 

        /* System.out.println(cart1.getProduct().getName());
        System.out.println("Harga: " + cart1.getProduct().getPrice());
        System.out.println("Quantity: " + cart1.getQuantity());
        System.out.println("Subtotal: " + cart1.getSubtotal());

        System.out.println(cart2.getProduct().getName());
        System.out.println("Harga: " + cart2.getProduct().getPrice());
        System.out.println("Quantity: " + cart2.getQuantity());
        System.out.println("Subtotal: " + cart2.getSubtotal());

        System.out.println(cart3.getProduct().getName());
        System.out.println("Harga: " + cart3.getProduct().getPrice());
        System.out.println("Quantity: " + cart3.getQuantity());
        System.out.println("Subtotal: " + cart3.getSubtotal());

        // quantity => keranjang belanja => object cart
        // stock => punya produk */
    }
}

