package Tasks.HigherDataStructures.Knoten;

public class TestThingy {
    public static void main(String[] args) {

        Knoten k1 = new Knoten(1);
        Knoten k2 = new Knoten(2);
        Knoten k3 = new Knoten(3);
        Knoten k4 = new Knoten(4);
        Knoten k5 = new Knoten(5);
        Knoten k6 = new Knoten(6);
        Knoten k7 = new Knoten(7);
        Knoten k8 = new Knoten(8);

        push(k1);
        push(k2);
        push(k3);
        push(k4);
        push(k5);
        push(k6);
        push(k7);
        push(k8);

        System.out.println(Knoten.calcSum());




    }

    public static void push(Knoten knoten){
        knoten.einfuegen(knoten);
    }
}
