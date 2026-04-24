package com.fawry.quantum;
public class CarFactory {

    public Car createCar(String engineType) {
        Engine engine;
        if (engineType.equals("gas"))
            engine = new GasEngine();
        else if (engineType.equals("electric"))
            engine = new ElectricEngine();
        else if (engineType.equals("hybrid"))
            engine = new HybridEngine();
        else
            return null;

        return new Car(engine);
    }

    public void replaceEngine(Car car, String newEngineType) {
        if (newEngineType.equals("gas"))
            car.setEngine(new GasEngine());
        else if (newEngineType.equals("electric"))
            car.setEngine(new ElectricEngine());
        else if (newEngineType.equals("hybrid"))
            car.setEngine(new HybridEngine());
        else
            System.out.println("Error ");
    }
}
