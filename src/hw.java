import java.util.Scanner;

interface IVehicle {
    void drive();
    void refuel();
}

class Car implements IVehicle {
    String brand;
    String fuel;

    Car(String brand, String fuel) {
        this.brand = brand;
        this.fuel = fuel;
    }

    public void drive() {
        System.out.println("Машина " + brand + " едет");
    }

    public void refuel() {
        System.out.println("Заправка: " + fuel);
    }
}

class Motorcycle implements IVehicle {
    String type;

    Motorcycle(String type) {
        this.type = type;
    }

    public void drive() {
        System.out.println("Мотоцикл " + type + " едет");
    }

    public void refuel() {
        System.out.println("Заправка мотоцикла");
    }
}

class Truck implements IVehicle {
    int load;

    Truck(int load) {
        this.load = load;
    }

    public void drive() {
        System.out.println("Грузовик везет " + load + " кг");
    }

    public void refuel() {
        System.out.println("Заправка грузовика");
    }
}

class Electro implements IVehicle {
    int charge;

    Electro(int charge) {
        this.charge = charge;
    }

    public void drive() {
        System.out.println("Самокат с " + charge + "% едет");
    }

    public void refuel() {
        System.out.println("Зарядка электросамоката");
    }
}

abstract class VehicleFactory {
    abstract IVehicle createVehicle();
}

class CarFactory extends VehicleFactory {
    String brand;
    String fuel;

    CarFactory(String brand, String fuel) {
        this.brand = brand;
        this.fuel = fuel;
    }

    IVehicle createVehicle() {
        return new Car(brand, fuel);
    }
}

class MotorcycleFactory extends VehicleFactory {
    String type;

    MotorcycleFactory(String type) {
        this.type = type;
    }

    IVehicle createVehicle() {
        return new Motorcycle(type);
    }
}

class TruckFactory extends VehicleFactory {
    int load;

    TruckFactory(int load) {
        this.load = load;
    }

    IVehicle createVehicle() {
        return new Truck(load);
    }
}

class ElectroFactory extends VehicleFactory {
    int charge;

    ElectroFactory(int charge) {
        this.charge = charge;
    }

    IVehicle createVehicle() {
        return new Electro(charge);
    }
}

public class hw {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Введите цифру");
        System.out.println("1 - Машина");
        System.out.println("2 - Мотоцикл");
        System.out.println("3 - Грузовик");
        System.out.println("4 - Электросамокат");

        int choice = sc.nextInt();

        VehicleFactory factory = null;

        if (choice == 1) {
            System.out.println("Введите марку:");
            String brand = sc.next();
            System.out.println("Тип топлива:");
            String fuel = sc.next();
            factory = new CarFactory(brand, fuel);
        }

        else if (choice == 2) {
            System.out.println("Тип мотоцикла:");
            String type = sc.next();
            factory = new MotorcycleFactory(type);
        }

        else if (choice == 3) {
            System.out.println("Груз:");
            int load = sc.nextInt();
            factory = new TruckFactory(load);
        }

        else if (choice == 4) {
            System.out.println("Зарядка:");
            int p = sc.nextInt();
            factory = new ElectroFactory(p);
        }

        else {
            System.out.println("Ошибка");
            return;
        }

        IVehicle v = factory.createVehicle();
        v.drive();
        v.refuel();
    }
}
