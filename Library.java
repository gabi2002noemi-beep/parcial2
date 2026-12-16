
public class Library {

    // Lista que almacena los libros
    private LinkedList<Book> books = new LinkedList<>();

    // Pila que guarda los préstamos
    private Stack<String> loanOperations = new Stack<>();

    // Cola que guarda los libros pendientes
    private Queue<Book> incomingBooks = new Queue<>();

    // Registra un préstamo
    public void registerLoan(String operation) {
        loanOperations.push(operation);
        System.out.println("Préstamo registrado: " + operation);
    }

    // Deshace el último préstamo
    public void undoLoan() {
        String op = loanOperations.pop();
        System.out.println("Se deshizo el préstamo: " + op);
    }

    // Agrega un libro a la cola
    public void addIncomingBook(Book b) {
        incomingBooks.enqueue(b);
        System.out.println("Libro en espera: " + b);
    }

    // Pasa el primer libro de la cola a la biblioteca
    public void processNextBook() {
        Book b = incomingBooks.dequeue();
        books.add(b);
        System.out.println("Libro procesado y agregado: " + b);
    }

    // Muestra todos los libros
    public void listBooks() {
        System.out.println("\nLibros en biblioteca:");

        for (int i = 0; i < books.size(); i++) {
            System.out.println("- " + books.get(i));
        }
    }
}


