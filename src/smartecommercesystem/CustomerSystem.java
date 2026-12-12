/**
 *
 * @author Anss
 */
package smartecommercesystem;
import java.util.Scanner;
/**
 * كلاس CustomerSystem (نظام العميل والتكامل بين الهياكل):
 * ده الكلاس المسؤول عن كل العمليات اللي العميل يقدر يعملها في المتجر،
 * وهو اللي بيربط كل هياكل البيانات ببعض (الـ BST، والـ Hash Table، والـ Cart، والـ Orders، والـ Stack)
 * بحيث يشتغلوا مع بعض بتناغم من غير ما هيكل يبوظ بيانات التاني.
 */
public class CustomerSystem {

    // مراجع (References) لهياكل البيانات الأساسية في المتجر
    private BST productTree;
    private ProductHashTable hashTable;
    private ShoppingCart cart;
    private CircularQueue orderQueue;
    private RecentlyViewedStack recentStack;
    private RecommendationSystem recommendationSystem;

    // عداد بيحسب عدد عمليات الشراء الناجحة (الـ Checkouts) اللي العميل نفذها في الجلسة
    private int completedCheckoutsCount;

    /**
     * الـ Constructor:
     * بيستقبل كل الهياكل اللي اتبنت في السيستم ويربطها ببعض جوه نظام العميل.
     */
    public CustomerSystem(BST productTree,
                          ProductHashTable hashTable,
                          ShoppingCart cart,
                          CircularQueue orderQueue,
                          RecentlyViewedStack recentStack,
                          RecommendationSystem recommendationSystem) {
        this.productTree = productTree;
        this.hashTable = hashTable;
        this.cart = cart;
        this.orderQueue = orderQueue;
        this.recentStack = recentStack;
        this.recommendationSystem = recommendationSystem;
        this.completedCheckoutsCount = 0;
    }

    // =========================================================================
    // 1. تصفح المنتجات (Browse Products) باستخدام شجرة البحث الثنائية (BST)
    // =========================================================================

    public void browseProductsAscending() {
        System.out.println("\n--- تصفح المنتجات (من الأرخص للأغلى) ---");
        if (productTree == null || productTree.isEmpty()) {
            System.out.println("المتجر فاضي حالياً، مفيش منتجات للعرض.");
            return;
        }
        productTree.inorder();
    }

    public void browseProductsDescending() {
        System.out.println("\n--- تصفح المنتجات (من الأغلى للأرخص) ---");
        if (productTree == null || productTree.isEmpty()) {
            System.out.println("المتجر فاضي حالياً، مفيش منتجات للعرض.");
            return;
        }
        productTree.reverseInorder();
    }

    // =========================================================================
    // 2. البحث والفلترة (Search & Filter) + تحديث سجل المشاهدة (Recently Viewed)
    // =========================================================================

    /**
     * البحث عن منتج معين باستخدام الـ productId في الـ Hash Table.
     * لو البحث نجح، بنضيف الـ productId في الـ RecentlyViewedStack.
     */
    public product searchProductById(int productId) {
        System.out.println("\n--- البحث عن منتج برقم ID: " + productId + " ---");

        product foundProduct = hashTable.search(productId);

        if (foundProduct == null) {
            System.out.println("للأسف مفيش منتج بالرقم ده (" + productId + ") في المتجر.");
            return null;
        }

        System.out.println("تم العثور على المنتج:");
        System.out.println(foundProduct.return_all());

        if (recentStack != null) {
            recentStack.push(productId);
        }

        return foundProduct;
    }

    public void searchByExactPrice(double targetPrice) {
        System.out.println("\n--- البحث عن منتجات بسعر: " + targetPrice + " ---");

        if (targetPrice <= 0) {
            System.out.println("السعر لازم يكون رقم موجب أكبر من الصفر.");
            return;
        }

        if (productTree == null || productTree.isEmpty()) {
            System.out.println("المتجر فاضي حالياً.");
            return;
        }

        productTree.searchPrice(targetPrice);
    }

