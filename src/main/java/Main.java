import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Employee employee = new Employee(25, "John", true,
                "Tester", 2000f);

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student age: ");
        int age = scanner.nextInt();

        System.out.print("Is student male? (true/false): ");
        boolean isMale = scanner.nextBoolean();

        scanner.nextLine();

        System.out.print("Enter student major: ");
        String major = scanner.nextLine();

        System.out.print("Enter student GPA: ");
        float gpa = scanner.nextFloat();

        Student student = new Student(age, name, isMale, major, gpa);


        employee.setSalary(2500f);
        System.out.println("Employee salary: " + employee.getSalary());

        student.setGpa(4.0f);
        System.out.println("Student GPA: " + student.getGpa());


        employee.introduce();
        System.out.println("Role: " + employee.getRole());
        System.out.println("Company: " + Employee.companyName);

        student.introduce();
        System.out.println("Role: " + student.getRole());

        scanner.close();
    }
}
