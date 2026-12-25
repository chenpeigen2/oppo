package androidx.compose.animation.core;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.BezierKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CubicBezierEasing implements Easing {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float max;
    public final float min;

    public CubicBezierEasing(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) ? false : true)) {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ", f, ", ", f2, ", ");
            sbM.append(f3);
            sbM.append(", ");
            sbM.append(f4);
            sbM.append('.');
            PreconditionsKt.throwIllegalArgumentException(sbM.toString());
        }
        long jComputeCubicVerticalBounds = BezierKt.computeCubicVerticalBounds(0.0f, f2, f4, 1.0f, new float[5], 0);
        this.min = Float.intBitsToFloat((int) (jComputeCubicVerticalBounds >> 32));
        this.max = Float.intBitsToFloat((int) (jComputeCubicVerticalBounds & 4294967295L));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CubicBezierEasing)) {
            return false;
        }
        CubicBezierEasing cubicBezierEasing = (CubicBezierEasing) obj;
        return this.a == cubicBezierEasing.a && this.b == cubicBezierEasing.b && this.c == cubicBezierEasing.c && this.d == cubicBezierEasing.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ChangeSize$$ExternalSyntheticOutline0.m(this.c, ChangeSize$$ExternalSyntheticOutline0.m(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CubicBezierEasing(a=");
        sb.append(this.a);
        sb.append(", b=");
        sb.append(this.b);
        sb.append(", c=");
        sb.append(this.c);
        sb.append(", d=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.d, ')');
    }

    @Override // androidx.compose.animation.core.Easing
    public final float transform(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float fMax = Math.max(f, 1.1920929E-7f);
        float f2 = this.a;
        float f3 = this.c;
        float fFindFirstCubicRoot = BezierKt.findFirstCubicRoot(0.0f - fMax, f2 - fMax, f3 - fMax, 1.0f - fMax);
        boolean zIsNaN = Float.isNaN(fFindFirstCubicRoot);
        float f4 = this.d;
        float f5 = this.b;
        if (!zIsNaN) {
            float f6 = ((((((f5 - f4) + 0.33333334f) * fFindFirstCubicRoot) + (f4 - (2.0f * f5))) * fFindFirstCubicRoot) + f5) * 3.0f * fFindFirstCubicRoot;
            float f7 = this.min;
            if (f6 < f7) {
                f6 = f7;
            }
            float f8 = this.max;
            return f6 > f8 ? f8 : f6;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f2 + ", " + f5 + ", " + f3 + ", " + f4 + ") has no solution at " + f);
    }
}
