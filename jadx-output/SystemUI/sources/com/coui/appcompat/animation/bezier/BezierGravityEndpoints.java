package com.coui.appcompat.animation.bezier;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BezierGravityEndpoints {
    public final float ax;
    public final float ay;
    public final float bx;
    public final float by;

    public BezierGravityEndpoints(float f, float f2, float f3, float f4) {
        this.ax = f;
        this.ay = f2;
        this.bx = f3;
        this.by = f4;
    }

    public final BezierGravityEndpoints copy(float f, float f2, float f3, float f4) {
        return new BezierGravityEndpoints(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BezierGravityEndpoints)) {
            return false;
        }
        BezierGravityEndpoints bezierGravityEndpoints = (BezierGravityEndpoints) obj;
        return Float.compare(this.ax, bezierGravityEndpoints.ax) == 0 && Float.compare(this.ay, bezierGravityEndpoints.ay) == 0 && Float.compare(this.bx, bezierGravityEndpoints.bx) == 0 && Float.compare(this.by, bezierGravityEndpoints.by) == 0;
    }

    public final float getAx() {
        return this.ax;
    }

    public final float getAy() {
        return this.ay;
    }

    public final float getBx() {
        return this.bx;
    }

    public final float getBy() {
        return this.by;
    }

    public final int hashCode() {
        return Float.hashCode(this.by) + ChangeSize$$ExternalSyntheticOutline0.m(this.bx, ChangeSize$$ExternalSyntheticOutline0.m(this.ay, Float.hashCode(this.ax) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BezierGravityEndpoints(ax=");
        sb.append(this.ax);
        sb.append(", ay=");
        sb.append(this.ay);
        sb.append(", bx=");
        sb.append(this.bx);
        sb.append(", by=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.by, ')');
    }
}
