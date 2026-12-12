package smartecommercesystem;
// بيانات الproduct  الي جوا ال cart  (productId + quantity)
// بتقولنا حاطين انهي product  وكام قطعة منه
// الاسم والسعر بتاعه بنجيبه من ال HT
public class CartItem {
    private int productId; // رقم الproduct 
    private int quantity; // عدد القطع بتاعة ال product
     // constructor
    public CartItem(int productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }
     //بترجع رقم ال product
    public int getProductId() { 
        return productId;
     } //بترجع الكمية
    public int getQuantity()  {
         return quantity; 
        } // في حالة تغير الكمية ال item (زيادة او نقصان)
    public void setQuantity(int quantity) {
         this.quantity = quantity;
         }
}
