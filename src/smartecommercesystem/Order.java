/**
 * @author Eyad Osama & Anss
 */
package smartecommercesystem;

/**
 * كلاس Order (الطلب):
 * يمثل طلب شراء واحد تم تأكيده من العميل وقت الـ Checkout.
 * بيحفظ نسخة ثابتة (Snapshot) من بيانات المنتجات وقت الشراء (الأسماء، الكميات، والأسعار)
 * عشان لو الـ Admin غيّر سعر منتج بعدين، الفاتورة تفضل محتفظة بالسعر الأصلي اللي العميل اشترى بيه.
 */
public class Order {

    // عداد ثابت (Static) لتوليد أرقام الطلبات تلقائياً بداية من 5001
    // static معناها إن العداد ده مشترك بين كل الطلبات وبيزيد بـ 1 ومستحيل رقم يتكرر حتى لو الطلب اتنفذ واتمسح
    private static int nextOrderId = 5001;

    private int orderId;            // رقم الطلب الفريد (5001, 5002, ...)
    private int[] productIds;       // أرقام المنتجات في الطلب (بنحتاجها عشان نمنع الـ Admin يحذف منتج لسه في طلب معلق)
    private String[] itemNames;     // أسماء المنتجات وقت الطلب
    private int[] quantities;       // الكميات المطلوبة من كل منتج
    private double[] prices;        // أسعار المنتجات وقت الطلب (الأسعار الأصلية)
    private int itemsCount;         // عدد الأصناف المختلفة جوه الطلب ده
    private double totalAmount;     // إجمالي تكلفة الطلب بالكامل

    /**
     * الـ Constructor:
     * بيستقبل مصفوفات بيانات العربة وقت الـ Checkout، وبيدي للطلب رقم جديد أوتوماتيك،
     * وبيحسب الإجمالي الكلي للطلب.
     */
    public Order(int[] productIds, String[] itemNames, int[] quantities, double[] prices, int itemsCount) {
        this.orderId = nextOrderId;
        nextOrderId++; // بنزود العداد عشان الطلب الجاي ياخد الرقم اللي بعده

        this.productIds = productIds;
        this.itemNames = itemNames;
        this.quantities = quantities;
        this.prices = prices;
        this.itemsCount = itemsCount;

        // حساب إجمالي الفاتورة (السعر × الكمية لكل صنف)
        this.totalAmount = 0;
        for (int i = 0; i < itemsCount; i++) {
            this.totalAmount += (prices[i] * quantities[i]);
        }
    }

    public int getOrderId() {
        return orderId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    /**
     * دالة بتتأكد هل الطلب المعلق ده جواه منتج معين بالـ ID بتاعه ولا لأ.
     * (مهمة جداً للـ AdminSystem عشان يرفض حذف أي منتج لسه في طلب متنفذش).
     */
    public boolean containsProduct(int targetProductId) {
        for (int i = 0; i < itemsCount; i++) {
            if (productIds[i] == targetProductId) {
                return true;
            }
        }
        return false;
    }

    /**
     * طباعة فاتورة الطلب كاملة (Receipt) بالأسعار الأصلية وقت الشراء.
     * بتتنادى لما الـ Admin ينفذ الطلب ويخرجه من الطابور.
     */
    public void printReceipt() {
        System.out.println("==================== فاتورة الطلب (ORDER RECEIPT) ====================");
        System.out.println("رقم الطلب (Order ID): #" + orderId);
        System.out.println("---------------------------------------------------------------------");
        for (int i = 0; i < itemsCount; i++) {
            double subTotal = prices[i] * quantities[i];
            System.out.println((i + 1) + ". " + itemNames[i]
                    + " | الكمية: " + quantities[i]
                    + " | سعر القطعة: " + prices[i]
                    + " | الإجمالي: " + subTotal);
        }
        System.out.println("---------------------------------------------------------------------");
        System.out.println("الإجمالي الكلي المطلوب دفعه: " + totalAmount + " جنيه");
        System.out.println("=====================================================================");
    }

    /**
     * تمثيل مختصر للطلب لما يتعرض جوه قائمة الطلبات المعلقة (Pending Orders).
     */
    @Override
    public String toString() {
        return "Order #" + orderId + " | عدد الأصناف: " + itemsCount + " | الإجمالي: " + totalAmount;
    }
}
