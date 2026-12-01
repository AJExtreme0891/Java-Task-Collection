package Tasks.HigherDataStructures.Baumknoten;


public class Baumknoten {
    int wert;
    Baumknoten links;
    Baumknoten rechts;

    public Baumknoten(int wert) {
        this.wert = wert;
        links = null;
        rechts = null;
    }


    public static boolean suche(Baumknoten knoten, int x) {
        if (knoten == null) {
            return false;
        }
        if (knoten.wert() == x) {
            return true;
        }
        if (x < knoten.wert()) {
            return suche(knoten.links, x);
        } else {
            return suche(knoten.rechts, x);
        }
    }

    private int wert() {
        return this.wert;
    }

    public static void inorder(Baumknoten root) {
        if (root != null) {
            inorder(root.links);
            System.out.print(root.wert + ", ");
            inorder((root.rechts));
        }
    }

    public static void postOrder(Baumknoten root) {
        if (root != null) {
            postOrder(root.links);
            postOrder((root.rechts));
            System.out.print(root.wert + ", ");

        }
    }

    public static void preOrder(Baumknoten root) {
        if (root != null) {
            preOrder(root.links);
            preOrder((root.rechts));
            System.out.print(root.wert + ", ");

        }
    }

    public static Baumknoten einfuegen(Baumknoten root, int x) {
        if (root == null) {
            return new Baumknoten(x);
        }
        if (x < root.wert()) {
            root.links = einfuegen(root.links, x);
        } else if (x > root.wert()) {
            root.rechts = einfuegen(root.rechts, x);
        }
        return root;
    }

    public static void addArray(Baumknoten root, int[] array) {
        for (int num : array) {
            einfuegen(root, num);
        }
    }


    public static Baumknoten entferne(Baumknoten knoten, int x) {
        if (knoten == null) {
            return null;
        }
        if (x < knoten.wert) {
            knoten.links = entferne(knoten.links, x);
        } else if (x > knoten.wert) {
            knoten.rechts = entferne(knoten.rechts, x);
        } else { //wert gefunden
            if (knoten.links == null) {
                return knoten.rechts;
            }
            if (knoten.rechts == null) {
                return knoten.links;
            }
            //int m = //groesster Wer im linken Teilbaum
            //knoten.wert = m;
            //knoten.links = entferne(knoten.links, m);
        }
        return knoten;
    }


    public int anzahl(Baumknoten k) {
        if (k == null) {  //anker
            return 0;
        }
        return 1 + anzahl(k.links) + anzahl(k.rechts);
    }
}