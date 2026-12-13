package Phase2_TreesAndGraphs;
public class TreeTest {

    public static void main(String[] args) {

        BinaryTree tree = new BinaryTree();

        tree.createSampleTree();

        System.out.print("Inorder: ");
        tree.inorder();

        System.out.print("\nPreorder: ");
        tree.preorder();

        System.out.print("\nPostorder: ");
        tree.postorder();

        System.out.println();
    }
}
