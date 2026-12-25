package androidx.compose.ui.graphics;

import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ColorMatrixColorFilter extends ColorFilter {
    private float[] colorMatrix;

    public ColorMatrixColorFilter(float[] fArr, android.graphics.ColorFilter colorFilter) {
        super(colorFilter);
        this.colorMatrix = fArr;
    }

    /* renamed from: copyColorMatrix-gBh15pI, reason: not valid java name */
    public final float[] m3047copyColorMatrixgBh15pI(float[] fArr) {
        float[] fArrActualColorMatrixFromFilter = this.colorMatrix;
        if (fArrActualColorMatrixFromFilter == null) {
            fArrActualColorMatrixFromFilter = AndroidColorFilter_androidKt.actualColorMatrixFromFilter(getNativeColorFilter$ui_graphics());
            this.colorMatrix = fArrActualColorMatrixFromFilter;
        }
        ArraysKt___ArraysJvmKt.copyInto$default(0, 14, fArrActualColorMatrixFromFilter, fArr);
        return fArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorMatrixColorFilter)) {
            return false;
        }
        float[] fArrActualColorMatrixFromFilter = this.colorMatrix;
        if (fArrActualColorMatrixFromFilter == null) {
            fArrActualColorMatrixFromFilter = AndroidColorFilter_androidKt.actualColorMatrixFromFilter(getNativeColorFilter$ui_graphics());
            this.colorMatrix = fArrActualColorMatrixFromFilter;
        }
        ColorMatrixColorFilter colorMatrixColorFilter = (ColorMatrixColorFilter) obj;
        float[] fArrActualColorMatrixFromFilter2 = colorMatrixColorFilter.colorMatrix;
        if (fArrActualColorMatrixFromFilter2 == null) {
            fArrActualColorMatrixFromFilter2 = AndroidColorFilter_androidKt.actualColorMatrixFromFilter(colorMatrixColorFilter.getNativeColorFilter$ui_graphics());
            colorMatrixColorFilter.colorMatrix = fArrActualColorMatrixFromFilter2;
        }
        return Arrays.equals(fArrActualColorMatrixFromFilter, fArrActualColorMatrixFromFilter2);
    }

    public final int hashCode() {
        float[] fArr = this.colorMatrix;
        if (fArr != null) {
            return Arrays.hashCode(fArr);
        }
        return 0;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ColorMatrixColorFilter(colorMatrix=");
        float[] fArr = this.colorMatrix;
        if (fArr == null) {
            str = "null";
        } else {
            str = "ColorMatrix(values=" + Arrays.toString(fArr) + ')';
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
