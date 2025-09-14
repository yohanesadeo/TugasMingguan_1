package com.sqabatch24.javadasar;

public class Payment {
    private int grandTotal;
    private Cart[] carts;
    private Diskon discount; // pakai kelas Diskon (sesuai diagram)

    public Payment(Cart[] carts) {
        this.carts = carts;
        calculate();
    }

    public int getGrandTotal() {
        return grandTotal;
    }

    public void setDiscount(Diskon discount) {
        this.discount = discount;
    }

    // -- private methods (sesuai diagram) --
    private void calculate() {
        grandTotal = 0;
        if (carts != null) {
            for (Cart c : carts) {
                if (c != null) {
                    grandTotal += c.getSubtotal();
                }
            }
        }
    }

    private double calculateDiscount() {
        if (discount == null) return 0.0;
        return grandTotal * (discount.getDiskon() / 100.0);
    }

    private double calculateDiscountPrice() {
        return grandTotal - calculateDiscount();
    }

    public void summary() {
        System.out.println("\n===== Summary =====");

        // tampilkan semua barang
        if (carts != null) {
            for (Cart c : carts) {
                Product p = c.getProduct();
                if (p != null) {
                    System.out.println("- " + p.getName()
                            + " | Qty: " + c.getQuantity()
                            + " | Harga: " + p.getPrice()
                            + " | Subtotal: " + c.getSubtotal());
                }
            }
        }

        // total dan diskon
        System.out.println("Harga before discount: " + grandTotal);
        System.out.println("Diskon: " + discount.getDiskon() + "%");
        System.out.println("Harga diskon: " + calculateDiscount());
        System.out.println("Harga after discount: " + calculateDiscountPrice());
    }
}

