package com.facebook.rebound;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SpringConfig {
    public static final SpringConfig defaultConfig = fromOrigamiTensionAndFriction(40.0d, 7.0d);
    public double friction;
    public double tension;

    public static SpringConfig fromBouncinessAndSpeed(double d, double d2) {
        double dPow;
        double d3;
        BouncyConversion bouncyConversion = new BouncyConversion();
        bouncyConversion.mSpeed = d2;
        bouncyConversion.mBounciness = d;
        double dPow2 = 0.0d;
        double d4 = ((((d / 1.7d) - 0.0d) / 20.0d) * 0.8d) + 0.0d;
        double d5 = ((((d2 / 1.7d) - 0.0d) / 20.0d) * 199.5d) + 0.5d;
        bouncyConversion.mBouncyTension = d5;
        if (d5 > 18.0d) {
            if (d5 > 18.0d && d5 <= 44.0d) {
                dPow2 = (d5 * 0.36d) + ((Math.pow(d5, 3.0d) * 4.4E-5d) - (Math.pow(d5, 2.0d) * 0.006d)) + 2.0d;
            } else if (d5 > 44.0d) {
                dPow = (d5 * 0.1078d) + ((Math.pow(d5, 3.0d) * 4.5E-7d) - (Math.pow(d5, 2.0d) * 3.32E-4d));
                d3 = 5.84d;
            }
            double d6 = (2.0d * d4) - (d4 * d4);
            bouncyConversion.mBouncyFriction = ((1.0d - d6) * dPow2) + (0.01d * d6);
            VarHandle.storeStoreFence();
            return fromOrigamiTensionAndFriction(bouncyConversion.getBouncyTension(), bouncyConversion.getBouncyFriction());
        }
        dPow = (d5 * 0.64d) + ((Math.pow(d5, 3.0d) * 7.0E-4d) - (Math.pow(d5, 2.0d) * 0.031d));
        d3 = 1.28d;
        dPow2 = dPow + d3;
        double d62 = (2.0d * d4) - (d4 * d4);
        bouncyConversion.mBouncyFriction = ((1.0d - d62) * dPow2) + (0.01d * d62);
        VarHandle.storeStoreFence();
        return fromOrigamiTensionAndFriction(bouncyConversion.getBouncyTension(), bouncyConversion.getBouncyFriction());
    }

    public static SpringConfig fromOrigamiTensionAndFriction(double d, double d2) {
        double d3 = d == 0.0d ? 0.0d : ((d - 30.0d) * 3.62d) + 194.0d;
        double d4 = d2 != 0.0d ? 25.0d + ((d2 - 8.0d) * 3.0d) : 0.0d;
        SpringConfig springConfig = new SpringConfig();
        springConfig.tension = d3;
        springConfig.friction = d4;
        return springConfig;
    }
}
