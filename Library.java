public class Library {

    private LinkedList<Book> books = new LinkedList<>();
    private Stack<String> loanOperations = new Stack<>();
    private Queue<Book> incomingBooks = new Queue<>();

    public void registerLoan(String operation) {
        loanOperations.push(operation);
        System.out.println("Préstamo registrado: " + operation);
    }

    public void undoLoan() {
        String op = loanOperations.pop();
        System.out.println("Se deshizo el préstamo: " + op);
    }

    public void addIncomingBook(Book b) {
        incomingBooks.enqueue(b);
        System.out.println("Libro en espera: " + b);
    }

    public void processNextBook() {
        Book b = incomingBooks.dequeue();
        books.add(b);
        System.out.println("Libro procesado y agregado: " + b);
    }

    public void listBooks() {
        System.out.println("\nLibros en biblioteca:");
        for (int i = 0; i < books.size(); i++) {
            System.out.println("- " + books.get(i));
        }
    }
}
