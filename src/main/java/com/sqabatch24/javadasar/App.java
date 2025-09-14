package com.sqabatch24.javadasar;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Tentukan jumlah cart (item yang dibeli)
        System.out.print("Masukkan jumlah produk: ");
        int n = sc.nextInt();
        sc.nextLine();

        Cart[] carts = new Cart[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nProduk ke-" + (i + 1));

            System.out.print("Masukkan ID produk: ");
            String id = sc.nextLine();

            System.out.print("Masukkan nama produk: ");
            String name = sc.nextLine();

            System.out.print("Masukkan harga produk (int): ");
            int price = sc.nextInt();

            System.out.print("Masukkan quantity (byte): ");
            byte qty = sc.nextByte();
            sc.nextLine();

            Product p = new Product();
            p.setId(id);
            p.setName(name);
            p.setPrice(price);

            Cart c = new Cart();
            c.setProduct(p);
            c.setQuantity(qty);
            c.setSubtotal();     // hitung subtotal = price * qty

            carts[i] = c;
        }

        // Pilihan diskon hanya 30 / 50 / 70
        int d;
        while (true) {
            System.out.print("\nPilih diskon (30/50/70): ");
            d = sc.nextInt();
            if (d == 30 || d == 50 || d == 70) break;
            System.out.println("Pilihan diskon tidak valid. Coba lagi (30/50/70).");
        }

        Diskon diskon = new Diskon();
        diskon.setDiskon(d);

        Payment pay = new Payment(carts);
        pay.setDiscount(diskon);
        pay.summary();

        sc.close();
    }
}


