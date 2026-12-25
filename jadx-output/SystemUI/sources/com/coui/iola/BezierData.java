package com.coui.iola;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BezierData {
    public float x1;
    public float x2;
    public float y1;
    public float y2;

    public BezierData(float f, float f2, float f3, float f4) {
        this.x1 = f;
        this.y1 = f2;
        this.x2 = f3;
        this.y2 = f4;
    }

    public final BezierData copy(float f, float f2, float f3, float f4) {
        return new BezierData(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BezierData)) {
            return false;
        }
        BezierData bezierData = (BezierData) obj;
        return Float.compare(this.x1, bezierData.x1) == 0 && Float.compare(this.y1, bezierData.y1) == 0 && Float.compare(this.x2, bezierData.x2) == 0 && Float.compare(this.y2, bezierData.y2) == 0;
    }

    public final float getX1() {
        return this.x1;
    }

    public final float getX2() {
        return this.x2;
    }

    public final float getY1() {
        return this.y1;
    }

    public final float getY2() {
        return this.y2;
    }

    public final int hashCode() {
        return Float.hashCode(this.y2) + ChangeSize$$ExternalSyntheticOutline0.m(this.x2, ChangeSize$$ExternalSyntheticOutline0.m(this.y1, Float.hashCode(this.x1) * 31, 31), 31);
    }

    public final void setX1(float f) {
        this.x1 = f;
    }

    public final void setX2(float f) {
        this.x2 = f;
    }

    public final void setY1(float f) {
        this.y1 = f;
    }

    public final void setY2(float f) {
        this.y2 = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BezierData(x1=");
        sb.append(this.x1);
        sb.append(", y1=");
        sb.append(this.y1);
        sb.append(", x2=");
        sb.append(this.x2);
        sb.append(", y2=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.y2, ')');
    }
}
