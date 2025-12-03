public class Queue<T> {

    private Node<T> front;
    private Node<T> rear;
    private int size = 0;

    public void enqueue(T value) {
        Node<T> newNode = new Node<>(value);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public T dequeue() {
        if (isEmpty()) throw new RuntimeException("La cola está vacía");

        T data = front.data;
        front = front.next;

        if (front == null) rear = null;

        size--;
        return data;
    }

    public T peek() {
        if (isEmpty()) throw new RuntimeException("La cola está vacía");
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }
}
