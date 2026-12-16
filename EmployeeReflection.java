import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

class Employee {
    private int employeeId;
    private String employeeName;
    private double salary;

    public Employee() {
        this(101, "Arun", 35000.0);
    }

    public Employee(int employeeId, String employeeName, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Salary        : " + salary);
    }

    public double calculateAnnualSalary() {
        return salary * 12;
    }

    public void updateSalary(double newSalary) {
        salary = newSalary;
    }
}

public class EmployeeReflection {
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.displayDetails();

        Class<?> employeeClass = employee.getClass();

        System.out.println("\\n===== OBJECT REFLECTION =====");
        System.out.println("Class Name: " + employeeClass.getName());

        System.out.println("\\nFields:");
        Field[] fields = employeeClass.getDeclaredFields();
        for (Field field : fields) {
            System.out.println(field.getType().getSimpleName() + " " + field.getName());
        }

        System.out.println("\\nConstructors:");
        Constructor<?>[] constructors = employeeClass.getDeclaredConstructors();
        for (Constructor<?> constructor : constructors) {
            System.out.println(constructor);
        }

        System.out.println("\\nMethods:");
        Method[] methods = employeeClass.getDeclaredMethods();
        for (Method method : methods) {
            System.out.println(method.getName());
        }

        System.out.println("\\nAnnual Salary: " + employee.calculateAnnualSalary());
    }
}
