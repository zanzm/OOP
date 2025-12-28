package model;

import interfaces.ILearnable;

public final class Student extends Human implements ILearnable {

    private String major;
    private float gpa;

    public final String university = "Global University";

    public Student(int age, String name, boolean male, String major, float gpa) {
        super(age, name, male);
        this.major = major;
        this.gpa = gpa;
    }

    public float getGpa() {
        return gpa;
    }

    @Override
    public void study() {
        System.out.println(name + " is studying " + major);
    }

    @Override
    public String getField() {
        return major;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public final void showUniversity() {
        System.out.println(university);
    }
}
