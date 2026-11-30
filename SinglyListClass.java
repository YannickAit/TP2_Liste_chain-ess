public class SinglyListClass {

    private static class Node {
        Integer element;
        Node next;

        Node(Integer element, Node next) {
            this.element = element;
            this.next = next;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public SinglyListClass() {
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
        head = new Node(e, head);
        if (size == 0) {
            tail = head;
        }
        size++;
    }

    public void addLast(Integer e) {
        Node n = new Node(e, null);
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
        if (size == 0) {
            tail = null;
        }
        return res;
    }

    public static void main(String[] args) {
        SinglyListClass l = new SinglyListClass();
        System.out.println(l.first());
        System.out.println(l.last());
        System.out.println(l.removeFirst());
        l.addLast(2);
        l.addLast(3);
        l.addFirst(1);
        System.out.println(l.first() + " " + l.last() + " " + l.size());
        System.out.println(l.removeFirst());
        System.out.println(l.first() + " " + l.last() + " " + l.size());
    }
}
