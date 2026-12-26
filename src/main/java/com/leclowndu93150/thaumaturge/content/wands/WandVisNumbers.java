package com.leclowndu93150.thaumaturge.content.wands;

import java.math.BigDecimal;
import java.text.DecimalFormat;

final class WandVisNumbers {
    private WandVisNumbers() {}

    static int capacity(int rodVis, int centivisPerVis) {
        return clampToStorage((long) rodVis * centivisPerVis);
    }

    static int clampToStorage(long centivis) {
        return (int) Math.clamp(centivis, 0L, Integer.MAX_VALUE);
    }

    static long accepted(int stored, int capacity, long offered, int step) {
        if (offered <= 0) {
            return 0;
        }
        long room = Math.max(0L, (long) capacity - stored);
        return Math.min(offered, (room / step) * step);
    }

    static long scaledCost(int base, float modifier) {
        double result = (double) base * modifier;
        if (Double.isNaN(result) || result > Integer.MAX_VALUE) {
            return (long) Integer.MAX_VALUE + 1L;
        }
        if (result < -Integer.MAX_VALUE) {
            return -(long) Integer.MAX_VALUE;
        }
        return (long) result;
    }

    static String format(int centivis) {
        return new DecimalFormat("0.##").format(BigDecimal.valueOf(centivis, 2));
    }
}
