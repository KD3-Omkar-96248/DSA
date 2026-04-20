public class StackUsingLinkedList
{
    private Node head;

    public StackUsingLinkedList() 
    {
        head = null;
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

    public void push(int data)
    {
        Node newNode = new Node(data);
        if (head == null) 
        {
            head = newNode;
        } 
        else 
        {
            newNode.next = head;
            head = newNode;
        }
    }

    public int pop() 
    {
        if (head == null) 
        {
            throw new RuntimeException("Stack is empty");
        }
        
        int data = head.data;
        head = head.next;
        return data;
    }

    public int peek() 
    {
        if (head == null) 
        {
            throw new RuntimeException("Stack is empty");
        }
        return head.data;
    }

    public boolean isEmpty() 
    {
        return head == null;
    }
}