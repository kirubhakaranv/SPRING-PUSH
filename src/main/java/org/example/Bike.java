package org.example;

public class Bike {
    private int age;
    private int  roll;
    public int getAge(){
        return age;
    }
//    public Bike(int age) {
//        this.age = age;
//
//    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    public void setAge(int age){
        this.age=age;
    }

    public void ride(){
        System.out.println("Bike started");
    }
    private Engine engine;


    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }
    private Vehicle v;

    public Vehicle getV() {
        return v;
    }

    public void setV(Vehicle v) {
        this.v = v;
    }

    //Engine engine =new Engine();
    public void work(){
        v.move();
    }
    public Bike(int age, int roll, Vehicle v) {
        this.age = age;
        this.roll = roll;
        this.v = v;
        System.out.println("Bike started");
        System.out.println("Age = " + age);
        System.out.println("Roll = " + roll);
    }



}
