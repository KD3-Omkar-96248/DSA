public class Employee 
{
    private int empid;
    private String name;
    private float salary;

    public Employee(int empid, String name, float salary) 
    {
        this.empid = empid;
        this.name = name;
        this.salary = salary;
    }

    public int getEmpid() 
    {
        return empid;
    }

    public String getName() 
    {
        return name;
    }

    public float getSalary() 
    {
        return salary;
    }

    public void setSalary(float salary) 
    {
        this.salary = salary;
    }

    @Override
    public String toString() 
    {
        return "Employee [Empid=" + empid + ", Name=" + name + ", Salary=" + salary + "]";
    }
}
