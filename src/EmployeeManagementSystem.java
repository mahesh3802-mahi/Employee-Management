import java.util.*;
public class EmployeeManagementSystem {		    
		    static class Employee {
		        int id;
		        String name;
		        double salary;

		        Employee(int id, String name, double salary) {
		            this.id = id;
		            this.name = name;
		            this.salary = salary;
		        }

		        void display() {
		            System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
		        }
		    }

		    static ArrayList<Employee> empList = new ArrayList<>();
		    static Scanner sc = new Scanner(System.in);


		    public static void addEmployee() {
		        System.out.print("Enter ID: ");
		        int id = sc.nextInt();
		        sc.nextLine();

		        System.out.print("Enter Name: ");
		        String name = sc.nextLine();

		        System.out.print("Enter Salary: ");
		        double salary = sc.nextDouble();

		        empList.add(new Employee(id, name, salary));
		        System.out.println("Employee Added Successfully!");
		    }
		    public static void displayEmployees() {
		        if (empList.isEmpty()) {
		            System.out.println("No employees found.");
		            return;
		        }

		        for (Employee e : empList) {
		            e.display();
		        }
		    }
		    public static void modifyEmployee() {
		        System.out.print("Enter Employee ID to modify: ");
		        int id = sc.nextInt();

		        for (Employee e : empList) {
		            if (e.id == id) {
		                sc.nextLine();
		                System.out.print("Enter New Name: ");
		                e.name = sc.nextLine();

		                System.out.print("Enter New Salary: ");
		                e.salary = sc.nextDouble();

		                System.out.println("Employee Updated Successfully!");
		                return;
		            }
		        }
		        System.out.println("Employee Not Found!");
		    }
		    public static void deleteEmployee() {
		        System.out.print("Enter Employee ID to delete: ");
		        int id = sc.nextInt();

		        Iterator<Employee> it = empList.iterator();

		        while (it.hasNext()) {
		            Employee e = it.next();
		            if (e.id == id) {
		                it.remove();
		                System.out.println("Employee Deleted Successfully!");
		                return;
		            }
		        }
		        System.out.println("Employee Not Found!");
		    }

		    public static void main(String[] args) {
		        int choice;

		        do {
		            System.out.println("\n--- Employee Management System ---");
		            System.out.println("1. Add Employee");
		            System.out.println("2. Display Employees");
		            System.out.println("3. Modify Employee");
		            System.out.println("4. Delete Employee");
		            System.out.println("5. Exit");
		            System.out.print("Enter choice: ");

		            choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    addEmployee();
		                    break;
		                case 2:
		                    displayEmployees();
		                    break;
		                case 3:
		                    modifyEmployee();
		                    break;
		                case 4:
		                    deleteEmployee();
		                    break;
		                case 5:
		                    System.out.println("Exiting...");
		                    break;
		                default:
		                    System.out.println("Invalid choice!");
		            }

		        } while (choice != 5);
		    }
		}
