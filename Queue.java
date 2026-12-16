
public class Queue<T> {

    private Node<T> front;
    private Node<T> rear;
    private int size = 0;

    // Agrega al final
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

    // Elimina el primero
    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Cola vacía");
        }

        T data = front.data;
        front = front.next;
        size--;

        if (front == null) rear = null;

        return data;
    }

    // Consulta el primero
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Cola vacía");
        }
        return front.data;
    }

    // Comprueba si está vacía
    public boolean isEmpty() {
        return front == null;
    }

    // Devuelve la cantidad
    public int size() {
        return size;
    }
}
