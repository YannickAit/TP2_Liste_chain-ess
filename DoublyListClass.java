public class DoublyListClass {

    private static class Node {
        Integer element;
        Node prev;
        Node next;

        Node(Integer element, Node prev, Node next) {
            this.element = element;
            this.prev = prev;
            this.next = next;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public DoublyListClass() {
        head = null;
        tail = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public Integer first() {
        if (isEmpty()) {
            return null;
        }
        return head.element;
    }

    public Integer last() {
        if (isEmpty()) {
            return null;
        }
        return tail.element;
    }

    public void addFirst(Integer e) {
        Node n = new Node(e, null, head);
        if (isEmpty()) {
            tail = n;
        } else {
            head.prev = n;
        }
        head = n;
        size++;
    }

    public void addLast(Integer e) {
        Node n = new Node(e, tail, null);
        if (isEmpty()) {
            head = n;
        } else {
            tail.next = n;
        }
        tail = n;
        size++;
    }

    public Integer removeFirst() {
        if (isEmpty()) {
            return null;
        }
        Integer res = head.element;
        head = head.next;
        size--;
        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }
        return res;
    }

    public Integer removeLast() {
        if (isEmpty()) {
            return null;
        }
        Integer res = tail.element;
        tail = tail.prev;
        size--;
        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
        return res;
    }

    public static void main(String[] args) {
        DoublyListClass l = new DoublyListClass();
        l.addLast(2);
        l.addFirst(1);
        l.addLast(3);
        System.out.println(l.first() + " " + l.last() + " " + l.size());
        System.out.println(l.removeFirst());
        System.out.println(l.removeLast());
        System.out.println(l.removeLast());
        System.out.println(l.removeFirst());
        System.out.println(l.isEmpty());
    }
}
