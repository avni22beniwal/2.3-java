import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.util.Comparator;

// ---------- Employee Class ----------
class Employee {
    String name;
    int age;
    double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Salary: " + salary;
    }
}

// ---------- Student Class ----------
class Student {
    String name;
    double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " (" + marks + ")";
    }
}

// ---------- Product Class ----------
class Product {
    String name;
    double price;
    String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String toString() {
        return name + " - " + category + " - " + price;
    }
}

// ---------- Main Class ----------
public class LambdaStreamDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Lambda & Stream Operations Menu =====");
            System.out.println("1. Sort Employees using Lambda");
            System.out.println("2. Filter & Sort Students using Streams");
            System.out.println("3. Product Dataset Operations (Streams)");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    sortEmployees();
                    break;
                case 2:
                    filterSortStudents();
                    break;
                case 3:
                    productStreamOperations();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }

    // ---------- Part (a): Employee Sorting ----------
    private static void sortEmployees() {
        List<Employee> employees = Arrays.asList(
                new Employee("Avni", 24, 50000),
                new Employee("Rahul", 30, 70000),
                new Employee("Sneha", 22, 45000),
                new Employee("Karan", 28, 60000)
        );

        System.out.println("\nOriginal List:");
        employees.forEach(System.out::println);

        System.out.println("\nSorted by Name:");
        employees.stream()
                .sorted((e1, e2) -> e1.name.compareTo(e2.name))
                .forEach(System.out::println);

        System.out.println("\nSorted by Age:");
        employees.stream()
                .sorted((e1, e2) -> Integer.compare(e1.age, e2.age))
                .forEach(System.out::println);

        System.out.println("\nSorted by Salary (Descending):");
        employees.stream()
                .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary))
                .forEach(System.out::println);
    }

    // ---------- Part (b): Filtering & Sorting Students ----------
    private static void filterSortStudents() {
        List<Student> students = Arrays.asList(
                new Student("Avni", 85),
                new Student("Rahul", 72),
                new Student("Sneha", 91),
                new Student("Karan", 65),
                new Student("Meera", 78)
        );

        System.out.println("\nAll Students:");
        students.forEach(System.out::println);

        System.out.println("\nStudents scoring above 75%, sorted by marks:");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted((s1, s2) -> Double.compare(s1.marks, s2.marks))
                .map(s -> s.name + " (" + s.marks + ")")
                .forEach(System.out::println);
    }

    // ---------- Part (c): Product Stream Operations ----------
    private static void productStreamOperations() {
        List<Product> products = Arrays.asList(
                new Product("Laptop", 80000, "Electronics"),
                new Product("Phone", 60000, "Electronics"),
                new Product("Shirt", 1500, "Clothing"),
                new Product("Jeans", 2500, "Clothing"),
                new Product("Washing Machine", 40000, "Appliances"),
                new Product("Fridge", 50000, "Appliances")
        );

        System.out.println("\nAll Products:");
        products.forEach(System.out::println);

        // Group by category
        System.out.println("\nGrouped by Category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, list) -> {
            System.out.println(cat + ": " + list);
        });

        // Most expensive product in each category
        System.out.println("\nMost Expensive Product in each Category:");
        Map<String, Optional<Product>> maxByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));
        maxByCategory.forEach((cat, prod) -> 
            System.out.println(cat + ": " + prod.get())
        );

        // Average price of all products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of all Products: " + avgPrice);
    }
}
