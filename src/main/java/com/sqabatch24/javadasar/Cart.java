package com.sqabatch24.javadasar;

public class Cart {
    private Product product;
    private int quantity;
    private int subtotal;

    public Cart(Product product, int quantity) {
        setProduct(product);
        setQuantity(quantity);
        setSubtotal();
    }

    public Product getProduct() {
        return product;
    }
    public void setProduct(Product product) {
        this.product = product;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public int getSubtotal() {
        return subtotal;
    }
    public void setSubtotal() {
        // quantity x harga barang
        this.subtotal = quantity * product.getPrice();
    }

    
}
