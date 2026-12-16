public class Queue<T> {

    private Node<T> front; // Primer elemento
    private Node<T> rear;  // Último elemento
    private int size = 0;  // Cantidad de elementos

    // Agrega un elemento al final de la cola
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

    // Elimina y devuelve el primer elemento
    public T dequeue() {
        if (isEmpty()) throw new RuntimeException("La cola está vacía");

        T data = front.data;
        front = front.next;

        if (front == null) rear = null;

        size--;
        return data;
    }

    // Consulta el primer elemento sin eliminarlo
    public T peek() {
        if (isEmpty()) throw new RuntimeException("La cola está vacía");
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
