class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Queuemethods {

    public static Node front = null;
    public static Node rear = null;

    // Enqueue
    public static void enqueue(int data) {
        Node newnode = new Node(data);
         // queue empty
        if (rear == null) {  
            front = newnode;
            rear = newnode;
            return;
        }

        rear.next = newnode;
        rear = newnode;
    }

    // Dequeue
    public static void dequeue() {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        front = front.next;

        if (front == null) {  // queue becomes empty
            rear = null;
        }
    }

    // Display the queue
    public static void display() {
        Node temp = front;

        if (temp == null) {
            System.out.println("Queue is empty");
            return;
        }

        while (temp != null) {
            System.out.print(temp.data + " <- ");
            temp = temp.next;
        }
        System.out.println("REAR");
    }

    // Show front value
    public static void frontvalue() {
        if (front == null) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Front value = " + front.data);
        }
    }

    // Show rear value
    public static void rearvalue() {
        if (rear == null) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Rear value = " + rear.data);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Queuemethods.enqueue(10);
        Queuemethods.enqueue(20);
        Queuemethods.enqueue(30);

        Queuemethods.display();

        Queuemethods.dequeue(); /                                                                                                                                                                                                                                                                                                                                                                                                

        Queuemethods.display();

        Queuemethods.frontvalue();
        Queuemethods.rearvalue();
    }
}