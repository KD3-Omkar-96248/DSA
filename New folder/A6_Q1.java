package com.sunbeam;

import java.util.Scanner;

class Program 
{
	static class Node 
    {
        int data;
        Node left, right;

        Node(int data) 
        {
            this.data = data;
            left = right = null;
        }
    }

    Node root;

    // Insert node
    Node insert(Node root, int data) 
    {
        if (root == null)
            return new Node(data);

        if (data < root.data)
            root.left = insert(root.left, data);
        else if (data > root.data)
            root.right = insert(root.right, data);

        return root;
    }

    // Find level
    int findLevel(Node root, int key)
    {
        int level = 0;

        while (root != null) 
        {
            if (root.data == key)
                return level;
            else if (key < root.data)
                root = root.left;
            else
                root = root.right;

            level++;
        }
        return -1;
    }

    // Inorder traversal (for display)
    void inorder(Node root) 
    {
        if (root != null) 
        {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Program tree = new Program();

        int choice;

        do 
        {
            System.out.println("\n--- BST MENU ---");
            System.out.println("1. Insert Node");
            System.out.println("2. Display (Inorder)");
            System.out.println("3. Find Level of Node");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) 
            {

                case 1:
                    System.out.print("Enter value to insert: ");
                    int val = sc.nextInt();
                    tree.root = tree.insert(tree.root, val);
                    break;

                case 2:
                    System.out.print("BST (Inorder): ");
                    tree.inorder(tree.root);
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Enter value to find level: ");
                    int key = sc.nextInt();
                    int level = tree.findLevel(tree.root, key);

                    if (level != -1)
                        System.out.println("Level of node " + key + " is: " + level);
                    else
                        System.out.println("Node not found");
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        }
        while (choice != 0);

        sc.close();
    }
}