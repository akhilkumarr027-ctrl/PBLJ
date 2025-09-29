import java.io.*;
import java.util.*;

// ======================= Part B: Student Class =======================
class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

// ======================= Part C: Employee Class =======================
class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + salary;
    }

    static Employee fromString(String line) {
        String[] parts = line.split(",");
        return new Employee(Integer.parseInt(parts[0]), parts[1], Double.parseDouble(parts[2]));
    }
}

// ======================= Main Class =======================
public class CombinedProgram {
    static final String EMP_FILE = "employees.txt";
    static final String STUD_FILE = "student.ser";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Sum of Integers (Autoboxing & Unboxing)");
            System.out.println("2. Serialization & Deserialization of Student");
            System.out.println("3. Employee Management System (File Handling)");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    partA();
                    break;
                case 2:
                    partB();
                    break;
                case 3:
                    partC(sc);
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }

    // ------------------- Part A -------------------
    static void partA() {
        Integer num1 = 10; // Autoboxing
        Integer num2 = 20;
        Integer num3 = 30;

        int sum = num1 + num2 + num3; // Unboxing
        System.out.println("Sum of integers = " + sum);
    }

    // ------------------- Part B -------------------
    static void partB() {
        // Serialize
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(STUD_FILE))) {
            Student s1 = new Student(101, "Alice");
            out.writeObject(s1);
            System.out.println("Student object serialized.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(STUD_FILE))) {
            Student s2 = (Student) in.readObject();
            System.out.println("Student object deserialized.");
            System.out.println("ID: " + s2.id + ", Name: " + s2.name);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // ------------------- Part C -------------------
    static void partC(Scanner sc) {
        int option;
        do {
            System.out.println("\n=== Employee Management ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter choice: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    addEmployee(sc);
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (option != 3);
    }

    static void addEmployee(Scanner sc) {
        try (FileWriter fw = new FileWriter(EMP_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            Employee emp = new Employee(id, name, salary);
            bw.write(emp.toString());
            bw.newLine();
            System.out.println("Employee added successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static void viewEmployees() {
        try (BufferedReader br = new BufferedReader(new FileReader(EMP_FILE))) {
            String line;
            System.out.println("\n--- Employee List ---");
            while ((line = br.readLine()) != null) {
                Employee emp = Employee.fromString(line);
                System.out.println("ID: " + emp.id + ", Name: " + emp.name + ", Salary: " + emp.salary);
            }
        } catch (IOException e) {
            System.out.println("No employees found or error reading file.");
        }
    }
}
