package com.fawry.quantum;
public class HybridEngine implements Engine {
    private Engine gasEngine;
    private Engine electricEngine;

    public HybridEngine() {
        this.gasEngine = new GasEngine();
        this.electricEngine = new ElectricEngine();
    }

    @Override
    public void increase(int carSpeed) {
        if (carSpeed < 50) {
            electricEngine.increase(carSpeed);
        } else {
            gasEngine.increase(carSpeed);
        }
    }

    @Override
    public void decrease(int carSpeed) {
        if (carSpeed < 50) {
            electricEngine.decrease(carSpeed);
        } else {
            gasEngine.decrease(carSpeed);
        }
    }
}
