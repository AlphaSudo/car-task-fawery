package com.fawry.quantum;
public class Car {
    private Engine engine;
    private int speed;
    private boolean isRunning;

    public Car(Engine engine) {
        this.engine = engine;
        this.speed = 0;
        this.isRunning = false;
    }

    public void setEngine(Engine newEngine) {
        this.engine = newEngine;
    }

    public void start() {
        if (isRunning == false) {
            isRunning = true;
            speed = 0;
        } else {
            System.out.println("Error");
        }
    }

    public void stop() {
        if (speed == 0) {
            isRunning = false;
        } else {
            System.out.println("Error");
        }
    }

    public void accelerate() {
        if (isRunning == false)
            return;

        if (speed + 20 <= 200) {
            speed += 20;
            engine.increase(speed);
        }
    }

    public void brake() {
        if (isRunning == false)
            return;

        if (speed - 20 >= 0) {
            speed -= 20;
            engine.decrease(speed);
        }
    }
}
