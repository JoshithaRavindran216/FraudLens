package Phase2_TreesAndGraphs;
public class BSTTest {

    public static void main(String[] args) {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        System.out.print("BST Inorder: ");
        bst.inorder();

        System.out.println("Search 60: " + bst.search(60));
        System.out.println("Search 90: " + bst.search(90));
    }
}
