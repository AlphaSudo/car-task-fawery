package com.fawry.quantum;
public class GasEngine implements Engine {
    private int internalSpeed = 0;

    @Override
    public void increase(int carSpeed) {
        internalSpeed++;
    }

    @Override
    public void decrease(int carSpeed) {
        if (internalSpeed > 0)
            internalSpeed--;
    }
}
