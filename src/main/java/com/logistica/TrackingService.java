package com.logistica;

import java.util.Random;

public class TrackingService {

    private Random random = new Random();

    public String generarTracking() {
        int number = 100000 + random.nextInt(900000);
        return "TRK-" + number;
    }
}