    public void searchByPriceRange(double minPrice, double maxPrice) {
        System.out.println("\n--- البحث عن منتجات في مدى سعري من " + minPrice + " إلى " + maxPrice + " ---");

        if (minPrice < 0 || maxPrice < 0) {
            System.out.println("الأسعار مينفعش تكون بالسالب.");
            return;
        }
        if (minPrice > maxPrice) {
            System.out.println("الحد الأدنى للسعر (" + minPrice + ") أكبر من الحد الأقصى (" + maxPrice + ").");
            return;
        }
        if (productTree == null || productTree.isEmpty()) {
            System.out.println("المتجر فاضي حالياً.");
            return;
        }

        productTree.searchRange(minPrice, maxPrice);
    }

    // =========================================================================
    // 3. نظام الترشيحات (Recommendation System) - مرتبط بكلاس ملك مباشرة
    // =========================================================================

    public void recommendClosestToBudget() {
        if (recommendationSystem == null) {
            System.out.println("نظام الترشيحات غير متاح.");
            return;
        }
        recommendationSystem.findClosestToBudget();
    }

    public void recommendTopKCheapest() {
        if (recommendationSystem == null) {
            System.out.println("نظام الترشيحات غير متاح.");
            return;
        }
        recommendationSystem.topKCheapest();
    }

    public void recommendTopKExpensive() {
        if (recommendationSystem == null) {
            System.out.println("نظام الترشيحات غير متاح.");
            return;
        }
        recommendationSystem.topKExpensive();
    }

    // =========================================================================
    // 4. إدارة عربة التسوق (Shopping Cart Management) - متوافقة مع كلاس حبيبة
    // =========================================================================

    public boolean addToCart(int productId, int quantity) {
        System.out.println("\n--- محاولة إضافة المنتج (" + productId + ") بكمية (" + quantity + ") للعربة ---");

        if (quantity <= 0) {
            System.out.println("فشلت الإضافة: الكمية لازم تكون رقم صحيح أكبر من الصفر.");
            return false;
        }

        product p = hashTable.search(productId);
        if (p == null) {
            System.out.println("فشلت الإضافة: المنتج غير موجود في المتجر.");
            return false;
        }

        if (p.getStock() == 0) {
            System.out.println("فشلت الإضافة: المنتج (" + p.getName() + ") خلصان من المخزن حالياً.");
            return false;
        }

        int existingQtyInCart = cart.getQuantity(productId);
        if (existingQtyInCart + quantity > p.getStock()) {
            System.out.println("فشلت الإضافة: المخزون المتاح من (" + p.getName() + ") هو " + p.getStock()
                    + " فقط، وإنت معاك في العربة " + existingQtyInCart + ".");
            return false;
        }

        // دالة addItem عند حبيبة بتاخد (productId, quantity, availableStock)
        boolean added = cart.addItem(productId, quantity, p.getStock());
        if (added) {
            System.out.println("تمت إضافة " + quantity + " من (" + p.getName() + ") للعربة بنجاح.");
        }
        return added;
    }

    public boolean removeFromCart(int productId) {
        System.out.println("\n--- حذف المنتج (" + productId + ") من العربة ---");

        boolean removed = cart.removeItem(productId);
        if (removed) {
            System.out.println("تم حذف المنتج من العربة بنجاح.");
        } else {
            System.out.println("المنتج ده مش موجود في العربة أصلاً.");
        }
        return removed;
    }

