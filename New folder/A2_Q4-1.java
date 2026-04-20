import java.util.Scanner;

public class Testing 
{
    public static void main(String[] args)
    {
        Main1 list = new Main1();
        Scanner sc = new Scanner(System.in);
        int choice, data, position;

        while (true) 
        {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Add node at position");
            System.out.println("2. Delete node at position");
            System.out.println("3. Display list");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) 
            {
                case 1:
                    System.out.print("Enter data to add: ");
                    data = sc.nextInt();
                    System.out.print("Enter position to insert at: ");
                    position = sc.nextInt();
                    list.addAtPosition(data, position);
                    break;
                case 2:
                    System.out.print("Enter position to delete from: ");
                    position = sc.nextInt();
                    list.deleteAtPosition(position);
                    break;
                case 3:
                    list.display();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }
}