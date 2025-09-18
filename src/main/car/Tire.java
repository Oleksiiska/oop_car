package main.car;

import java.util.Random;

class Tire {
    private boolean isDamaged;
    private static final double breakProbabilitu = 0.05; /*Ймовірність поломки (5%)*/
    private static final Random random = new Random();

    public Tire() {
        this.isDamaged = false;
    }

    public boolean checkForDamage() {
        if (!isDamaged && random.nextDouble() < breakProbabilitu) {
            isDamaged = true;
            return true;
        }
        return false;
    }

    public boolean isDamaged() {
        return isDamaged;
    }

    public void repair() {
        isDamaged = false;
    }
}