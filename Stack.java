public class Stack<T> {

    private Node<T> top;
    private int size = 0;

    public void push(T value) {
        Node<T> newNode = new Node<>(value);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public T pop() {
        if (isEmpty()) throw new RuntimeException("La pila está vacía");
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }

    public T peek() {
        if (isEmpty()) throw new RuntimeException("La pila está vacía");
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }
}
