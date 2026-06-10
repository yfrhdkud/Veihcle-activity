abstract class Vehicle{
    private String make;
    private String model;
    private int year;

    public Vehicle(String make, String model, int year){
        this.make = make;
        this.model = model;
        this. year = year;
    }

    public abstract void drive();
}

class Car extends Vehicle{
    private int numDoors;

    public Car(String make, String model, int year, int numDoors){
        super(make, model, year);
        this.numDoors = numDoors;
    }

    @Override
    public void drive(){
        System.out.println("Driving car.");
    }

    public int getNumDoors(){
       return numDoors; 
    }
}

class Truck extends Vehicle{
    private int payLoadCapacity;

    public Truck(String make, String model, int year, int payLoadCapacity){
        super(make, model, year);
        this.payLoadCapacity = payLoadCapacity;
    }

    @Override
    public void drive(){
        System.out.println("Driving truck.");
    }

    public int getPayLoadCapacity(){
       return payLoadCapacity; 
    }
}

public class Main{
    public static void main(String[] args){
        Vehicle car = new Car("Toyota", "Camry", 2023, 4);
        Vehicle truck = new Truck("Ford", "F-150", 2023, 2000);

        car.drive();
        truck.drive();
    }
}

