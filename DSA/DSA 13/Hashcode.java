import java.util.*;

public class Hashcode {  

    private int size = 10;
    private LinkedList<Integer>[] table;

    @SuppressWarnings("unchecked")
    public Hashcode() {
        table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    public void insert(int data) {
        int index = data % size;
        table[index].add(data);
    }

    public boolean search(int data) {
        int index = data % size;
        return table[index].contains(data);
    }

    public void delete(int data) {
        int index = data % size;
        table[index].remove(Integer.valueOf(data));
    }

    public void print() {
        for (int i = 0; i < size; i++) {
            System.out.println(i + " -> " + table[i]);
        }
    }

    public static void main(String[] args) {
        Hashcode hc = new Hashcode(); 

        hc.insert(10);
        hc.insert(20);
        hc.insert(30);
        hc.insert(40);
        hc.insert(50);
        hc.insert(60);
        hc.insert(70);
        hc.insert(80);
        hc.insert(90);
        hc.insert(100);
        hc.insert(110);
        hc.insert(120);
        hc.insert(130);
        hc.insert(140);
        hc.insert(150);

        hc.print();

        System.out.println("Searching 30: " + hc.search(30));
        System.out.println("Searching 35: " + hc.search(35));

        hc.delete(30);
        hc.print();

        System.out.println("Searching 30: " + hc.search(30));
    }
}
