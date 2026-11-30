import java.util.AbstractList;
import java.util.List;

public class MyLinkedList<T> extends AbstractList<T> implements List<T> {

    private class Node {
        T val;
        Node prev;
        Node next;

        Node(T val) {
            this.val = val;
        }
    }

    private Node head = null;
    private Node tail = null;
    private int size = 0;

    public int size() {
        return size;
    }

    private Node getNode(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("indice " + i);
        }
        Node n = head;
        for (int k = 0; k < i; k++) {
            n = n.next;
        }
        return n;
    }

    public T get(int i) {
        return getNode(i).val;
    }

    public void add(int i, T v) {
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException("indice " + i);
        }
        Node n = new Node(v);
        if (size == 0) {
            head = n;
            tail = n;
        } else if (i == 0) {
            n.next = head;
            head.prev = n;
            head = n;
        } else if (i == size) {
            n.prev = tail;
            tail.next = n;
            tail = n;
        } else {
            Node suiv = getNode(i);
            n.prev = suiv.prev;
            n.next = suiv;
            suiv.prev.next = n;
            suiv.prev = n;
        }
        size++;
        modCount++;
    }

    public T remove(int i) {
        Node n = getNode(i);
        if (n.prev == null) {
            head = n.next;
        } else {
            n.prev.next = n.next;
        }
        if (n.next == null) {
            tail = n.prev;
        } else {
            n.next.prev = n.prev;
        }
        size--;
        modCount++;
        return n.val;
    }

    public static void main(String[] args) {
        MyLinkedList<Integer> scores = new MyLinkedList<>();
        int[] parties = {120, 450, 300, 80, 999, 450, 20, 610, 15, 700, 520, 330, 40, 1000, 5};

        for (int s : parties) {
            int i = 0;
            while (i < scores.size() && scores.get(i) >= s) {
                i++;
            }
            if (i < 10) {
                scores.add(i, s);
                if (scores.size() > 10) {
                    scores.remove(10);
                }
            }
            System.out.println(s + " -> " + scores);
        }
    }
}
