public class LinkedList<T> {

    private Node<T> head;
    private int size;

    public LinkedList() {
        head = null;
        size = 0;
    }

    public void add(T value) {
        Node<T> newNode = new Node<>(value);

        if (head == null) {
            head = newNode;
        } else {
            Node<T> aux = head;
            while (aux.next != null) aux = aux.next;
            aux.next = newNode;
        }
        size++;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice inválido");
        }
        Node<T> aux = head;
        for (int i = 0; i < index; i++) {
            aux = aux.next;
        }
        return aux.data;
    }

    public boolean contains(T value) {
        Node<T> aux = head;
        while (aux != null) {
            if (aux.data.equals(value)) return true;
            aux = aux.next;
        }
        return false;
    }

    public boolean remove(T value) {
        if (head == null) return false;

        if (head.data.equals(value)) {
            head = head.next;
            size--;
            return true;
        }

        Node<T> aux = head;
        while (aux.next != null) {
            if (aux.next.data.equals(value)) {
                aux.next = aux.next.next;
                size--;
                return true;
            }
            aux = aux.next;
        }

        return false;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