    /**
     * عرض محتويات عربة التسوق بالمرور على اللينكد ليست باستخدام getHead() الموجودة في ShoppingCart
     * وجلب اسم وسعر كل منتج من الـ Hash Table.
     */
    public void viewCart() {
        System.out.println("\n--- محتويات عربة التسوق ---");
        if (cart == null || cart.isEmpty()) {
            System.out.println("عربة التسوق فارغة حالياً.");
            return;
        }

        CartNode curr = cart.getHead();
        double totalCartValue = 0;

        while (curr != null) {
            int id = curr.item.getProductId();
            int qty = curr.item.getQuantity();
            product p = hashTable.search(id);

            if (p != null) {
                double subTotal = p.getPrice() * qty;
                totalCartValue += subTotal;
                System.out.println("ID: " + id + " | " + p.getName()
                        + " | السعر: " + p.getPrice()
                        + " | الكمية: " + qty
                        + " | الإجمالي الفرعي: " + subTotal);
            }
            curr = curr.next;
        }
        System.out.println("------------------------------------------");
        System.out.println("إجمالي قيمة العربة: " + totalCartValue + " جنيه");
    }

    // =========================================================================
    // 5. إتمام الطلب (Checkout) - All-or-Nothing
    // =========================================================================

    public boolean checkout() {
        System.out.println("\n================ بدء إجراءات إتمام الطلب (Checkout) ================");

        if (cart == null || cart.isEmpty()) {
            System.out.println("فشل الـ Checkout: عربة التسوق فاضية، ضيف منتجات الأول.");
            return false;
        }

        if (orderQueue == null || orderQueue.isFull()) {
            System.out.println("فشل الـ Checkout: طابور الطلبات المعلقة ممتلئ حالياً (الحد الأقصى 5 طلبات).");
            return false;
        }

        int itemsCount = cart.size();

        int[] itemIds = new int[itemsCount];
        String[] itemNames = new String[itemsCount];
        int[] itemQuantities = new int[itemsCount];
        double[] itemPrices = new double[itemsCount];
        product[] validatedProducts = new product[itemsCount];

        // المرحلة الأولى: التحقق الكامل من كل عقدة في اللينكد ليست قبل أي خصم
        CartNode curr = cart.getHead();
        int i = 0;
        while (curr != null && i < itemsCount) {
            int prodId = curr.item.getProductId();
            int requestedQty = curr.item.getQuantity();

            product p = hashTable.search(prodId);

            if (p == null) {
                System.out.println("فشل الـ Checkout: المنتج رقم (" + prodId + ") لم يعد متاحاً في المتجر.");
                return false;
            }

            if (requestedQty <= 0 || requestedQty > p.getStock()) {
                System.out.println("فشل الـ Checkout: الكمية المطلوبة من (" + p.getName() + ") هي " + requestedQty
                        + "، لكن المتاح في المخزن حالياً " + p.getStock() + " فقط.");
                return false;
            }

            validatedProducts[i] = p;
            itemIds[i] = prodId;
            itemNames[i] = p.getName();
            itemQuantities[i] = requestedQty;
            itemPrices[i] = p.getPrice();

            curr = curr.next;
            i++;
        }

        // المرحلة الثانية: التنفيذ الفعلي (خصم المخزون + إنشاء Order + إضافته للـ CircularQueue + تفريغ العربة)
        for (int j = 0; j < itemsCount; j++) {
            product p = validatedProducts[j];
            p.setStock(p.getStock() - itemQuantities[j]);
        }

        Order newOrder = new Order(itemIds, itemNames, itemQuantities, itemPrices, itemsCount);
        orderQueue.enqueue(newOrder);

        cart.clear();
        completedCheckoutsCount++;

        System.out.println("تم إتمام الطلب بنجاح! رقم طلبك هو: #" + newOrder.getOrderId());
        System.out.println("تم حجز المنتجات من المخزن وإرسال الطلب لقائمة انتظار الإدارة.");
        System.out.println("===================================================================");
        return true;
    }

    // =========================================================================
    // 6. عرض سجل المشاهدة الأخير (Recently Viewed History)
    // =========================================================================

    public void viewRecentlyViewed() {
        System.out.println("\n--- المنتجات التي تم تصفحها مؤخراً ---");
        if (recentStack == null) {
            System.out.println("سجل المشاهدة غير متاح.");
            return;
        }
        recentStack.display(hashTable);
    }

