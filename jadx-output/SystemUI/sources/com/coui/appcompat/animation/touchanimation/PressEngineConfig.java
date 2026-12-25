package com.coui.appcompat.animation.touchanimation;

import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PressEngineConfig {
    public static final Companion Companion = new Companion();
    public float impactFactor;
    public float minScale = 0.88f;
    public float maxScale = 0.97f;
    public float responsePress = 0.13f;
    public float bouncePress = 0.18f;
    public float responseRelease = 0.35f;
    public float bounceRelease = 0.62f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public final PressEngineConfig copy() {
        PressEngineConfig pressEngineConfig = new PressEngineConfig();
        pressEngineConfig.minScale = this.minScale;
        pressEngineConfig.maxScale = this.maxScale;
        pressEngineConfig.responsePress = this.responsePress;
        pressEngineConfig.bouncePress = this.bouncePress;
        pressEngineConfig.responseRelease = this.responseRelease;
        pressEngineConfig.bounceRelease = this.bounceRelease;
        pressEngineConfig.impactFactor = this.impactFactor;
        return pressEngineConfig;
    }

    public final PressEngineConfig setGlobalParams(float f, float f2) {
        this.impactFactor = f2;
        return this;
    }

    public final PressEngineConfig setPressPhysics(float f, float f2) {
        this.responsePress = f;
        this.bouncePress = f2;
        return this;
    }

    public final PressEngineConfig setReleasePhysics(float f, float f2) {
        this.responseRelease = f;
        this.bounceRelease = f2;
        return this;
    }

    public final PressEngineConfig setScaleRange(float f, float f2) {
        this.minScale = f;
        this.maxScale = f2;
        return this;
    }

    public String toString() {
        return "PressEngineConfig{\n" + String.format("  scaleRange=[%.2f, %.2f]\n", Arrays.copyOf(new Object[]{Float.valueOf(this.minScale), Float.valueOf(this.maxScale)}, 2)) + String.format("  press={response=%.3f, bounce=%.2f}\n", Arrays.copyOf(new Object[]{Float.valueOf(this.responsePress), Float.valueOf(this.bouncePress)}, 2)) + String.format("  release={response=%.3f, bounce=%.2f}\n", Arrays.copyOf(new Object[]{Float.valueOf(this.responseRelease), Float.valueOf(this.bounceRelease)}, 2)) + String.format("  global={impact=%.2f}\n", Arrays.copyOf(new Object[]{Float.valueOf(this.impactFactor)}, 1)) + '}';
    }
}
