package com.fawry.quantum;
public class Main {
    public static void main(String[] args) {
        CarFactory factory = new CarFactory();

        Car myCar = factory.createCar("hybrid");

        myCar.start();
        myCar.accelerate();
        myCar.accelerate();
        myCar.accelerate();

        myCar.stop();

        factory.replaceEngine(myCar, "electric");

        myCar.accelerate();
        myCar.brake();
        myCar.brake();
        myCar.brake();
        myCar.brake();
        myCar.stop();
    }
}
