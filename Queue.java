
public class Queue<T> {

    private Node<T> front;
    private Node<T> rear;
    private int size = 0;

    // Agrega un elemento al final
    public void enqueue(T value) {
        Node<T> newNode = new Node<>(value);

        if (isEmpty()) {
            front = newNode;
        } else {
            rear.next = newNode;
        }

        rear = newNode;
        size++;
    }

    // Elimina y devuelve el primer elemento
    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("La cola está vacía");
        }

        T data = front.data;
        front = front.next;
        size--;

        if (front == null) {
            rear = null;
        }

        return data;
    }

    // Consulta el primer elemento sin eliminarlo
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("La cola está vacía");
        }

        return front.data;
    }

    // Comprueba si la cola está vacía
    public boolean isEmpty() {
        return front == null;
    }

    // Devuelve la cantidad de elementos
    public int size() {
        return size;
    }
}