    // =========================================================================
    // 7. دوال إلزامية في قواعد البناء لكل Module: count() / size() / display()
    // =========================================================================

    public int count() {
        return (cart != null) ? cart.size() : 0;
    }

    public int size() {
        return count();
    }

    public void display() {
        System.out.println("================ ملخص جلسة العميل (Customer Dashboard) ================");
        System.out.println("إجمالي المنتجات المتاحة في المتجر: " + ((hashTable != null) ? hashTable.size() : 0));
        System.out.println("عدد الأصناف الموجودة في العربة حالياً: " + count());
        System.out.println("عدد الطلبات اللي تم إرسالها بنجاح: " + completedCheckoutsCount);
        System.out.println("سجل المشاهدات الأخيرة مسجل به: " + ((recentStack != null) ? recentStack.size() : 0) + " عنصر");
        System.out.println("=======================================================================");
    }
    public void menu(Scanner sc) {
    int ch = -1;
    while (ch != 0) {
        System.out.println("\n================ قائمة العميل (Customer Menu) ================");
        System.out.println("1. تصفح المنتجات تصاعدياً (من الأرخص للأغلى)");
        System.out.println("2. تصفح المنتجات تنازلياً (من الأغلى للأرخص)");
        System.out.println("3. البحث عن منتج برقم ID");
        System.out.println("4. البحث عن منتجات بسعر محدد بالظبط");
        System.out.println("5. فلترة المنتجات في مدى سعري (Min - Max)");
        System.out.println("6. ترشيح أقرب منتج لميزانيتك (Closest to Budget)");
        System.out.println("7. عرض أرخص K منتجات (Top K Cheapest)");
        System.out.println("8. عرض أغلى K منتجات (Top K Expensive)");
        System.out.println("9. إضافة منتج لعربة التسوق (Add to Cart)");
        System.out.println("10. حذف منتج من عربة التسوق (Remove from Cart)");
        System.out.println("11. عرض عربة التسوق (View Cart)");
        System.out.println("12. إتمام الشراء (Checkout)");
        System.out.println("13. عرض المنتجات المشاهدة مؤخراً (Recently Viewed)");
        System.out.println("14. عرض ملخص العميل (Customer Dashboard)");
        System.out.println("0. رجوع للقائمة الرئيسية");
        System.out.print("اختر رقم العملية: ");

        if (!sc.hasNextInt()) {
            sc.next();
            System.out.println("دخل رقم صحيح.");
            continue;
        }
        ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1: browseProductsAscending(); break;
            case 2: browseProductsDescending(); break;
            case 3:
                System.out.print("أدخل ID المنتج: ");
                searchProductById(sc.nextInt());
                sc.nextLine();
                break;
            case 4:
                System.out.print("أدخل السعر المطلوب: ");
                searchByExactPrice(sc.nextDouble());
                sc.nextLine();
                break;
            case 5:
                System.out.print("أقل سعر (Min): ");
                double min = sc.nextDouble();
                System.out.print("أعلى سعر (Max): ");
                double max = sc.nextDouble();
                sc.nextLine();
                searchByPriceRange(min, max);
                break;
            case 6: recommendClosestToBudget(); break;
            case 7: recommendTopKCheapest(); break;
            case 8: recommendTopKExpensive(); break;
            case 9:
                System.out.print("رقم المنتج (ID): ");
                int id = sc.nextInt();
                System.out.print("الكمية: ");
                int qty = sc.nextInt();
                sc.nextLine();
                addToCart(id, qty);
                break;
            case 10:
                System.out.print("رقم المنتج (ID) للحذف: ");
                removeFromCart(sc.nextInt());
                sc.nextLine();
                break;
            case 11: viewCart(); break;
            case 12: checkout(); break;
            case 13: viewRecentlyViewed(); break;
            case 14: display(); break;
            case 0: break;
            default: System.out.println("اختيار غير صحيح.");
        }
    }
}
}