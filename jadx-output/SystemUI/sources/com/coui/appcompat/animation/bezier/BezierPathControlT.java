package com.coui.appcompat.animation.bezier;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BezierPathControlT {
    public final float effectiveP1T;
    public final float effectiveP2T;

    public BezierPathControlT(float f, float f2) {
        this.effectiveP1T = f;
        this.effectiveP2T = f2;
    }

    public final BezierPathControlT copy(float f, float f2) {
        return new BezierPathControlT(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BezierPathControlT)) {
            return false;
        }
        BezierPathControlT bezierPathControlT = (BezierPathControlT) obj;
        return Float.compare(this.effectiveP1T, bezierPathControlT.effectiveP1T) == 0 && Float.compare(this.effectiveP2T, bezierPathControlT.effectiveP2T) == 0;
    }

    public final float getEffectiveP1T() {
        return this.effectiveP1T;
    }

    public final float getEffectiveP2T() {
        return this.effectiveP2T;
    }

    public final int hashCode() {
        return Float.hashCode(this.effectiveP2T) + (Float.hashCode(this.effectiveP1T) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BezierPathControlT(effectiveP1T=");
        sb.append(this.effectiveP1T);
        sb.append(", effectiveP2T=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.effectiveP2T, ')');
    }
}
