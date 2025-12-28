package model;

public abstract class Human {

    protected int age;
    protected String name;
    protected boolean male;

    public Human(int age, String name, boolean male) {
        this.age = age;
        this.name = name;
        this.male = male;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void introduce() {
        System.out.println("My name is " + name);
    }

    public abstract String getRole();
}
