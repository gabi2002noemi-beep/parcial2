
public class Library {

    // Lista que almacena los libros de la biblioteca
    private LinkedList<Book> books = new LinkedList<>();

    // Pila que guarda las operaciones de préstamos
    private Stack<String> loanOperations = new Stack<>();

    // Cola que guarda los libros pendientes de procesar
    private Queue<Book> incomingBooks = new Queue<>();

    // Registra un préstamo en la pila
    public void registerLoan(String operation) {
        loanOperations.push(operation);
        System.out.println("Préstamo registrado: " + operation);
    }

    // Deshace el último préstamo registrado
    public void undoLoan() {
        String op = loanOperations.pop();
        System.out.println("Se deshizo el préstamo: " + op);
    }

    // Agrega un libro a la cola de espera
    public void addIncomingBook(Book b) {
        incomingBooks.enqueue(b);
        //mete un libro en la cola 
        System.out.println("Libro en espera: " + b);
    }

    // Saca el primer libro de la cola y lo agrega a la biblioteca
    public void processNextBook() {
        //cola espera
        Book b = incomingBooks.dequeue();
        //este mete el libro adentro de la biblioteca
        books.add(b);
        System.out.println("Libro procesado y agregado: " + b);
    }

    // Muestra todos los libros de la biblioteca
    public void listBooks() {
        System.out.println("\nLibros en biblioteca:");

        // Recorre la lista desde el primer libro hasta el último
        for (int i = 0; i < books.size(); i++) {
            System.out.println("- " + books.get(i));
            //fro recorre la lista de libros  desde el primero hasta el ultimo, mientras sea menor que la cantidad de libros va a seguir, mostrando el libro de de cada posicion i
        }
    }
}

