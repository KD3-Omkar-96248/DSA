package com.sunbeam;

public class LinkedList 
{
	private Node head;
	
	public LinkedList ()
	{
		this.head = null;
	}
	public void insertAtEnd (int data)
	{
		Node newNode = new Node (data);
		if (head == null)
		{
			head = newNode;
		}
		else
		{
			Node temp = head;
			while (temp.next != null)
			{
				temp = temp.next;
			}
			temp.next = newNode;
		}
	}
	
	public void deleteAtPosition (int Position)
	{
		if (head == null || Position < 1)
		{
			System.out.println("invalid Position");
			return;
		}
		Node temp = head;
		for (int i = 1; temp != null && i < Position - 1; i++)
		{
			temp = temp.next;
		}
		if (temp == null || temp.next == null)
		{
			System.out.println("Please Check the Correct Option");
			return;
		}
		temp.next = temp.next.next;
	}
	
	public void display ()
	{
		if (head == null)
		{
			System.out.println("List is empty");
			return;
		}
		Node temp = head;
		System.out.print("Linked List: ");
		
        while (temp != null)
        {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public LinkedList deepCopy() 
    {
        LinkedList copy = new LinkedList();
        Node temp = this.head;
        while (temp != null) 
        {
            copy.insertAtEnd(temp.data);
            temp = temp.next;
        }
        return copy;
    }

    public Node getHead() 
    {
        return head;
    }
    
    public void setHead(Node head) 
    {
        this.head = head;
    }
}
