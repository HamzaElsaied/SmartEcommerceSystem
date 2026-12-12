
package smartecommercesystem;

public class CircularQueue {

    private Order[] queue; //    arrayعرفنا 
    private int front;
    private int rear;
    private int size; //  عشان نعرف موجود كام حاجه

    private static final int CAPACITY = 5; /*
     * CAPACITY: هو السعة القصوى للطابور، يعني أكبر عدد من الطلبات
     * ممكن تكون مستنية في نفس الوقت. قيمته 5.
    
     * final: القيمة ثابتة ومش هتتغير بعد ما تتحدد، عشان الرقم
     * ميتعدلش أثناء تشغيل البرنامج.
    
     * static: المتغير تابع للكلاس نفسه مش لكل object، يعني كل
     * الطوابير بتشارك نفس القيمة 5 ومش بتتكرر في كل object.
     */
 
    public CircularQueue() {
        queue = new Order[CAPACITY]; // عملناه اخره 
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean isEmpty() { // ميثود نتاكد انه فاضي
        return size == 0;
    }

    public boolean isFull() {  // ميثود نتاكد انه مليان
        return size == CAPACITY;
    }

    public int count() { // بيرجع عدد الطلبات الموجوده حاليا
        return size;
    }
    
    public void enqueue(Order order) { 
        if (isFull()) {
            System.out.println("Queue is Full!");
            return;
        }

        rear = (rear + 1) % CAPACITY;
        queue[rear] = order;
        size++;
    }
    
    /*
    enqueue : ميثود عشان نضيف الطلبات في الطابور
    order : ده الطلب الي بنستلمه جاهز و نحطه في الطابور
     
    1- بنتاكد انه مش مليان
    
    2- لو لسه فيه مكان  بيحسب   rear 
     مثلا لو index rear =4  
    فكده هو في الاخر  و ممكن يكون فيه اماكن فاضيه في اول الطابور
    فبنحسبه ب
    (rear+1)=(4+1)=5
    5%5=0
    يعني  rear بقي ب 0
    عشان يرجع في الاول و يضيف الطلب 
    
    3- بنزود   size عشان نزيد الطلبات مع كل اضافه
  
    */
    
    
    
    
    
    

    public Order dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!");
            return null;
        }

        Order order = queue[front];
        queue[front] = null;

        front = (front + 1) % CAPACITY;
        size--;

        return order;
    }
    
    /*
    
    dequeue: عشان نحذف اي طلب
    
    1- بنتاكد انه مش فاضي
    2- بنحذف الي index = front 
    عشان لو index اول طلب
    
   خزينا قيمه  الطلب  في Order
     و بعدها خلينا مكان قيمه Front = Null
    عشان نمسح الطلب
    
     front = (front + 1) % CAPACITY
    
    عشان نحدد مكان  front 
    الجديد عشان  لو 
    front=5 
    يقدر يرجع ل 0 تاني
    
    3- size--
    عشان نقص عدد الطلبات الي موجوده
  
    */
    

    /*
    
    
    */
    public boolean containsProduct(int productId) {
    for (int i = 0; i < size; i++) {
        int index = (front + i) % CAPACITY;
        if (queue[index] != null && queue[index].containsProduct(productId)) {
            return true;
        }
    }
    return false;
}
   
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!");
            return;
        }

        for (int i = 0; i < size; i++) {
            int index = (front + i) % CAPACITY;
            System.out.println(queue[index]);
        }
    }
}


/*  * الطباعه*

1- نتأكد انه مش فاضي عشان ميطلعش ايرور

2- عامليه for عشان يخليه يعدي علي 
array كله و يطبعه

خليناها   
i<size 

عشان هو عدد الطلبات الي موجوده  معملنهاش size  
عشان لو مش مليان كان هتضطر يمشي لحد capacity 
5


3- int index = (front + i) % CAPACITY

عشان نخليه يطبع علي حسب الترتيب من الاقدم للاحدث







*/