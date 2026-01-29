package Encapsulation;

class empInfo{
	private int id;
    private String name;
    private double salary;
    
    public void setId(int empId) {
        id=empId;
    }

    public void setName(String empName) {
        name=empName;
    }

    public void setSalary(double empSalary) {
        if (empSalary>0) {
            salary=empSalary;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}
public class Employee {
    
    public static void main(String[] args) {

        empInfo emp=new empInfo();
        emp.setId(50045671);
        emp.setName("Jasjot Singh Walia");
        emp.setSalary(20000);

        System.out.println("Employee ID: "+emp.getId());
        System.out.println("Employee Name: "+emp.getName());
        System.out.println("Employee Salary: "+emp.getSalary());
    }
}