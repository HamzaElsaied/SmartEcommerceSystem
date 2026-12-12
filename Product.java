/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartecommercesystem1;

/**
 *
 * @author angeil rafaat
 */
public class Product {
    int productid;
    String name;
    double price;
    int stock;

    // ده الكونستراكتور، بنستخدمه عشان نحط بيانات المنتج أول ما نعمله
    public Product(int productid, String name, double price, int stock) {
        this.productid = productid;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // دي بترجع رقم المنتج
    public int getProductId() {
        return productid;
    }

    // دي بترجع اسم المنتج
    public String getName() {
        return name;
    }

    // دي بترجع سعر المنتج
    public double getPrice() {
        return price;
    }

    // دي بترجع الكمية الموجودة في المخزن
    public int getStock() {
        return stock;
    }

    // دي بترجع بيانات المنتج كلها في شكل نص
    public String return_all() {
        return "ID product: " + productid
                + " | Name product: " + name
                + " | Price product: " + price
                + " | Stock: " + stock;
    }
    
}
