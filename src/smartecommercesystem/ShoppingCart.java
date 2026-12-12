package smartecommercesystem;
// الكلاس الاساسي 
public class ShoppingCart {
    private CartNode head; // اول cart
    private CartNode tail; // اخر cart
    private int size; // عدد ال products المختلفة في ال cart
    // constructor
    public ShoppingCart() {
        head = null;
        tail = null;
        size = 0;
    }
    // لو المنتج موجود  بتزود الكمية لو لا بضيف node  جديدة
    //  بتحقق ان نفس المنتج بنزود الكمية والتاكد من ال stock  
    public boolean addItem(int productId, int quantity, int availableStock) {
        if (quantity <= 0) return false; // الكمية لازم تكون رقم موجب
         //   check  لو ال product ده موجود في ال cart  ولا لا
        CartNode existing = findNode(productId);
        // حساب الكمية كلها بعد الاضافة 
        int newTotal = quantity + (existing == null ? 0 : existing.item.getQuantity());
         // لو الكمية كلها اكبر من الstock  نرفض
        if (newTotal > availableStock) return false;
         //  لو ال product  موجود
        if (existing != null) {
            existing.item.setQuantity(newTotal);  // نفس ال product  هنزود الكمية 
        } else { //  product جديد  هنعمل node  جديدة
            CartNode node = new CartNode(new CartItem(productId, quantity));
            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
            size++;
        }
        return true;
    }

    // لو ال product  موجود بتحذفه كله من ال  cart  وترجع true
    public boolean removeItem(int productId) {
        CartNode prev = null; // node  ما قبل الحالي علشان محتاجين نقطع الربط بينهم
        CartNode curr = head; 
        //بنمشي على node node  لغاية ما نلاقي ال product  او نخلص ال list
        while (curr != null && curr.item.getProductId() != productId) {
            prev = curr;
            curr = curr.next;
        }
        if (curr == null) return false;// ملاقيناش ال product 

        if (prev == null) head = curr.next; // لو ال prev  ب  null يبقى ال product هو اول node ف ال head  ينتقل للتاني
        else prev.next = curr.next; // نخلي الي قبله يشاور على الي بعده

        if (curr == tail) tail = prev; //  لو الي اتحذف اخر node  يبقى لازم نرجع للي قبله
        size--;
        return true;
    }

    //  بنقص كمية من المنتج الي موجودة في ال cart  
    public boolean removeQuantity(int productId, int quantity) {
          if (quantity <= 0) return false;
        // بندور عى المنتج
        CartNode node = findNode(productId);
          if (node == null) return false; // مش موجود في ال cart
        // حساب  الكمية الي هتفضل بعد ما شلنا ال products
        int left = node.item.getQuantity() - quantity;

          if (left <= 0) return removeItem(productId);
        node.item.setQuantity(left);
        return true;
    }

    // check  ال product  موجود في ال cart  ولا لا
    public boolean contains(int productId) {
        return findNode(productId) != null;
    }

    // بترجع كمية ال product  ولو مش موجود ترجع 0
    public int getQuantity(int productId) {
        CartNode node = findNode(productId);
        return node == null ? 0 : node.item.getQuantity();
    }

    //  بتفضي العربية كلها
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
    // check  الcart  فاضية ولا لا
    public boolean isEmpty() { return size == 0; }
    //   عدد ال products المختلفة
    public int size() { return size; }

    // بترجع اول node
    public CartNode getHead() { return head; }
    //  تطلع كل الي موجود في ال cart  رقمه وكميته
    public void display() {
        if (head == null) { // في حالة انها فاضية
            System.out.println("Cart is empty.");
            return;
        }
    System.out.println(" Shopping Cart (" + size + " items)");
          CartNode curr = head;
        while (curr != null) {
            System.out.println("Product ID: " + curr.item.getProductId()
                    + " | Quantity: " + curr.item.getQuantity());
            curr = curr.next;
        }
    }

    // ميثود بتدور على ال product وترجع مكانه فين لو مش موجود ترجع null
    private CartNode findNode(int productId) {
        CartNode curr = head;
        while (curr != null) {
            if (curr.item.getProductId() == productId) return curr;
            curr = curr.next;
        }
        return null;
    }
}
