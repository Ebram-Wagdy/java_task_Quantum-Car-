class Engine {
    int speed = 0;

    void start() {
        System.out.println("Engine started");
    }

    void stop() {
        System.out.println("Engine stopped");
    }

    void setSpeed(int speed) {
        this.speed = speed;
    }
}

class GasolineEngine {
    int speed = 0;

    void start() {
        System.out.println("Gas Engine started !");
    }

    void stop() {
        System.out.println("Gas Engine stopped !");
    }

    void setSpeed(int speed) {
        this.speed = speed;
        System.out.println("Gas Engine speed : " + speed);
    }
}

class ElectronicEngine {
    int speed = 0;

    void start() {
        System.out.println("Electric Engine started !");
    }

    void stop() {
        System.out.println("Electric Engine stopped !");
    }

    void setSpeed(int speed) {
        this.speed = speed;
        System.out.println("Electric engine speed: " + speed);
    }
}

class MixedHybridEngine {
    GasolineEngine gasEngine = new GasolineEngine();
    ElectronicEngine electricEngine = new ElectronicEngine();
    ElectronicEngine operatingEngine;
    int speed = 0;

    void start() {

        operatingEngine = electricEngine;
        electricEngine.start();

    }

    void setSpeed(int newSpeed) {

        if (newSpeed >= 50 && this.speed < 50) {

            gasEngine.start();

            electricEngine.stop();

        } else if (newSpeed < 50 && this.speed >= 50) {

            electricEngine.start();

            electricEngine.setSpeed(newSpeed);

            gasEngine.stop();
        }

        this.speed = newSpeed;

    }

    void stop() {

        electricEngine.stop();

    }
}


class Car {

    Engine engine;

    int speed = 0;

    void setEngine(Engine engine) {

        this.engine = engine;

    }

    void start() {

        speed = 0;
        engine.start();
    }


    void stop() {

        if (speed == 0)
            engine.stop();

        else
            System.out.println("Can not stop ! Speed is " + speed );

    }

    void accelerate() {

        if (speed < 200) {

            speed += 20;
            engine.setSpeed(speed);

        } else {

            System.out.println("Already at max speed !");

        }
    }

    void brake() {
        if (speed > 0) {

            speed -= 20;

            engine.setSpeed(speed);

        } else {
            System.out.println("Already Stopped");
        }
    }
}

enum EngineType {
    GAS, ELECTRIC, HYBRID
}

class CarFactory {

    static Car createCar(EngineType type) {
        Car car = new Car();
        installEngine(car, type);
        return car;
    }

    private static Engine createEngine(EngineType type) {
        
        if (type == EngineType.GAS)
            return new Engine();
        else if (type == EngineType.ELECTRIC)
            return new Engine();
        else
            return new Engine();
    }

    static void installEngine(Car car, EngineType type) {
        car.setEngine(createEngine(type));
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println(" Gas Car");
        Car gasCar = CarFactory.createCar(EngineType.GAS);
         gasCar.start();
         gasCar.accelerate();
         gasCar.accelerate();
         gasCar.brake();
         gasCar.brake();
         gasCar.stop();

        System.out.println("\n Electric Car");
         Car electricCar = CarFactory.createCar(EngineType.ELECTRIC);
         electricCar.start();
         electricCar.accelerate();
         electricCar.stop();
         electricCar.brake();
         electricCar.stop();

         System.out.println("\n Hybrid car");
         Car hybridCar = CarFactory.createCar(EngineType.HYBRID);
         hybridCar.start();
         hybridCar.accelerate();
         hybridCar.accelerate();
         hybridCar.accelerate();
         hybridCar.brake();
         hybridCar.brake();
         hybridCar.brake();
         hybridCar.stop();

        System.out.println("\n Replace Engine");
        CarFactory.installEngine(gasCar, EngineType.HYBRID);
         gasCar.start();
         gasCar.accelerate();
         gasCar.accelerate();
         gasCar.accelerate();
         gasCar.brake();
         gasCar.brake();
         gasCar.brake();
         gasCar.stop();


    }
}