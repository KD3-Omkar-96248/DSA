package com.sunbeam;

import java.util.Scanner;
import java.util.Stack;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        LinkedList list = new LinkedList();

        Stack <LinkedList> undoStack = new Stack<>();
        Stack <LinkedList> redoStack = new Stack<>();

        int undoLimit = 5;

        undoStack.push(list.deepCopy());

        while (true) 
        {
            System.out.println("\n---------Menu-Driven--------");
            System.out.println("1. Insert at End");
            System.out.println("2. Delete at Position");
            System.out.println("3. Display List");
            System.out.println("4. Undo");
            System.out.println("5. Redo");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter data to insert: ");
                    int data = sc.nextInt();
                    if (undoStack.size() >= undoLimit) 
                    {
                        undoStack.remove(0);
                    }
                    undoStack.push(list.deepCopy());
                    redoStack.clear();

                    list.insertAtEnd(data);
                    break;

                case 2:
                    System.out.print("Enter position to delete: ");
                    int position = sc.nextInt();
                    if (undoStack.size() >= undoLimit) 
                    {
                        undoStack.remove(0);
                    }
                    undoStack.push(list.deepCopy());
                    redoStack.clear();

                    list.deleteAtPosition(position);
                    break;

                case 3:
                    list.display();
                    break;

                case 4:
                    if (!undoStack.isEmpty()) 
                    {
                        redoStack.push(list.deepCopy());
                        list.setHead(undoStack.pop().getHead());
                        System.out.println("Undo performed.");
                    } 
                    else 
                    {
                        System.out.println("Nothing to undo.");
                    }
                    break;

                case 5:
                    if (!redoStack.isEmpty()) 
                    {
                        undoStack.push(list.deepCopy());
                        list.setHead(redoStack.pop().getHead());
                        System.out.println("Redo performed.");
                    } 
                    else 
                    {
                        System.out.println("Nothing to redo.");
                    }
                    break;

                case 6:
                    System.out.println("Exited");
                    sc.close();
                    System.exit(0);
                    
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
