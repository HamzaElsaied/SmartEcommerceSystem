/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartecommercesystem1;

/**
 *
 * @author angeil rafaat
 */
public class RecentlyViewedStack {
    // دي المصفوفة اللي هنخزن فيها أرقام المنتجات اللي المستخدم شافها
    private int[] stack;

    // ده بيحدد مكان آخر منتج اتحط في الـ Stack
    private int top;

    // أقصى عدد منتجات نقدر نخزنهم هو 10
    private static final int MAX_SIZE = 10;

    // هنا بنجهز الـ Stack ونخليه فاضي في البداية
    public RecentlyViewedStack() {
        stack = new int[MAX_SIZE];
        top = -1;
    }

    // هنا بنضيف رقم المنتج اللي المستخدم شافه
    public void push(int productId) {

        // لو الـ Stack اتملى، بنمسح كل المنتجات اللي فيه
        if (top == MAX_SIZE - 1) {
            clear();
        }

        // بنضيف رقم المنتج في المكان اللي بعد آخر عنصر
        stack[++top] = productId;
    }

    // هنا بنشيل آخر منتج اتضاف وبنرجع رقمه
    public int pop() {

        // لو الـ Stack فاضي، مفيش حاجة نشيلها
        if (isEmpty()) {
            return -1;
        }

        // بنرجع آخر رقم وبنقلل قيمة top
        return stack[top--];
    }

    // هنا بنجيب رقم آخر منتج اتشاف من غير ما نمسحه
    public int peek() {

        // لو مفيش منتجات بنرجع -1
        if (isEmpty()) {
            return -1;
        }

        return stack[top];
    }

    // هنا بنتأكد إذا كان الـ Stack فاضي ولا لأ
    public boolean isEmpty() {
        return top == -1;
    }

    // هنا بنفضي الـ Stack ونخليه فاضي تاني
    public void clear() {
        top = -1;
    }

    // هنا بنحسب عدد المنتجات الموجودة في الـ Stack
    public int size() {
        return top + 1;
    }

    // دي بترجع عدد المنتجات الموجودة
    public int count() {
        return size();
    }

    // هنا بنسجل المنتج اللي المستخدم شافه
    public void recordViewedProduct(int productId, ProductHashTable hashTable) {

        // بنستخدم الـ Hash Table عشان ندور على المنتج بالـ ID بتاعه
        Product p = hashTable.search(productId);

        // لو المنتج مش موجود، مش هنسجله
        if (p == null) {
            System.out.println("Product not found");
            return;
        }

        // لو المنتج موجود، بنضيف رقمه في الـ Stack
        push(productId);

        System.out.println("Product added to recently viewed history ");
    }

    // هنا بنعرض المنتجات اللي المستخدم شافها من الأحدث للأقدم
    public void display(ProductHashTable hashTable) {

        // لو سجل المشاهدة فاضي بنطبع رسالة ونخرج
        if (isEmpty()) {
            System.out.println("Recently viewed history is empty");
            return;
        }

        System.out.println("Recently Viewed Products:");

        // بنبدأ من آخر منتج اتضاف ونرجع لحد أول منتج
        for (int i = top; i >= 0; i--) {

            // بناخد رقم المنتج من الـ Stack وندور عليه في الـ Hash Table
            Product p = hashTable.search(stack[i]);

            // لو المنتج لسه موجود بنعرض بياناته
            if (p != null) {
                System.out.println(p.return_all());
            }

            // لو المنتج اتحذف من الـ Hash Table مش هنعرضه
        }
    }
    
}
