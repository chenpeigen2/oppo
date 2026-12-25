package com.coui.animatekit.core.calculator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CalculateResult {
    public float value = 0.0f;
    public float velocity = 0.0f;
    public boolean isFinished = false;

    public final float getValue() {
        return this.value;
    }

    public final float getVelocity() {
        return this.velocity;
    }

    public final void setFinished(boolean z) {
        this.isFinished = z;
    }

    public final void setValue(float f) {
        this.value = f;
    }

    public final void setVelocity(float f) {
        this.velocity = f;
    }
}
