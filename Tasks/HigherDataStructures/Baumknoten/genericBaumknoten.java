package Tasks.HigherDataStructures.Baumknoten;

public class genericBaumknoten<T extends Comparable<? super T>> {
    T wert;
    genericBaumknoten<T> links;
    genericBaumknoten<T> rechts;

    public genericBaumknoten(T wert) {
        this.wert = wert;
        this.links = null;
        this.rechts = null;
    }

    // Suchen
    public static <T extends Comparable<? super T>>
    boolean suche(genericBaumknoten<T> knoten, T x) {

        if (knoten == null) {
            return false;
        }

        int vergleich = x.compareTo(knoten.wert);

        if (vergleich == 0) {
            return true;
        }

        if (vergleich < 0) {
            return suche(knoten.links, x);
        } else {
            return suche(knoten.rechts, x);
        }
    }


    public static <T extends Comparable<? super T>> void inorder(genericBaumknoten<T> root) {
        if (root != null) {
            inorder(root.links);
            System.out.print(root.wert + ", ");
            inorder(root.rechts);
        }
    }


    public static <T extends Comparable<? super T>> void postOrder(genericBaumknoten<T> root) {
        if (root != null) {
            postOrder(root.links);
            postOrder(root.rechts);
            System.out.print(root.wert + ", ");
        }
    }


    public static <T extends Comparable<? super T>> void preOrder(genericBaumknoten<T> root) {
        if (root != null) {
            System.out.print(root.wert + ", ");
            preOrder(root.links);
            preOrder(root.rechts);
        }
    }


    public static <T extends Comparable<? super T>>
    genericBaumknoten<T> einfuegen(genericBaumknoten<T> root, T x) {

        if (root == null) {
            return new genericBaumknoten<>(x);
        }

        int vergleich = x.compareTo(root.wert);

        if (vergleich < 0) {
            root.links = einfuegen(root.links, x);
        } else if (vergleich > 0) {
            root.rechts = einfuegen(root.rechts, x);
        }

        return root;
    }


    public static <T extends Comparable<? super T>>
    genericBaumknoten<T> addArray(T[] array) {

        genericBaumknoten<T> root = null;

        for (T element : array) {
            root = einfuegen(root, element);
        }

        return root;
    }


    private static <T extends Comparable<? super T>> genericBaumknoten<T> maximum(genericBaumknoten<T> root) {
        while (root.rechts != null) {
            root = root.rechts;
        }
        return root;
    }


    public static <T extends Comparable<? super T>>
    genericBaumknoten<T> entferne(genericBaumknoten<T> knoten, T x) {

        if (knoten == null) {
            return null;
        }

        int vergleich = x.compareTo(knoten.wert);

        if (vergleich < 0) {
            knoten.links = entferne(knoten.links, x);

        } else if (vergleich > 0) {
            knoten.rechts = entferne(knoten.rechts, x);

        } else {


            if (knoten.links == null) {
                return knoten.rechts;
            }


            if (knoten.rechts == null) {
                return knoten.links;
            }


            genericBaumknoten<T> max = maximum(knoten.links);

            knoten.wert = max.wert;

            knoten.links = entferne(knoten.links, max.wert);
        }

        return knoten;
    }


    public int anzahl(genericBaumknoten<T> k) {

        if (k == null) {
            return 0;
        }

        return 1 + anzahl(k.links) + anzahl(k.rechts);
    }
}


