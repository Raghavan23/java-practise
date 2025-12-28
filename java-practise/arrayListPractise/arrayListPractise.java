import java.util.*;

public class arrayListPractise
{
    public static void main(String[] args) {
        ArrayList<Integer> al1 = new ArrayList<>();
        al1.add(20);
        al1.add(0, 10);
        ArrayList<Integer> al2 = new ArrayList<>(List.of(30,40,50));
        al1.addAll(al2);

        System.out.println(al1);

        System.out.println(al1.get(4));

        ArrayList<Integer> al3 = new ArrayList<>(al1);
        al3.add(60);
        System.out.println(al3);
        al3.set(4, 45);

        System.out.println(al3.subList(1,5));

        ListIterator <Integer> lit = al3.listIterator();
        while (lit.hasNext()) {
            System.out.print(lit.next()+" ");
        }
        
        System.out.println("\n");

        while (lit.hasPrevious()) {
            System.out.print(lit.previous()+" ");
        }

    }
}