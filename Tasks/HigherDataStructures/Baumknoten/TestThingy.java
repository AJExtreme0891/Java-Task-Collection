package Tasks.HigherDataStructures.Baumknoten;

public class TestThingy {
    public static void main(String[] args) {
        int[] numbers = {30,70,20,40,60};
        Baumknoten root = new Baumknoten(50);
        Baumknoten.addArray(root,numbers);

        System.out.println(Baumknoten.suche(root,60));
        Baumknoten.inorder(root);
        System.out.println();
        Baumknoten.postOrder(root);
        System.out.println();
        Baumknoten.preOrder(root);

        System.out.println(root.anzahl(root));
    }
}
