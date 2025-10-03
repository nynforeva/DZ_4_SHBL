import java.util.Scanner;

interface IVehicle {
    void drive();
    void refuel();
}

class Car implements IVehicle {
    private String brand;
    private String model;
    private String fuelType;
    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }
    public void drive() { System.out.println("Автомобиль " + brand + " " + model + " едет"); }
    public void refuel() { System.out.println("Автомобиль заправлен топливом: " + fuelType); }
}

class Motorcycle implements IVehicle {
    private String type;
    private int engineVolume;
    public Motorcycle(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }
    public void drive() { System.out.println("Мотоцикл " + type + " с объемом " + engineVolume + "cc едет"); }
    public void refuel() { System.out.println("Мотоцикл заправлен бензином"); }
}

class Truck implements IVehicle {
    private double capacity;
    private int axles;
    public Truck(double capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }
    public void drive() { System.out.println("Грузовик грузоподъемностью " + capacity + " тонн и " + axles + " осями едет"); }
    public void refuel() { System.out.println("Грузовик заправлен дизельным топливом"); }
}

class Bus implements IVehicle {
    private int seats;
    private String route;
    public Bus(int seats, String route) {
        this.seats = seats;
        this.route = route;
    }
    public void drive() { System.out.println("Автобус с " + seats + " местами движется по маршруту " + route); }
    public void refuel() { System.out.println("Автобус заправлен газом"); }
}

abstract class VehicleFactory {
    public abstract IVehicle createVehicle(Scanner sc);
}

class CarFactory extends VehicleFactory {
    public IVehicle createVehicle(Scanner sc) {
        System.out.print("Введите марку: ");
        String brand = sc.nextLine();
        System.out.print("Введите модель: ");
        String model = sc.nextLine();
        System.out.print("Введите тип топлива: ");
        String fuel = sc.nextLine();
        return new Car(brand, model, fuel);
    }
}

class MotorcycleFactory extends VehicleFactory {
    public IVehicle createVehicle(Scanner sc) {
        System.out.print("Введите тип мотоцикла (спортивный/туристический): ");
        String type = sc.nextLine();
        System.out.print("Введите объем двигателя: ");
        int volume = Integer.parseInt(sc.nextLine());
        return new Motorcycle(type, volume);
    }
}

class TruckFactory extends VehicleFactory {
    public IVehicle createVehicle(Scanner sc) {
        System.out.print("Введите грузоподъемность (тонн): ");
        double cap = Double.parseDouble(sc.nextLine());
        System.out.print("Введите количество осей: ");
        int axles = Integer.parseInt(sc.nextLine());
        return new Truck(cap, axles);
    }
}

class BusFactory extends VehicleFactory {
    public IVehicle createVehicle(Scanner sc) {
        System.out.print("Введите количество мест: ");
        int seats = Integer.parseInt(sc.nextLine());
        System.out.print("Введите маршрут: ");
        String route = sc.nextLine();
        return new Bus(seats, route);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Выберите транспорт (car, motorcycle, truck, bus): ");
        String choice = sc.nextLine().toLowerCase();
        VehicleFactory factory;
        switch (choice) {
            case "car": factory = new CarFactory(); break;
            case "motorcycle": factory = new MotorcycleFactory(); break;
            case "truck": factory = new TruckFactory(); break;
            case "bus": factory = new BusFactory(); break;
            default: System.out.println("Неизвестный тип транспорта"); return;
        }
        IVehicle vehicle = factory.createVehicle(sc);
        vehicle.drive();
        vehicle.refuel();
    }
}
