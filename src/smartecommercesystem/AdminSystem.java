/**
 *
 * @author Anss
 */

package smartecommercesystem;
import java.util.Scanner;
/**
 * كلاس AdminSystem (نظام الإدارة):
 * ده الكلاس المسؤول عن كل صلاحيات موظف/مدير المتجر (Admin):
 * - إضافة منتجات جديدة وتوليد ID تلقائي ليها.
 * - حذف المنتجات بعد التأكد إنها مش محجوزة في عربة عميل أو طلب معلق.
 * - تعديل الأسعار (مع إعادة ترتيب الشجرة) وتعديل المخزون.
 * - عرض شجرة المنتجات وإحصائياتها، وتنفيذ الطلبات المعلقة، وعرض لوحة التحكم (Dashboard).
 */
public class AdminSystem {

    // مراجع (References) لهياكل البيانات المشتركة في المتجر
    // نفس النسخ اللي شغال عليها الـ CustomerSystem عشان أي تعديل هنا يسمّع هناك فوراً
    private BST productTree;
    private ProductHashTable hashTable;
    private ShoppingCart cart;
    private CircularQueue orderQueue;

    // عداد توليد أرقام المنتجات التلقائية:
    // قواعد المتجر بتقول إن أول منتج بياخد 1001، وكل منتج جديد بيزيد 1،
    // والرقم اللي بيطلع مش بيرجع يتكرر تاني أبداً حتى لو المنتج اتحذف.
    private int nextProductId;

    /**
     * الـ Constructor:
     * بيستقبل الهياكل الأساسية للمتجر ويبدأ عداد الـ IDs من 1001.
     */
    public AdminSystem(BST productTree,
                       ProductHashTable hashTable,
                       ShoppingCart cart,
                       CircularQueue orderQueue) {
        this.productTree = productTree;
        this.hashTable = hashTable;
        this.cart = cart;
        this.orderQueue = orderQueue;
        this.nextProductId = 1001;
    }

    // =========================================================================
    // 1. إضافة منتج جديد (Add Product)
    // =========================================================================

    /**
     * إضافة منتج جديد للمتجر:
     * - بيتأكد إن الاسم والفئة مش فاضيين، وإن السعر موجب، وإن المخزون مش بالسالب.
     * - بيدي للمنتج ID تلقائي يبدأ من 1001 ويزود العداد 1.
     * - بيضيف "نفس كائن المنتج" في الـ BST وفي الـ Hash Table مع بعض عشان يفضلوا متزامنين.
     */
    public product addProduct(String name, String category, double price, int stock) {
        System.out.println("\n--- إضافة منتج جديد ---");

        // 1. التحقق من صحة البيانات المدخلة (Validation)
        if (name == null || name.trim().isEmpty()) {
            System.out.println("فشلت الإضافة: اسم المنتج مينفعش يكون فاضي.");
            return null;
        }
        if (category == null || category.trim().isEmpty()) {
            System.out.println("فشلت الإضافة: فئة المنتج (Category) مينفعش تكون فاضية.");
            return null;
        }
        if (price <= 0) {
            System.out.println("فشلت الإضافة: السعر لازم يكون رقم موجب أكبر من الصفر.");
            return null;
        }
        if (stock < 0) {
            System.out.println("فشلت الإضافة: المخزون ممكن يكون صفر، لكن مينفعش يكون بالسالب.");
            return null;
        }

        // 2. توليد الـ productId التلقائي وزيادة العداد للمنتج اللي بعده
        int assignedId = nextProductId;
        nextProductId++;

        // 3. إنشاء كائن المنتج الجديد
        product newProduct = new product(assignedId, name.trim(), category.trim(), price, stock);

        // 4. إدراج نفس الكائن في الـ Hash Table والـ BST
        // مهم جداً إن الاتنين يشاوروا على نفس الـ Reference في الميموري
        hashTable.insert(newProduct);
        productTree.insert(newProduct);

        System.out.println("تمت إضافة المنتج بنجاح! الرقم التعريفي (ID): " + assignedId);
        System.out.println(newProduct.return_all());
        return newProduct;
    }

