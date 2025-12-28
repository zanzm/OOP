package client;

import model.Employee;
import model.Human;
import model.Student;
import interfaces.ILearnable;

public class Main {
    public static void main(String[] args) {

        Employee h1 = new Employee(35, "Alex", true, "Engineer", 4000f);
        Human h2 = new Student(20, "Maria", false, "Computer Science", 3.8f);

        ILearnable l1 = (ILearnable) h2;

        h1.introduce();
        h2.introduce();

        l1.study();
        h1.study();

        h1.work();
        System.out.println(h1.getIncome());
    }
}
