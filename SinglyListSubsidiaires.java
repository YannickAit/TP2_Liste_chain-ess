public class SinglyListSubsidiaires {

    static class Node {
        int element;
        Node next;

        Node(int element) {
            this.element = element;
            this.next = null;
        }
    }

    Node head = null;

    void addLast(int e) {
        Node n = new Node(e);
        if (head == null) {
            head = n;
            return;
        }
        Node cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = n;
    }

    Node avantDernier() {
        if (head == null || head.next == null) {
            return null;
        }
        Node cur = head;
        while (cur.next.next != null) {
            cur = cur.next;
        }
        return cur;
    }

    void inverser() {
        Node prev = null;
        Node cur = head;
        while (cur != null) {
            Node suiv = cur.next;
            cur.next = prev;
            prev = cur;
            cur = suiv;
        }
        head = prev;
    }

    Node precedent(Node n) {
        if (head == n) {
            return null;
        }
        Node cur = head;
        while (cur.next != n) {
            cur = cur.next;
        }
        return cur;
    }

    void echanger(Node x, Node y) {
        if (x == y) {
            return;
        }
        Node px = precedent(x);
        Node py = precedent(y);

        if (px == null) {
            head = y;
        } else if (px != y) {
            px.next = y;
        }
        if (py == null) {
            head = x;
        } else if (py != x) {
            py.next = x;
        }

        Node tmp = x.next;
        if (y.next == x) {
            x.next = y;
        } else {
            x.next = y.next;
        }
        if (tmp == y) {
            y.next = x;
        } else {
            y.next = tmp;
        }
    }

    Node get(int i) {
        Node cur = head;
        for (int k = 0; k < i; k++) {
            cur = cur.next;
        }
        return cur;
    }

    public String toString() {
        String s = "";
        Node cur = head;
        while (cur != null) {
            s = s + cur.element + " ";
            cur = cur.next;
        }
        return s;
    }

    public static void main(String[] args) {
        SinglyListSubsidiaires l = new SinglyListSubsidiaires();
        for (int i = 1; i <= 6; i++) {
            l.addLast(i);
        }
        System.out.println(l);
        System.out.println("avant dernier : " + l.avantDernier().element);

        l.inverser();
        System.out.println(l);

        l.echanger(l.get(1), l.get(4));
        System.out.println(l);

        l.echanger(l.get(0), l.get(1));
        System.out.println(l);

        l.echanger(l.get(5), l.get(4));
        System.out.println(l);
    }
}
