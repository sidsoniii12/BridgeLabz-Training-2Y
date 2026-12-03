public class Main {

    // -------------------- DATA MODEL --------------------

    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        public Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        @Override
        public String toString() {
            return "[" + bookId + "] " + title + " (Rs. " + price + ")";
        }
    }

    // Node for Singly Linked List (Tasks 1 and 2)
    static class BookNode {
        Book data;
        BookNode next;

        public BookNode(Book data) {
            this.data = data;
        }
    }

    // Node for Doubly Linked List (Task 3)
    static class HistoryNode {
        Book data;
        HistoryNode prev;
        HistoryNode next;

        public HistoryNode(Book data) {
            this.data = data;
        }
    }

    // -------------------- TASK 1: SINGLY LINKED LIST --------------------

    // Removes duplicate book IDs from a list sorted by bookId.
    // Runs in O(n) time and O(1) auxiliary space.
    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;

        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }

        return head;
    }

    // -------------------- TASK 2: RECURSIVE SEARCH --------------------

    // Searches titles recursively, ignoring letter case.
    // No loops are used in this method.
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }

        int currentMatch = 0;

        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            currentMatch = 1;
        }

        return currentMatch + searchByTitleRecursive(head.next, query);
    }

    // -------------------- TASK 3: DOUBLY LINKED LIST --------------------

    static class ReadingHistory {
        private HistoryNode head;
        private HistoryNode tail;

        // Adds a book at the end in O(1) time.
        public void addHistory(Book book) {
            HistoryNode newNode = new HistoryNode(book);

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Removes the first history entry with the given book ID.
        public boolean removeHistory(int bookId) {
            HistoryNode current = head;

            while (current != null && current.data.bookId != bookId) {
                current = current.next;
            }

            if (current == null) {
                return false;
            }

            if (current == head) {
                head = current.next;
            } else {
                current.prev.next = current.next;
            }

            if (current == tail) {
                tail = current.prev;
            } else {
                current.next.prev = current.prev;
            }

            return true;
        }

        public void displayForward() {
            System.out.print("History (Forward): ");
            HistoryNode current = head;

            if (current == null) {
                System.out.println("Empty");
                return;
            }

            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" <-> ");
                }
                current = current.next;
            }
            System.out.println();
        }

        public void displayBackward() {
            System.out.print("History (Backward): ");
            HistoryNode current = tail;

            if (current == null) {
                System.out.println("Empty");
                return;
            }

            while (current != null) {
                System.out.print(current.data);
                if (current.prev != null) {
                    System.out.print(" <-> ");
                }
                current = current.prev;
            }
            System.out.println();
        }
    }

    // -------------------- TASK 4: STACK --------------------

    static class ReturnStack {
        private static class StackNode {
            Book data;
            StackNode next;

            StackNode(Book data) {
                this.data = data;
            }
        }

        private StackNode top;

        // Push: O(1)
        public void returnBook(Book book) {
            StackNode newNode = new StackNode(book);
            newNode.next = top;
            top = newNode;
        }

        // Pop: O(1)
        public Book processReturn() {
            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }

            Book returnedBook = top.data;
            top = top.next;
            return returnedBook;
        }

        // Peek: O(1)
        public Book peekTopReturn() {
            if (top == null) {
                return null;
            }
            return top.data;
        }
    }

    // -------------------- TASK 5: QUEUE --------------------

    static class ReservationQueue {
        private static class QueueNode {
            String studentName;
            QueueNode next;

            QueueNode(String studentName) {
                this.studentName = studentName;
            }
        }

        private QueueNode front;
        private QueueNode rear;

        // Enqueue: O(1)
        public void joinWaitlist(String studentName) {
            QueueNode newNode = new QueueNode(studentName);

            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }

        // Dequeue: O(1)
        public String allocateBook() {
            if (front == null) {
                return null;
            }

            String allocatedStudent = front.studentName;
            front = front.next;

            if (front == null) {
                rear = null;
            }

            return allocatedStudent;
        }

        public void displayWaitlist() {
            System.out.print("Current Waitlist: ");
            QueueNode current = front;

            if (current == null) {
                System.out.println("Empty");
                return;
            }

            while (current != null) {
                System.out.print(current.studentName);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println();
        }
    }

    // -------------------- HELPER METHODS --------------------

    public static void displayCatalog(BookNode head) {
        BookNode current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static BookNode createBookNode(Book book) {
        return new BookNode(book);
    }

    // -------------------- MAIN METHOD / DEMONSTRATION --------------------

    public static void main(String[] args) {

        Book b101 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b101Duplicate = new Book(101, "Data Structures", "Mark", 400.0);
        Book b102 = new Book(102, "Java Basics", "James", 300.0);
        Book b103 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b104 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b105 = new Book(105, "Computer Networks", "Andrew", 700.0);

        // Build the sorted singly linked list.
        BookNode catalog = createBookNode(b101);
        catalog.next = createBookNode(b101Duplicate);
        catalog.next.next = createBookNode(b102);
        catalog.next.next.next = createBookNode(b103);
        catalog.next.next.next.next = createBookNode(b104);
        catalog.next.next.next.next.next = createBookNode(b105);

        // TASK 1
        System.out.println("========== TASK 1: REMOVE DUPLICATES ==========");
        catalog = removeDuplicates(catalog);
        System.out.println("Unique Catalog:");
        displayCatalog(catalog);

        // TASK 2
        System.out.println("\n========== TASK 2: RECURSIVE TITLE SEARCH ==========");
        String query = "data";
        System.out.println("Recursive Search Results for '" + query + "':");
        int matchCount = searchByTitleRecursive(catalog, query);
        System.out.println("Total Matches Found: " + matchCount);

        // TASK 3
        System.out.println("\n========== TASK 3: BROWSING HISTORY ==========");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b101);
        history.addHistory(b102);
        history.addHistory(b104);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();

        // TASK 4
        System.out.println("\n========== TASK 4: BOOK RETURN DROP-BOX ==========");
        ReturnStack returnStack = new ReturnStack();
        returnStack.returnBook(b101);
        returnStack.returnBook(b103);
        returnStack.returnBook(b105);

        System.out.println("Top of Drop-Box: " + returnStack.peekTopReturn());
        System.out.println("Processed Return: " + returnStack.processReturn());
        System.out.println("Next Top of Drop-Box: " + returnStack.peekTopReturn());

        // TASK 5
        System.out.println("\n========== TASK 5: RESERVATION WAITLIST ==========");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");

        System.out.println("Allocated book to: " + waitlist.allocateBook());
        waitlist.displayWaitlist();
    }
}
