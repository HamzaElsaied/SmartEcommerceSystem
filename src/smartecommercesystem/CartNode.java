package smartecommercesystem;


public class CartNode {
    CartItem item; // الداتا الي جوا ال node  
    CartNode next; //  refrence لل node الي بعده
    // constructor
    public CartNode(CartItem item) {
        this.item = item; // هيساوي الي هيضافله 
        this.next = null;
    }
}