    // =========================================================================
    // 2. حذف منتج (Remove Product)
    // =========================================================================

    /**
     * حذف منتج من المتجر باستخدام الـ productId:
     * قواعد المشروع بتمنع حذف أي منتج لو:
     * 1. المنتج موجود حالياً جوه عربة التسوق النشطة بتاعة العميل (Cart).
     * 2. المنتج موجود جوه أي طلب معلق لسه متنفذش في طابور الطلبات (Pending Orders).
     *
     * لو الشرطين دول تمام، بنحذفه من الـ BST ومن الـ Hash Table مع بعض.
     * (ملحوظة: مش بنحتاج نحذفه من RecentlyViewedStack لأن كلاس  بيتجاهل
     * أي ID محذوف أوتوماتيك لما بيدور عليه في الـ Hash Table وقت العرض).
     */
    public boolean removeProduct(int productId) {
        System.out.println("\n--- محاولة حذف المنتج رقم: " + productId + " ---");

        // 1. نتأكد الأول إن المنتج موجود أصلاً في المتجر عن طريق الـ Hash Table
        product target = hashTable.search(productId);
        if (target == null) {
            System.out.println("فشل الحذف: مفيش منتج بالرقم (" + productId + ") في المتجر.");
            return false;
        }

        // 2. نتأكد إن المنتج مش موجود في عربة التسوق الحالية (باستخدام دالة contains في ShoppingCart)
        if (cart != null && cart.contains(productId)) {
            System.out.println("فشل الحذف: المنتج (" + target.getName() + ") موجود حالياً في عربة تسوق العميل.");
            return false;
        }

        // 3. نتأكد إن المنتج مش موجود في أي طلب معلق جوه الـ CircularQueue
        if (orderQueue != null && orderQueue.containsProduct(productId)) {
            System.out.println("فشل الحذف: المنتج (" + target.getName() + ") موجود في طلب معلق لم يتم تنفيذه بعد.");
            return false;
        }

        // 4. طالما مفيش أي تعارض، نحذفه من الشجرة (BST) ومن جدول الهاش (Hash Table)
        productTree.delete(target);
        hashTable.delete(productId);

        System.out.println("تم حذف المنتج (" + target.getName() + ") من النظام بنجاح.");
        return true;
    }

    // =========================================================================
    // 3. تعديل السعر والمخزون (Update Price & Stock)
    // =========================================================================

    /**
     * تعديل سعر منتج معين:
     * شجرة الـ BST مترتبة بناءً على السعر (price). فلو غيرنا السعر بـ setPrice() بس،
     * مكان النود في الشجرة هيفضل زي ما هو وده هيبوظ ترتيب الشجرة والبحث فيها!
     * عشان كده بنحذفه من الشجرة الأول، نعدل السعر، وبعدين نرجّع نضيفه تاني.
     */
    public boolean updateProductPrice(int productId, double newPrice) {
        System.out.println("\n--- تعديل سعر المنتج رقم: " + productId + " ---");

        if (newPrice <= 0) {
            System.out.println("فشل التعديل: السعر الجديد لازم يكون رقم موجب أكبر من الصفر.");
            return false;
        }

        product target = hashTable.search(productId);
        if (target == null) {
            System.out.println("فشل التعديل: المنتج غير موجود.");
            return false;
        }

        double oldPrice = target.getPrice();
        if (oldPrice == newPrice) {
            System.out.println("السعر الجديد هو نفس السعر الحالي (" + newPrice + ")، مفيش تغيير.");
            return true;
        }

        // الخطوة 1: شيل النود من مكانها القديم في الشجرة
        productTree.delete(target);

        // الخطوة 2: حدّث السعر جوه الكائن نفسه
        target.setPrice(newPrice);

        // الخطوة 3: دخل النود الشجرة من جديد بالمفتاح (السعر) الجديد
        productTree.insert(target);

        System.out.println("تم تحديث سعر (" + target.getName() + ") من " + oldPrice + " إلى " + newPrice + " بنجاح.");
        return true;
    }

