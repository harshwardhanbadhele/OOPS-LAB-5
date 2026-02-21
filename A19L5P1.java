//program to create a bus queue
class OverflowException extends Exception {
    public OverflowException(String message) {
        super(message);
    }
}

class UnderflowException extends Exception {
    public UnderflowException(String message) {
        super(message);
    }
}

interface QueueImpl {
    void insert(int item) throws OverflowException;
    int delete() throws UnderflowException;
    void display();
}

class QueueDemo implements QueueImpl {
    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private static final int MAX_SIZE = 10;

    public QueueDemo() {
        queue = new int[MAX_SIZE];
        front = -1;
        rear = -1;
        size = 0;
    }

    public void insert(int item) throws OverflowException {
        if (size == MAX_SIZE) {
            throw new OverflowException("Queue overflow");
        }
        if (front == -1) {
            front = 0;
        }
        rear = (rear + 1) % MAX_SIZE;
        queue[rear] = item;
        size++;
    }

    public int delete() throws UnderflowException {
        if (size == 0) {
            throw new UnderflowException("Queue underflow");
        }
        int item = queue[front];
        front = (front + 1) % MAX_SIZE;
        size--;
        if (size == 0) {
            front = -1;
            rear = -1;
        }
        return item;
    }

    public void display() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue elements: ");
        int i = front;
        for (int count = 0; count < size; count++) {
            System.out.print(queue[i] + " ");
            i = (i + 1) % MAX_SIZE;
        }
        System.out.println();
    }
}

public class A19L5P1 {
    public static void main(String[] args) {
        QueueDemo q = new QueueDemo();

        try {
            for (int i = 1; i <= 10; i++) {
                q.insert(i);
            }
            q.display(); // Should show 1 to 10

            // Overflow
            q.insert(11); // Should throw exception
        } catch (OverflowException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            for (int i = 0; i < 10; i++) {
                System.out.println("Deleted: " + q.delete());
            }
            q.display(); // Empty

            // Underflow
            q.delete(); // Should throw exception
        } catch (UnderflowException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            q.insert(100);
            q.insert(200);
            q.display(); // 100 200
            System.out.println("Deleted: " + q.delete()); // 100
            q.display(); // 200
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}