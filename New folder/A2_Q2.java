import java.util.Scanner;

public class EmployeeLinkedList 
{
    private Node head;
    private int count;

    private class Node 
    {
        Employee data;
        Node next;

        public Node(Employee data) 
        {
            this.data = data;
            this.next = null;
        }
    }

    public EmployeeLinkedList() 
    {
        this.head = null;
        this.count = 0;
    }

    public void add(Employee employee) 
    {
        Node newNode = new Node(employee);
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
        count++;
    }

    public void display() 
    {
        Node temp = head;
        while (temp != null) 
        {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public void menu() 
    {
        Scanner scanner = new Scanner(System.in);
        
        while (true) 
        {
            System.out.println("\nEmployee Link List Menu");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employee");
            System.out.println("3. Update Salary");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); 

            switch (option) 
            {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int empid = scanner.nextInt();
                    System.out.print("Enter Employee Name: ");
                    String name = scanner.next();
                    System.out.print("Enter Employee Salary: ");
                    float salary = scanner.nextFloat();
                    Employee employee = new Employee(empid, name, salary);
                    add(employee);
                    break;
                case 2:
                    display();
                    break;
                case 3:
                    System.out.print("Enter Employee ID to update Salary: ");
                    empid = scanner.nextInt();
                    System.out.print("Enter new Salary: ");
                    salary = scanner.nextFloat();
                    Node temp = head;
                    
                    while (temp != null) 
                    {
                        if (temp.data.getEmpid() == empid) 
                        {
                            temp.data.setSalary(salary);
                            break;
                        }
                        temp = temp.next;
                    }
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option. Please choose a valid option.");
            }
        }
    }

    public static void main(String[] args) 
    {
        EmployeeLinkedList linkedList = new EmployeeLinkedList();
        linkedList.menu();
    }
}