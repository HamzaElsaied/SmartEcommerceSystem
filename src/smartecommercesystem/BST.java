package smartecommercesystem;
//updated
public class BST {//clas binary search tree =الكلاس الكبيره

     class node {
//هنا انا عملت كلاس النود برايفت و جوا الكلاس الكبيره؛برايفت عشان محدش يوصلها تاني غيري ؛جوا الكلاس الكبيره عشان تكون هى الوحيده اللي توصلها 

        product data;//هنا نوع الداتا اللي هتتحط لازم يكون نوعها برودكت
        node left, right;

        public node(product data) {
            this.data = data;
        }
    }
     node root;

    public void Insert(product a) {
        root = insert(root, a);
    }

    private node insert(node current, product n) {

        if (current == null) {
            return new node(n);
        }

        if (n.price < current.data.price) {
            current.left = insert(current.left, n);
        } else if (n.price > current.data.price) {
            current.right = insert(current.right, n);
        } else if (n.productid < current.data.productid) {
            current.left = insert(current.left, n);
        } else if (n.productid > current.data.productid) {
            current.right = insert(current.right, n);
        }

        return current;
    }

    public void Delete(product n) {
        root = delete(root, n);
    }

    private node delete(node current, product n) {
        if (current == null) {
            return null;
        }
        if (n.price > current.data.price) {
            current.right = delete(current.right, n);
        } else if (n.price < current.data.price) {
            current.left = delete(current.left, n);
        } else if (n.productid < current.data.productid) {
            current.left = delete(current.left, n);
        } else if (n.productid > current.data.productid) {
            current.right = delete(current.right, n);
        } else {
            //لو مفيش حاجه ماسكه فالنود اللي هتتمسح
            if (current.left == null && current.right == null) {
                return null;
            }

            // لو في  نود ماسكه فاللي هتتمسح
            if (current.left == null) {
                return current.right;
            }

            if (current.right == null) {
                return current.left;
            }

            // لو فيه اتنين نود ماسكين فاللي هتتمسح
            node link = current.right;

            while (link.left != null) {
                link = link.left;
            }

            current.data = link.data;

            current.right = delete(current.right, link.data);
        }

        return current;
    }

    public product find_min_node() {
        return find_min_node(root);

    }

    private product find_min_node(node root) {
        if (root == null) {
            return null;
        }
        node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    public product find_max_node() {
        return find_max_node(root);

    }

    private product find_max_node(node root) {
        if (root == null) {
            return null;
        }
        node current = root;
       while (current.right != null) {
    current = current.right;
}
        return current.data;
    }
// بياندي الميثود  inorder
    public void inorder() {
        inorder(root);
        System.out.println();
    }
// بياندي الميثود preorder
    public void preorder() {
        preorder(root);
        System.out.println();
    }
// بياندي الميثود postorder
    public void postorder() {
        postorder(root);
        System.out.println();
    }
    // بياندي الميثود height
    public int height() {
        return height(root);
    }
// بياندي الميثود size
    public int size() {
        return size(root);
    }
// بياندي الميثود countleaves
    public int countleaves() {
        return countleaves(root);
    }
    // بينادي علي الميثود عشان يطبع و لو مفيش حاجه جوا tree د مش هيطبع  ان مفيش tree
    public void display() {
        if (root == null) {
            System.out.println("The tree is empty");
        }
        display(root, 0);
    }
    //بياخد المنتج و ينفذ الميثود عشان يدور علي السعر لو ملقاش  هيطبع ان  مفيش منتج بالأي دي ده و لو لاقي هيطبع المعلومات و السعر عن المنتج ده
    public void searchPrice(double targetPrice) {
    if (!searchPriceRec(root, targetPrice)) {
        System.out.println("No product found with price: " + targetPrice);
    }
}
    //بيدور في مدى السعر ده

   public void searchRange(double min, double max) {
    searchrange(min, max, root);
}
    //بيطبع بترتيب ده
//left root right
    private void inorder(node Current) {
        if (Current != null) {
            inorder(Current.left);
            System.out.println(Current.data.return_all());
            inorder(Current.right);
        }
    }
//بيطبع بترتيب ده
//left right root
    private void postorder(node Current) {
        if (Current != null) {
            postorder(Current.left);
            postorder(Current.right);
            System.out.println(Current.data.return_all());
        }
    }
//بيطبع بترتيب ده
//root left right
    private void preorder(node Current) {
        if (Current != null) {
            System.out.println(Current.data.return_all());
            preorder(Current.left);
            preorder(Current.right);
        }
    }
//بيقيس الطول بتاع ال tree من الroot لل leaf الأعمق او الأخيرة
    private int height(node current) {
        if (current == null) {
            return 0;
        }
        int leftheight = height(current.left);
        int rightheight = height(current.right);
        if (leftheight > rightheight) {
            return leftheight + 1;
        }
        if (leftheight < rightheight) {
            return rightheight + 1;
        }
        return rightheight + 1;
    }
    //بيعد عدد الأطراف بتاعت الشجرة
    private int countleaves(node current) {
        if (current == null) {
            return 0;
        }
        if ((current.left == null) && (current.right == null)) {
            return 1;
        }
        return countleaves(current.left) + countleaves(current.right);
    }    
    //بيعد عدد الnodes فالشجرة
    private int size(node current) {
        if (current == null) {
            return 0;
        }
        return 1 + size(current.left) + size(current.right);
    }
    //بيطبع الشجرة من اليمين للشمال
        private void display(node currrent, int level) {
        if (currrent == null) {
            return;
        }
        display(currrent.right, level + 1);
        for (int i = 0; i < level; i++) {
           System.out.print("        ");}
        System.out.println(currrent.data.return_all());
        
        display(currrent.left, level + 1);
    }
        //بيدور علي سعر منتج معين  بالid بتاعه
     private boolean searchPriceRec(node current, double targetPrice) {
    if (current == null) return false;
    if (targetPrice < current.data.price) {
        return searchPriceRec(current.left, targetPrice);
    } else if (targetPrice > current.data.price) {
        return searchPriceRec(current.right, targetPrice);
    } else {
        // بنكمل في الشمال واليمين عشان لو في أكتر من منتج بنفس السعر يطبعهم كلهم
        boolean leftFound = searchPriceRec(current.left, targetPrice);
        System.out.println(current.data.return_all());
        boolean rightFound = searchPriceRec(current.right, targetPrice);
        return true || leftFound || rightFound;
    }
}
//     بيدور علي المنتجات الي في حدود الاسعار دي (min , max )
     private void searchrange(double min, double max, node curr) {
        if(curr==null){return;}
        product current = curr.data;
        if(current.price>=min){searchrange(min , max , curr.left );}
        if(current.price>=min && current.price<=max){
           System.out.println(current.return_all());}
        if(current.price<=max){searchrange(min , max , curr.right);}
        
        }

  
public boolean isEmpty() { return root == null; }
public void insert(product a) { Insert(a); }
public void delete(product n) { Delete(n); }
public product findMin() { return find_min_node(); }
public product findMax() { return find_max_node(); }
public int countLeaves() { return countleaves(); }
public int count() { return size(); }

public void reverseInorder() {
    reverseInorderRec(root);
}
private void reverseInorderRec(node current) {
    if (current != null) {
        reverseInorderRec(current.right);
        System.out.println(current.data.return_all());
        reverseInorderRec(current.left);
    }
}   
     
     //تحياتي للي كنت بعتبرهم أخواتي
}
