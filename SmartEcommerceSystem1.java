/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package smartecommercesystem1;

/**
 *
 * @author angeil rafaat
 */
public class SmartEcommerceSystem1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // بنعمل Hash Table و Stack
        ProductHashTable hash = new ProductHashTable();
        RecentlyViewedStack stack = new RecentlyViewedStack();

        // بنضيف منتجات في الـ Hash Table
        hash.insert(new Product(1001, "Laptop", 15000, 5));
        hash.insert(new Product(1002, "Mouse", 300, 10));
        hash.insert(new Product(1003, "Keyboard", 500, 7));

        // المستخدم شاف المنتجات دي
        stack.recordViewedProduct(1001, hash);
        stack.recordViewedProduct(1002, hash);
        stack.recordViewedProduct(1003, hash);

        // بنعرض سجل المشاهدة
        stack.display(hash);

        // بنطبع عدد المنتجات اللي اتسجلت
        System.out.println("Count = " + stack.count());

        // بنحذف المنتج رقم 1002 من الـ Hash Table
        hash.delete(1002);

        // بنعرض سجل المشاهدة بعد الحذف
        System.out.println("After deleting product:");
        stack.display(hash);
    }
        // TODO code application logic here
    }
    

