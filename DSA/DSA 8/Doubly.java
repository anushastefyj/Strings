class Node {
    int data;
    Node next;
    Node prev;
    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
class Doublymethods {
    private Node head = null;
    private Node tail = null;
    public void insert_end(int data) {
        Node newnode = new Node(data);
        if (tail == null) {
            head = newnode;
            tail = newnode;
            return;
        }
        tail.next = newnode;
        newnode.prev = tail;
        tail = newnode;
    }
    public void insert_front(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = newnode;
            tail = newnode;
            return;
        }
        newnode.next = head;
        head.prev = newnode;
        head = newnode;
    }
    public void traverseforward() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public void traversebackward() {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " <- ");
            temp = temp.prev;
        }
        System.out.println("null");
    }
    public void deleteend() {
        if (tail == null) {
            System.out.println("empty");
            return;
        }
        System.out.println("Deleted: " + tail.data);
        if (head == tail) {
            head = null;
            tail = null;
            return;
        }
        tail = tail.prev;
        tail.next = null;
    }
    public void deletefront() {
        if (head == null) {
            System.out.println("empty");
            return;
        }
        System.out.println("Deleted: " + head.data);
        if (head == tail) {
            head = null;
            tail = null;
            return;
        }
        head = head.next;
        head.prev = null;
    }
}
public class Doubly {
    public static void main(String args[]) {
        Doublymethods dl = new Doublymethods();
        
        dl.insert_end(60);
        dl.insert_end(10);
        dl.insert_end(20);
        dl.insert_front(15);
        dl.insert_front(80);
        dl.insert_front(30);

        dl.traverseforward();
        dl.traversebackward();

        dl.deleteend();
        dl.deletefront();

      
    }
}