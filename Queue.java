
public class Queue<T> {

    //el primer nodo 
    private Node<T> front;
    //ultimo nodo
    private Node<T> rear;
    //contador
    private int size = 0;

    // Agrega un elemento al final
    public void enqueue(T value) {
        Node<T> newNode = new Node<>(value);

        //comprueba si esta llamando a la variable
        if (isEmpty()) {
            front = newNode;
        } else {
            rear.next = newNode;
            //si exite conecta el nuevo node con el primero y el ultimo
        }

        rear = newNode;
        //actualiza
        size++;
    }

    // Elimina y devuelve el primer elemento
    public T dequeue() {
        //comprueba si hay algo vacio para eliminarlo
        if (isEmpty()) {
            throw new RuntimeException("La cola está vacía");
        }

        T data = front.data;
        front = front.next;
        //disminuye el contadaoe
        size--;

        if (front == null) {
            rear = null;
        }

        return data;
        //devuelve el dato eliminado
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
