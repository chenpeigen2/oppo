package com.coui.appcompat.animation.bezier;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BezierGravityPathGeometry {
    public final float ax;
    public final float ay;
    public final float bx;
    public final float by;
    public final float p1x;
    public final float p1y;
    public final float p2x;
    public final float p2y;

    public BezierGravityPathGeometry(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.ax = f;
        this.ay = f2;
        this.p1x = f3;
        this.p1y = f4;
        this.p2x = f5;
        this.p2y = f6;
        this.bx = f7;
        this.by = f8;
    }

    public final BezierGravityPathGeometry copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return new BezierGravityPathGeometry(f, f2, f3, f4, f5, f6, f7, f8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BezierGravityPathGeometry)) {
            return false;
        }
        BezierGravityPathGeometry bezierGravityPathGeometry = (BezierGravityPathGeometry) obj;
        return Float.compare(this.ax, bezierGravityPathGeometry.ax) == 0 && Float.compare(this.ay, bezierGravityPathGeometry.ay) == 0 && Float.compare(this.p1x, bezierGravityPathGeometry.p1x) == 0 && Float.compare(this.p1y, bezierGravityPathGeometry.p1y) == 0 && Float.compare(this.p2x, bezierGravityPathGeometry.p2x) == 0 && Float.compare(this.p2y, bezierGravityPathGeometry.p2y) == 0 && Float.compare(this.bx, bezierGravityPathGeometry.bx) == 0 && Float.compare(this.by, bezierGravityPathGeometry.by) == 0;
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

    public final float getP1x() {
        return this.p1x;
    }

    public final float getP1y() {
        return this.p1y;
    }

    public final float getP2x() {
        return this.p2x;
    }

    public final float getP2y() {
        return this.p2y;
    }

    public final int hashCode() {
        return Float.hashCode(this.by) + ChangeSize$$ExternalSyntheticOutline0.m(this.bx, ChangeSize$$ExternalSyntheticOutline0.m(this.p2y, ChangeSize$$ExternalSyntheticOutline0.m(this.p2x, ChangeSize$$ExternalSyntheticOutline0.m(this.p1y, ChangeSize$$ExternalSyntheticOutline0.m(this.p1x, ChangeSize$$ExternalSyntheticOutline0.m(this.ay, Float.hashCode(this.ax) * 31, 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BezierGravityPathGeometry(ax=");
        sb.append(this.ax);
        sb.append(", ay=");
        sb.append(this.ay);
        sb.append(", p1x=");
        sb.append(this.p1x);
        sb.append(", p1y=");
        sb.append(this.p1y);
        sb.append(", p2x=");
        sb.append(this.p2x);
        sb.append(", p2y=");
        sb.append(this.p2y);
        sb.append(", bx=");
        sb.append(this.bx);
        sb.append(", by=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.by, ')');
    }
}
