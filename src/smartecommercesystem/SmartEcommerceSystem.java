package smartecommercesystem;

import java.util.Scanner;

public class SmartEcommerceSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // بنعرف كل الداتا ستركشرز الأساسية هنا في المين عشان السيستم كله يشتغل على نفس الداتا
        BST productTree = new BST();
        ProductHashTable hashTable = new ProductHashTable();
        ShoppingCart cart = new ShoppingCart();
        CircularQueue ordersQueue = new CircularQueue();
        RecentlyViewedStack recentStack = new RecentlyViewedStack();
        RecommendationSystem recommender = new RecommendationSystem(productTree);

        // بنبعت الداتا ستركشرز دي للادمن والكاستمر عشان الاتنين يتعاملوا معاها
        AdminSystem admin = new AdminSystem(productTree, hashTable, ordersQueue, cart);
        CustomerSystem customer = new CustomerSystem(productTree, hashTable, cart, ordersQueue, recentStack, recommender);

        int choice = -1;

        // لوب القائمة الرئيسية عشان البرنامج يفضل شغال لحد ما اليوزر يختار يخرج
        while (choice != 0) {
            System.out.println("       Smart E-Commerce System           ");
            System.out.println("=========================================");
            System.out.println("1. Admin Mode");
            System.out.println("2. Customer Mode");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            // بنشيك لو اليوزر دخل رقم فعلا عشان البرنامج ميضربش ايرور
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                sc.next(); // بنمسح الحرف الغلط من السكانر
                System.out.println("دخل رقم صح (1 او 2 او 0)");
                continue;
            }

            if (choice == 1) {
                // بنفتح قائمة الادمن
                admin.menu(sc);
            } else if (choice == 2) {
                // بنفتح قائمة الكاستمر
                customer.menu(sc);
            } else if (choice == 0) {
                System.out.println("تم قفل البرنامج.. سلام!");
            } else {
                System.out.println("اختيار غلط، جرب تاني.");
            }
        }

        sc.close();
    }
}
