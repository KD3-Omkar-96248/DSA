import java.util.Scanner;

public class Main 
{
    static class CircularLinkedList 
    {
        private Node tail; 

        public CircularLinkedList() 
        {
            this.tail = null;
        }

        public boolean isEmpty() 
        {
            return tail == null;
        }

        public void insertAtEnd(int data) 
        {
            Node newNode = new Node(data);
            if (isEmpty()) 
            {
                tail = newNode;
                tail.next = tail; 
            }
            else 
            {
                newNode.next = tail.next;
                tail.next = newNode;
                tail = newNode;
            }
        }

        public void insertAtBeginning(int data) 
        {
            Node newNode = new Node(data);
            if (isEmpty()) 
            {
                tail = newNode;
                tail.next = tail;
            }
            else 
            {
                newNode.next = tail.next; 
                tail.next = newNode;
            }
        }

        public void deleteFromBeginning() 
        {
            if (isEmpty()) 
            {
                System.out.println("List is empty");
                return;
            }
            if (tail.next == tail)
            { 
                tail = null;
            }
            else 
            {
                tail.next = tail.next.next;
            }
        }

        public void deleteFromEnd() 
        {
            if (isEmpty()) 
            {
                System.out.println("List is empty");
                return;
            }
            if (tail.next == tail) 
            { 
                tail = null;
            }
            else
            {
                Node current = tail.next;
                while (current.next != tail)
                {
                    current = current.next;
                }
                current.next = tail.next; 
                tail = current;
            }
        }

        public void display() 
        {
            if (isEmpty()) 
            {
                System.out.println("List is empty");
                return;
            }
            Node current = tail.next; 
            do 
            {
                System.out.print(current.data + " -> ");
                current = current.next;
            } 
            while (current != tail.next);
            System.out.println("(back to head)");
        }
    }

    public static void main(String[] args) 
    {
        CircularLinkedList list = new CircularLinkedList();
        Scanner sc = new Scanner(System.in);
        int choice, value;

        while (true) 
        {
            System.out.println("\nMenu:");
            System.out.println("1. Insert at End");
            System.out.println("2. Insert at Beginning");
            System.out.println("3. Delete from Beginning");
            System.out.println("4. Delete from End");
            System.out.println("5. Display");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) 
            {
                case 1:
                    System.out.print("Enter value to insert at end: ");
                    value = sc.nextInt();
                    list.insertAtEnd(value);
                    break;
                case 2:
                    System.out.print("Enter value to insert at beginning: ");
                    value = sc.nextInt();
                    list.insertAtBeginning(value);
                    break;
                case 3:
                    list.deleteFromBeginning();
                  
                    break;
                case 4:
                    list.deleteFromEnd();
                   
                    break;
                case 5:
                    list.display();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}