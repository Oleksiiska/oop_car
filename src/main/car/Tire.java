package main.car;

import main.constants.AppConstants;
import java.util.Random;

class Tire {
    private boolean isDamaged;
    private static final Random random = new Random();

    public Tire() {
        this.isDamaged = false;
    }

    public boolean checkForDamage() {
        if (!isDamaged && random.nextDouble() < AppConstants.BREAK_PROBABILITY) {
            isDamaged = true;
        }

        return isDamaged;
    }

    public boolean isDamaged() {
        return isDamaged;
    }

    public void repair() {
        isDamaged = false;
    }
}