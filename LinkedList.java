public class LinkedList<T> {

    private Node<T> head;
    private Node<T> current;
    private int size;

    public LinkedList() {
        head = null;
        current = null;
        size = 0;
    }

    public boolean empty() {
        return head == null;
    }

    public boolean full() {
        return false;
    }

    public boolean last() {
        return current.next == null;
    }

    public void findFirst() {
        current = head;
    }

    public void findNext() {
        current = current.next;
    }

    public T retrieve() {
        return current.data;
    }

    public void update(T val) {
        current.data = val;
    }

    public void insert(T val) {
        Node<T> tmp;
        if (empty()) {
            current = head = new Node<T>(val);
        } else {
            tmp = current.next;
            current.next = new Node<T>(val);
            current = current.next;
            current.next = tmp;
        }
        size++;
    }

    public void insertFirst(T val) {
        Node<T> n = new Node<T>(val);
        n.next = head;
        head = n;
        if (current == null) {
            current = head;
        }
        size++;
    }

    public void remove() {
        if (empty()) {
            return;
        }
        if (current == head) {
            head = head.next;
        } else {
            Node<T> tmp = head;
            while (tmp.next != current) {
                tmp = tmp.next;
            }
            tmp.next = current.next;
        }
        if (current.next == null) {
            current = head;
        } else {
            current = current.next;
        }
        size--;
        if (head == null) {
            current = null;
        }
    }
    
    public void insertFirst1(T val)
    {
    	Node<T> tmp = new Node<T>(val);
    	tmp.next= head;
    	head = tmp;
    	if (current == null)
    		current = head;
    	size++;
    }

    public boolean find(T key) {
        Node<T> tmp = head;
        while (tmp != null) {
            if (tmp.data.equals(key)) {
                current = tmp;
                return true;
            }
            tmp = tmp.next;
        }
        return false;
    }

    public int size() {
        return size;
    }
}