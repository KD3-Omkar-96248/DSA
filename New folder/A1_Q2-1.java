package com.dsa;

public class Main
{
	Node head;
	void insertAtEnd(int data)
	{
		Node newNode = new Node(data);
		
		if(head == null)
		{
			head = newNode;
			return;
		}
		Node temp = head;
		while(temp.next != null)
		{
			temp = temp.next;
		}
		temp.next = newNode;
	}
	
	void insertAfter (int key, int newData)
	{
		Node temp = head;
		
		while (temp != null && temp.data != key)
		{
			temp = temp.next;
		}
		if (temp == null)
		{
			System.out.println("Data not found!");
			return;
		}
		 Node newNode = new Node(newData);
		 newNode.next = temp.next;
		 temp.next = newNode;
	}
	
	void insertBefore(int key, int newData)
	{
		if (head == null)
		{
			System.out.println("List is empty");
			return;
		}
		
		if(head.data == key)
		{
			Node newNode = new Node(newData);
			newNode.next = head;
			head = newNode;
			return;
		}
		
		Node temp = head;

        while (temp.next != null && temp.next.data != key) 
        {
            temp = temp.next;
        }

        if (temp.next == null) 
        {
            System.out.println("Data not found");
            return;
        }

        Node newNode = new Node(newData);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    void display() 
    {
        Node temp = head;

        while (temp != null) 
        {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) 
    {

        Main list = new Main();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        System.out.println("Original List:");
        list.display();

        list.insertAfter(20, 25);
        System.out.println("After inserting 25 after 20:");
        list.display();

        list.insertBefore(30, 28);
        System.out.println("After inserting 28 before 30:");
        list.display();
    }
}