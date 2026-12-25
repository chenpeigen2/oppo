package com.coui.appcompat.animation.bezier;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BezierGravityConfig {
    public static final Companion Companion = new Companion();
    public static final BezierGravityConfig DEFAULT = new BezierGravityConfig(30.0f, 400.0f, 80.0f);
    public final float dMax;
    public final float dMin;
    public final float gMax;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BezierGravityConfig(float f, float f2, float f3) {
        this.dMin = f;
        this.dMax = f2;
        this.gMax = f3;
    }

    public final BezierGravityConfig copy(float f, float f2, float f3) {
        return new BezierGravityConfig(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BezierGravityConfig)) {
            return false;
        }
        BezierGravityConfig bezierGravityConfig = (BezierGravityConfig) obj;
        return Float.compare(this.dMin, bezierGravityConfig.dMin) == 0 && Float.compare(this.dMax, bezierGravityConfig.dMax) == 0 && Float.compare(this.gMax, bezierGravityConfig.gMax) == 0;
    }

    public final float getDMax() {
        return this.dMax;
    }

    public final float getDMin() {
        return this.dMin;
    }

    public final float getGMax() {
        return this.gMax;
    }

    public final int hashCode() {
        return Float.hashCode(this.gMax) + ChangeSize$$ExternalSyntheticOutline0.m(this.dMax, Float.hashCode(this.dMin) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BezierGravityConfig(dMin=");
        sb.append(this.dMin);
        sb.append(", dMax=");
        sb.append(this.dMax);
        sb.append(", gMax=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.gMax, ')');
    }
}
