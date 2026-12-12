package smartecommercesystem;

public class product {
    int productid;
    String name; // اسم المنتج
    double price; // سعر المنتج
    int stock; // المخزون

    public product(int productid, String name, double price, int stock) {
        this.productid = productid;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getProductId() {
        return productid;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String return_all() {
        return "ID product:" + productid + "|Name product:" + name + "|Price product:" + price + "|Stock:" + stock;
    }
}