    /**
     * تعديل كمية المخزون (Stock) لمنتج معين:
     * - بنرفض أي قيمة أقل من الصفر.
     * - مش بنحتاج نشيل المنتج ونحطه في الـ BST لأن ترتيب الشجرة معتمد على السعر والـ ID مش المخزون.
     */
    public boolean updateProductStock(int productId, int newStock) {
        System.out.println("\n--- تعديل مخزون المنتج رقم: " + productId + " ---");

        if (newStock < 0) {
            System.out.println("فشل التعديل: مرفوض نزول المخزون تحت الصفر.");
            return false;
        }

        product target = hashTable.search(productId);
        if (target == null) {
            System.out.println("فشل التعديل: المنتج غير موجود.");
            return false;
        }

        int oldStock = target.getStock();
        target.setStock(newStock);

        System.out.println("تم تحديث مخزون (" + target.getName() + ") من " + oldStock + " إلى " + newStock + " بنجاح.");
        return true;
    }

    // =========================================================================
    // 4. عرض الشجرة وإحصائياتها (Tree Structure & Statistics)
    // =========================================================================

    public void viewTreeAndStatistics() {
        System.out.println("\n================ هيكل وإحصائيات شجرة المنتجات (BST) ================");

        if (productTree == null || productTree.isEmpty()) {
            System.out.println("الشجرة فارغة حالياً (Height = 0, Size = 0, Leaves = 0).");
            System.out.println("=====================================================================");
            return;
        }

        productTree.display();

        System.out.println("\n--- إحصائيات الشجرة ---");
        System.out.println("إجمالي عدد المنتجات (Size): " + productTree.size());
        System.out.println("ارتفاع الشجرة (Height in Levels): " + productTree.height());
        System.out.println("عدد العقد الطرفية / الأوراق (Leaves): " + productTree.countLeaves());
        System.out.println("--- Preorder ---");
        productTree.preorder();
        System.out.println("--- Postorder ---");
        productTree.postorder();

        product minProd = productTree.findMin();
        product maxProd = productTree.findMax();

        if (minProd != null) {
            System.out.println("أرخص منتج في المتجر: " + minProd.getName() + " (السعر: " + minProd.getPrice() + " | ID: " + minProd.getProductId() + ")");
        }
        if (maxProd != null) {
            System.out.println("أغلى منتج في المتجر: " + maxProd.getName() + " (السعر: " + maxProd.getPrice() + " | ID: " + maxProd.getProductId() + ")");
        }
        System.out.println("=====================================================================");
    }

    // =========================================================================
    // 5. إدارة وتنفيذ الطلبات المعلقة (Pending Orders Management)
    // =========================================================================

    public void viewPendingOrders() {
        System.out.println("\n--- قائمة الطلبات المعلقة (Pending Orders) ---");
        if (orderQueue == null || orderQueue.isEmpty()) {
            System.out.println("مفيش أي طلبات معلقة في الانتظار حالياً.");
            return;
        }
        orderQueue.display();
    }

    /**
     * معالجة وتنفيذ أقدم طلب معلق بنظام FIFO:
     * بنسحب الطلب بدالة dequeue() من كلاس إياد ونطبع الفاتورة بالأسعار الأصلية وقت الطلب،
     * وممنوع نخصم من المخزون هنا لأن المخزون اتخصم مرة واحدة وقت الـ Checkout.
     */
    public boolean processNextOrder() {
        System.out.println("\n--- تنفيذ الطلب المعلق التالي (FIFO) ---");

        if (orderQueue == null || orderQueue.isEmpty()) {
            System.out.println("مفيش طلبات معلقة لتنفيذها حالياً.");
            return false;
        }

        Order nextOrder = orderQueue.dequeue();
        if (nextOrder != null) {
            nextOrder.printReceipt();
        }
        return true;
    }

