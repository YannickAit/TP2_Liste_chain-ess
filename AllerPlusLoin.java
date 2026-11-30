public class AllerPlusLoin {

    static class ListeCirculaire {
        class Node {
            int val;
            Node next;

            Node(int val) {
                this.val = val;
            }
        }

        Node tail = null;
        int size = 0;

        void addLast(int v) {
            Node n = new Node(v);
            if (tail == null) {
                n.next = n;
            } else {
                n.next = tail.next;
                tail.next = n;
            }
            tail = n;
            size++;
        }

        ListeCirculaire[] diviser() {
            ListeCirculaire a = new ListeCirculaire();
            ListeCirculaire b = new ListeCirculaire();
            if (size == 0 || size % 2 != 0) {
                return new ListeCirculaire[] {a, b};
            }
            Node debut1 = tail.next;
            Node fin1 = debut1;
            for (int i = 1; i < size / 2; i++) {
                fin1 = fin1.next;
            }
            Node debut2 = fin1.next;
            fin1.next = debut1;
            tail.next = debut2;

            a.tail = fin1;
            a.size = size / 2;
            b.tail = tail;
            b.size = size / 2;
            return new ListeCirculaire[] {a, b};
        }

        public String toString() {
            String s = "[ ";
            if (tail != null) {
                Node cur = tail.next;
                for (int i = 0; i < size; i++) {
                    s = s + cur.val + " ";
                    cur = cur.next;
                }
            }
            return s + "]";
        }
    }

    static class ListeDouble {
        class Node {
            int val;
            Node prev;
            Node next;

            Node(int val) {
                this.val = val;
            }
        }

        Node head = null;
        Node tail = null;

        void addLast(int v) {
            Node n = new Node(v);
            if (head == null) {
                head = n;
            } else {
                tail.next = n;
                n.prev = tail;
            }
            tail = n;
        }

        Node milieu() {
            Node g = head;
            Node d = tail;
            while (g != d && g.next != d) {
                g = g.next;
                d = d.prev;
            }
            return g;
        }
    }

    static class ListeSentinelles {
        class Node {
            Integer val;
            Node prev;
            Node next;

            Node(Integer val, Node prev, Node next) {
                this.val = val;
                this.prev = prev;
                this.next = next;
            }
        }

        Node header;
        Node trailer;
        int size = 0;

        ListeSentinelles() {
            header = new Node(null, null, null);
            trailer = new Node(null, header, null);
            header.next = trailer;
        }

        void addBetween(int v, Node p, Node s) {
            Node n = new Node(v, p, s);
            p.next = n;
            s.prev = n;
            size++;
        }

        void addFirst(int v) {
            addBetween(v, header, header.next);
        }

        void addLast(int v) {
            addBetween(v, trailer.prev, trailer);
        }

        Integer remove(Node n) {
            if (size == 0) {
                return null;
            }
            n.prev.next = n.next;
            n.next.prev = n.prev;
            size--;
            return n.val;
        }

        Integer removeFirst() {
            return remove(header.next);
        }

        Integer removeLast() {
            return remove(trailer.prev);
        }

        public String toString() {
            String s = "[ ";
            Node cur = header.next;
            while (cur != trailer) {
                s = s + cur.val + " ";
                cur = cur.next;
            }
            return s + "]";
        }
    }

    public static void main(String[] args) {
        ListeCirculaire c = new ListeCirculaire();
        for (int i = 1; i <= 6; i++) {
            c.addLast(i);
        }
        System.out.println(c);
        ListeCirculaire[] res = c.diviser();
        System.out.println(res[0] + " " + res[1]);

        ListeDouble d = new ListeDouble();
        for (int i = 1; i <= 7; i++) {
            d.addLast(i);
        }
        System.out.println("milieu de 7 : " + d.milieu().val);
        d.addLast(8);
        System.out.println("milieu de 8 : " + d.milieu().val);

        ListeSentinelles s = new ListeSentinelles();
        s.addLast(2);
        s.addFirst(1);
        s.addLast(3);
        System.out.println(s);
        System.out.println(s.removeFirst() + " " + s.removeLast());
        System.out.println(s);
    }
}
