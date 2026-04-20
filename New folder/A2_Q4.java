public class Main1 {
    // Inner class for Node
    private class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public void CircularLinkedList() {
        this.head = null;
    }

    // Method to add at a specific position
    public void addAtPosition(int data, int position) {
        Node newNode = new Node(data);
        if (head == null) {
            if (position == 1) {
                head = newNode;
                newNode.next = head;
            } else {
                System.out.println("Position out of bounds");
            }
            return;
        }

        if (position == 1) {
            // Insert at beginning
            Node temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            newNode.next = head;
            temp.next = newNode;
            head = newNode;
        } else {
            Node current = head;
            int count = 1;
            while (count < position - 1 && current.next != head) {
                current = current.next;
                count++;
            }
            if (count != position - 1) {
                System.out.println("Position out of bounds");
                return;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        System.out.println("Node added at position " + position);
    }

    // Method to delete from a specific position
    public void deleteAtPosition(int position) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (position == 1) {
            if (head.next == head) {
                head = null;
            } else {
                Node temp = head;
                while (temp.next != head) {
                    temp = temp.next;
                }
                temp.next = head.next;
                head = head.next;
            }
            System.out.println("Node deleted at position " + position);
            return;
        }

        Node current = head;
        int count = 1;
        while (count < position - 1 && current.next != head) {
            current = current.next;
            count++;
        }
        if (current.next == head || count != position - 1) {
            System.out.println("Position out of bounds");
            return;
        }

        current.next = current.next.next;
        System.out.println("Node deleted at position " + position);
    }

    // Method to display the list
    public void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(back to head)");
    }
}