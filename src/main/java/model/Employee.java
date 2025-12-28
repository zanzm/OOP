package model;

import interfaces.ILearnable;
import interfaces.IWorkable;

public class Employee extends Human implements ILearnable, IWorkable {

    private String position;
    private float salary;

    public static String company = "TechCorp";

    public Employee(int age, String name, boolean male, String position, float salary) {
        super(age, name, male);
        this.position = position;
        this.salary = salary;
    }

    @Override
    public void study() {
        System.out.println(name + " is improving professional skills");
    }

    @Override
    public String getField() {
        return position;
    }

    @Override
    public void work() {
        System.out.println(name + " works as " + position);
    }

    @Override
    public float getIncome() {
        return salary;
    }

    @Override
    public String getRole() {
        return "Employee";
    }
}
