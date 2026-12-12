package smartecommercesystem;
import java.util.Scanner;

public class RecommendationSystem {

    BST tree;

    private product closestProduct; // أقرب منتج لقيناه لحد دلوقتي
    private double minDifference;   // أقل فرق سعر بين منتج والميزانية لحد دلوقتي
    private int k;                           // عدد المنتجات اللي المستخدم طلبه في topK
    private int printed;               // عدّاد اللي اتطبعوا فعلاً في topK

    Scanner input = new Scanner(System.in);

    private boolean found;   // بيتحول true أول ما نلاقي منتج جوه المدى في searchRange


    public RecommendationSystem(BST tree) {
        this.tree = tree;
    }

    // Search Range
    // بتسأل عن مدى سعر وبتطبع كل المنتجات اللي جواه، بالترتيب من الصغير للكبير.
    public void searchRange() {

        System.out.println("Enter Range:");

        System.out.print("min: ");
        double min = input.nextDouble();

        System.out.print("max: ");
        double max = input.nextDouble();

        System.out.println("");

        if (min > max) {
            System.out.println("Invalid Range");
            return;
        }

        found = false;

        searchRangeRec(tree.root, min, max);

        if (!found) {
            System.out.println("No product Found");
        }
    }

    // بتمشي الشجرة (inorder): الشمال الأول (الأرخص)، وبعدين تطبع لو السعر جوه المدى،
    // وبعدين اليمين. وبتقص أي فرع بره المدى من غير ما تدخله.
    private void searchRangeRec(BST.node current, double min, double max) {

        if (current == null) {
            return;
        }

        double price = current.data.getPrice();

        if (price >= min) {
            searchRangeRec(current.left, min, max);
        }

        if (price >= min && price <= max) {
            System.out.println(current.data.return_all());
            found = true;
        }

        if (price <= max) {
            searchRangeRec(current.right, min, max);
        }
    }

    // Find Closest to Budget
    // بتسأل عن الميزانية وبتطبع أقرب منتج متاح ليها.
    public void findClosestToBudget() {

        System.out.print("Enter your Budget:");
        double budget = input.nextDouble();

        if (budget <= 0) {
            System.out.println("Invalid Budget");
            return;
        }

        if (tree.root == null) {
            System.out.println("No Products Available");
            return;
        }

        closestProduct = null;
        minDifference = 2147483647;

        findClosestRec(tree.root, budget);

        if (closestProduct == null) {
            System.out.println("No Product Found");
        } else {
            System.out.println("Closest Product:");
            System.out.println(closestProduct.return_all());
        }
    }

    // بتمشي الشجرة كلها وبتفضل تحتفظ بأقرب منتج لقيته.
    //  (id)لو اتنين بنفس القرب بتاخد الأرخص، ولو السعر كمان اتساوى بتاخد الأصغر 
    // وبتعتبر المنتجات المتاحة بس يعنى لو المنتج موجود بس خلص هيظهر اقرب منتج بعديه موجود  (stock > 0).
    private void findClosestRec(BST.node current, double budget) {

        if (current == null) {
            return;
        }

        product candidate = current.data;


            double difference;

            if (candidate.getPrice() >= budget) {
                difference = candidate.getPrice() - budget;
            } else {
                difference = budget - candidate.getPrice();
            }

            if (closestProduct == null || difference < minDifference) {

                closestProduct = candidate;
                minDifference = difference;

            } else if (difference == minDifference) {

                if (candidate.getPrice() < closestProduct.getPrice()) {

                    closestProduct = candidate;

                } else if (candidate.getPrice() == closestProduct.getPrice()
                        && candidate.getProductId() < closestProduct.getProductId()) {

                    closestProduct = candidate;
                }
            }
        

        if (candidate.getPrice() >= budget || candidate.getPrice() == closestProduct.getPrice()) {
    findClosestRec(current.left, budget);
}
if (candidate.getPrice() <= budget) {
    findClosestRec(current.right, budget);
}

    }
// Top K Cheapest
// بتسأل عنه k وبتطبع أرخص k عدد منتجات متاح.
public void topKCheapest() {

    System.out.print("Enter number of products to display: ");
    k = input.nextInt();
    if (k <= 0) {
        System.out.println("Invalid K");
        return;
    }

    if (tree.root == null) {
        System.out.println("No Products Available");
        return;
    }

    printed = 0;

    System.out.println("Top " + k + " Cheapest Products:");

    topKCheapestRec(tree.root);

    if (printed == 0) {
        System.out.println("No Available Products");
    }
}
// (k) بتمشي الشجرة من الأرخص للأغلى، وبتقف أول ما تكمّل 
private void topKCheapestRec(BST.node current) {

    if (current == null || printed == k) {
        return;
    }

    topKCheapestRec(current.left);

    if (printed < k ) {

        System.out.println(current.data.return_all());

        printed++;
    }

    topKCheapestRec(current.right);
}
// Top K Expensive
// بتسأل عنه k وبتطبع أغلى k عدد منتج متاح
public void topKExpensive() {

    System.out.print("Enter number of products to display: ");
    k = input.nextInt();

    if (k <= 0) {
        System.out.println("Invalid number");
        return;
    }

    if (tree.root == null) {
        System.out.println("No Products Available");
        return;
    }

    printed = 0;

    System.out.println("Top " + k + " Most Expensive Products:");

    topKExpensiveRec(tree.root);

    if (printed == 0) {
        System.out.println("No Available Products");
    }
}
// (k) عكس اللي فوق: بتبدأ من الأغلى، وبتقف أول ما تكمّل  
private void topKExpensiveRec(BST.node current) {

    if (current == null || printed == k) {
        return;
    }

    topKExpensiveRec(current.right);

    if (printed < k ) {

        System.out.println(current.data.return_all());

        printed++;
    }

    topKExpensiveRec(current.left);
}

}