    // =========================================================================
    // 6. لوحة تحكم الإدارة (Admin Dashboard) + دوال count() / size() / display()
    // =========================================================================

    public void viewDashboard() {
        System.out.println("\n==================== لوحة تحكم المتجر (Admin Dashboard) ====================");
        System.out.println("إجمالي المنتجات المسجلة في المتجر: " + count());
        System.out.println("الرقم التعريفي القادم (Next Product ID): " + nextProductId);

        if (productTree != null && !productTree.isEmpty()) {
            System.out.println("ارتفاع شجرة المنتجات (BST Height): " + productTree.height() + " مستويات");
            System.out.println("عدد الأوراق في الشجرة (Leaf Nodes): " + productTree.countLeaves());
        } else {
            System.out.println("شجرة المنتجات فارغة حالياً.");
        }

        int pendingCount = (orderQueue != null) ? orderQueue.count() : 0;
        System.out.println("عدد الطلبات المعلقة في الطابور: " + pendingCount + " من أصل 5 (المتاح: " + (5 - pendingCount) + ")");

        int cartItemsCount = (cart != null) ? cart.size() : 0;
        System.out.println("عدد الأصناف الموجودة حالياً في عربة العميل: " + cartItemsCount);
        System.out.println("============================================================================");
    }

    public int count() {
        return (hashTable != null) ? hashTable.size() : 0;
    }

    public int size() {
        return count();
    }

    public void display() {
        viewDashboard();
    }
    public void menu(Scanner sc) {
    int ch = -1;
    while (ch != 0) {
        System.out.println("\n================ قائمة الإدارة (Admin Menu) ================");
        System.out.println("1. إضافة منتج جديد (Add Product)");
        System.out.println("2. حذف منتج (Remove Product)");
        System.out.println("3. تعديل سعر منتج (Update Price)");
        System.out.println("4. تعديل مخزون منتج (Update Stock)");
        System.out.println("5. عرض شجرة المنتجات وإحصائياتها (View BST & Stats)");
        System.out.println("6. عرض جدول الهاش (View Hash Table)");
        System.out.println("7. عرض الطلبات المعلقة (View Pending Orders)");
        System.out.println("8. تنفيذ الطلب المعلق التالي (Process Next Order - FIFO)");
        System.out.println("9. عرض لوحة تحكم الإدارة (Admin Dashboard)");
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
            case 1:
                System.out.print("اسم المنتج: ");
                String name = sc.nextLine();
                System.out.print("الفئة (Category): ");
                String cat = sc.nextLine();
                System.out.print("السعر: ");
                double price = sc.nextDouble();
                System.out.print("المخزون: ");
                int stock = sc.nextInt();
                sc.nextLine();
                addProduct(name, cat, price, stock);
                break;
            case 2:
                System.out.print("أدخل ID المنتج: ");
                removeProduct(sc.nextInt());
                sc.nextLine();
                break;
            case 3:
                System.out.print("أدخل ID المنتج: ");
                int pId = sc.nextInt();
                System.out.print("السعر الجديد: ");
                double newP = sc.nextDouble();
                sc.nextLine();
                updateProductPrice(pId, newP);
                break;
            case 4:
                System.out.print("أدخل ID المنتج: ");
                int sId = sc.nextInt();
                System.out.print("المخزون الجديد: ");
                int newS = sc.nextInt();
                sc.nextLine();
                updateProductStock(sId, newS);
                break;
            case 5: viewTreeAndStatistics(); break;
            case 6: hashTable.display(); break;
            case 7: viewPendingOrders(); break;
            case 8: processNextOrder(); break;
            case 9: viewDashboard(); break;
            case 0: break;
            default: System.out.println("اختيار غير صحيح.");
        }
    }
}
}