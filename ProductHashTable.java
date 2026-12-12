/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartecommercesystem1;

/**
 *
 * @author angeil rafaat
 */
public class ProductHashTable {
    // عدد الخانات (Buckets) في الجدول - رقم ثابت ومفروض في قواعد المتجر
    public static final int TABLE_SIZE = 11;

    /**
     * كلاس داخلي يمثل العقدة (Node) جوه سلسلة الـ Separate Chaining
     * كل عقدة شايلة مرجع للمنتج نفسه (Product) ومؤشر للعقدة اللي بعدها في نفس الخانة
     */
    private static class HashNode {
        Product product;
        HashNode next;

        HashNode(Product product) {
            this.product = product;
            this.next = null;
        }
    }

    // المصفوفة الأساسية للجدول (كل عنصر فيها هو بداية Linked List)
    private HashNode[] buckets;

    // عداد بيحسب إجمالي عدد المنتجات الموجودة حالياً في الجدول
    private int totalProducts;

    /**
     * Constructor: بيجهز الجدول فاضي في بداية تشغيل المتجر
     */
    public ProductHashTable() {
        this.buckets = new HashNode[TABLE_SIZE];
        this.totalProducts = 0;
    }

    /**
     * دالة الهاش (Hash Function):
     * بتاخد الـ productId وتحسب رقمه هيروح في أنهي خانة من 0 لـ 10
     * استخدمنا Math.abs عشان نضمن إن الناتج عمره ما يكون بالسالب
     */
    private int hash(int productId) {
        return Math.abs(productId) % TABLE_SIZE;
    }

    /**
     * إضافة منتج جديد في الـ Hash Table (بيستخدمها الـ Admin عند إضافة منتج)
     * - بيتأكد إن المنتج مش null وإن الـ ID بتاعه مش متكرر
     * - بيضيف العقدة الجديدة في أول السلسلة في الخانة المناسبة (O(1))
     *
     * @param product نفس كائن المنتج اللي اتضاف في الـ BST
     * @return true لو الإضافة نجحت، false لو المنتج null أو الـ ID موجود أصلاً
     */
    public boolean insert(Product product) {
        if (product == null) {
            return false;
        }

        int id = product.getProductId();

        // لو المنتج موجود أصلاً بنفس الـ ID نرفض التكرار
        if (search(id) != null) {
            return false;
        }

        int index = hash(id);
        HashNode newNode = new HashNode(product);

        // بنوصل العقدة الجديدة بأول السلسلة الموجودة في الخانة دي
        newNode.next = buckets[index];
        buckets[index] = newNode;
        totalProducts++;

        return true;
    }

    /**
     * البحث السريع عن منتج باستخدام الـ productId
     * (بيستخدمها الـ Customer والـ Admin والـ Cart والـ Stack)
     *
     * @param productId رقم المنتج المطلوب البحث عنه
     * @return كائن الـ Product لو لقيناه، أو null لو مش موجود
     */
    public Product search(int productId) {
        int index = hash(productId);
        HashNode current = buckets[index];

        // بنمشي على السلسلة في الخانة دي لحد ما نلاقي الـ ID المطابق
        while (current != null) {
            if (current.product.getProductId() == productId) {
                return current.product;
            }
            current = current.next;
        }

        return null; // المنتج مش موجود
    }

    /**
     * دالة مساعدة سريعة للتأكد هل المنتج لسه موجود في المتجر ولا اتحذف
     * (مفيدة جداً لـ أنجيل في Recently Viewed Stack عشان تتجاهل المنتجات المحذوفة)
     */
    public boolean contains(int productId) {
        return search(productId) != null;
    }

    /**
     * حذف منتج من الـ Hash Table باستخدام الـ productId
     * (بيستخدمها الـ Admin لما يحذف منتج، بعد ما يتأكد إنه مش في Cart أو Pending Order)
     *
     * @param productId رقم المنتج المراد حذفه
     * @return true لو اتحذف بنجاح، false لو مش موجود أصلاً
     */
    public boolean delete(int productId) {
        int index = hash(productId);
        HashNode current = buckets[index];
        HashNode prev = null;

        while (current != null) {
            if (current.product.getProductId() == productId) {
                // الحالة الأولى: المنتج اللي عايزين نحذفه هو أول عقدة في السلسلة
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    // الحالة الثانية: المنتج في نص أو آخر السلسلة، فبنخلي اللي قبله يشاور على اللي بعده
                    prev.next = current.next;
                }
                totalProducts--;
                return true;
            }
            prev = current;
            current = current.next;
        }

        return false; // ملقيناش المنتج عشان نحذفه
    }

    /**
     * بترجع عدد المنتجات الموجودة حالياً في الـ Hash Table
     * (شرط أساسي في قواعد البناء إن كل Module يكون فيه count() و size())
     */
    public int count() {
        return totalProducts;
    }

    /**
     * نفس دالة count() بالظبط عشان لو حد من التيم نده عليها باسم size()
     */
    public int size() {
        return totalProducts;
    }

    /**
     * بتشوف هل الجدول فاضي حالياً ولا لأ
     */
    public boolean isEmpty() {
        return totalProducts == 0;
    }

    /**
     * طباعة شكل الـ Hash Table بالكامل بكل الـ 11 خانة والسلاسل اللي جواهم
     * (مفيدة جداً في الـ Admin Dashboard وعشان تتأكدوا إن التوزيع والربط شغال صح)
     */
    public void display() {
        System.out.println("================ Product Hash Table (Size: " + TABLE_SIZE + ", Total Products: " + totalProducts + ") ================");
        for (int i = 0; i < TABLE_SIZE; i++) {
            System.out.print("Bucket [" + i + "]: ");
            HashNode current = buckets[i];

            if (current == null) {
                System.out.println("EMPTY");
            } else {
                while (current != null) {
                    Product p = current.product;
                    System.out.print("[ID: " + p.getProductId()
                            + " | " + p.getName()
                            + " | Price: " + p.getPrice()
                            + " | Stock: " + p.getStock() + "]");
                    if (current.next != null) {
                        System.out.print(" -> ");
                    }
                    current = current.next;
                }
                System.out.println();
            }
        }
        System.out.println("=====================================================================================");
    }
}
