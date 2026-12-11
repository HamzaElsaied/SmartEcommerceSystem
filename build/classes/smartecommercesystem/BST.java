package arafah_task;

public class BST {//clas binary search tree =الكلاس الكبيره

    private class node {
//هنا انا عملت كلاس النود برايفت و جوا الكلاس الكبيره؛برايفت عشان محدش يوصلها تاني غيري ؛جوا الكلاس الكبيره عشان تكون هى الوحيده اللي توصلها 

        product data;//هنا نوع الداتا اللي هتتحط لازم يكون نوعها برودكت
        node left, right;

        public node(product data) {
            this.data = data;
        }
    }
    private node root;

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
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

}
