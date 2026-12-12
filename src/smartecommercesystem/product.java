package smartecommercesystem;

public class product {
    int productid;
    String name;      // اسم المنتج
    String category;  // فئة المنتج (كانت ناقصة ومطلوبة في المشروع)
    double price;     // سعر المنتج
    int stock;        // المخزون

    // الـ Constructor الأساسي اللي بيستخدمه الـ AdminSystem
    public product(int productid, String name, String category, double price, int stock) {
        this.productid = productid;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    // Constructor إضافي (Overloaded) لو حد ضاف منتج من غير ما يبعت الفئة
    public product(int productid, String name, double price, int stock) {
        this(productid, name, "General", price, stock);
    }

    public int getProductId() {
        return productid;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    // ضرورية لتعديل السعر من الـ AdminSystem
    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    // ضرورية لتعديل المخزون في الـ AdminSystem والـ Checkout
    public void setStock(int stock) {
        this.stock = stock;
    }

    public String return_all() {
        String status = (stock == 0) ? " [OUT OF STOCK]" : "";
        return "ID: " + productid
                + " | Name: " + name
                + " | Category: " + category
                + " | Price: " + price
                + " | Stock: " + stock + status;
    }
}