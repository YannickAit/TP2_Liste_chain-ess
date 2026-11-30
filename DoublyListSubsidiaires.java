public class DoublyListSubsidiaires {

    static class Node {
        int element;
        Node prev;
        Node next;

        Node(int element) {
            this.element = element;
        }
    }

    Node head = null;
    Node tail = null;
    int size = 0;

    void addLast(int e) {
        Node n = new Node(e);
        if (head == null) {
            head = n;
        } else {
            tail.next = n;
            n.prev = tail;
        }
        tail = n;
        size++;
    }

    public boolean equals(Object o) {
        if (!(o instanceof DoublyListSubsidiaires)) {
            return false;
        }
        DoublyListSubsidiaires autre = (DoublyListSubsidiaires) o;
        if (this.size != autre.size) {
            return false;
        }
        Node a = this.head;
        Node b = autre.head;
        while (a != null) {
            if (a.element != b.element) {
                return false;
            }
            a = a.next;
            b = b.next;
        }
        return true;
    }

    static int compterCirculaire(Node depart) {
        if (depart == null) {
            return 0;
        }
        int compteur = 1;
        Node cur = depart.next;
        while (cur != depart) {
            compteur++;
            cur = cur.next;
        }
        return compteur;
    }

    public static void main(String[] args) {
        DoublyListSubsidiaires a = new DoublyListSubsidiaires();
        DoublyListSubsidiaires b = new DoublyListSubsidiaires();
        for (int i = 1; i <= 3; i++) {
            a.addLast(i);
            b.addLast(i);
        }
        System.out.println(a.equals(b));
        b.addLast(4);
        System.out.println(a.equals(b));

        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        n1.next = n2;
        n2.next = n3;
        n3.next = n1;
        System.out.println(compterCirculaire(n2));
    }
}
