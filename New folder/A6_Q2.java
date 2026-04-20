package com.sunbeam;

import java.util.Scanner;

public class Main 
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

    // Insert into BST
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

    // Find minimum value node
    Node findMin(Node root) 
    {
        while (root.left != null)
            root = root.left;
        return root;
    }

    // Find inorder successor
    Node findSuccessor(Node root, int key) 
    {
        Node successor = null;

        while (root != null) 
        {

            if (key < root.data) 
            {
                successor = root;
                root = root.left;
            }
            else if (key > root.data) 
            {
                root = root.right;
            } 
            else 
            {
                // Node found
                if (root.right != null)
                    return findMin(root.right);
                break;
            }
        }
        return successor;
    }

    // Inorder traversal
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
        Main tree = new Main();

        int choice;

        do 
        {
            System.out.println("\n--- BST MENU ---");
            System.out.println("1. Insert Node");
            System.out.println("2. Display (Inorder)");
            System.out.println("3. Find Inorder Successor");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) 
            {

                case 1:
                    System.out.print("Enter value: ");
                    int val = sc.nextInt();
                    tree.root = tree.insert(tree.root, val);
                    break;

                case 2:
                    System.out.print("BST: ");
                    tree.inorder(tree.root);
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Enter node value: ");
                    int key = sc.nextInt();

                    Node succ = tree.findSuccessor(tree.root, key);

                    if (succ != null)
                        System.out.println("Successor = " + succ.data);
                    else
                        System.out.println("No successor found");
                    break;

                case 0:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }
}