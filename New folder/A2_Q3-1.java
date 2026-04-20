public class QueueUsingLinkedList
{
    private Node front;
    private Node rear;

    public QueueUsingLinkedList() 
    {
        front = null;
        rear = null;
    }

    private static class Node 
    {
        int data;
        Node next;

        public Node(int data) 
        {
            this.data = data;
            this.next = null;
        }
    }

    public void enqueue(int data)
    {
        Node newNode = new Node(data);
        if (rear == null)
        {
            front = newNode;
            rear = newNode;
        } 
        else 
        {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public int dequeue() 
    {
        if (front == null) 
        {
            throw new RuntimeException("Queue is empty");
        }
        int data = front.data;
        front = front.next;
        if (front == null) 
        {
            rear = null;
        }
        return data;
    }

    public int peek() 
    {
        if (front == null) 
        {
            throw new RuntimeException("Queue is empty");
        }
        return front.data;
    }

    public boolean isEmpty() 
    {
        return front == null;
    }
}