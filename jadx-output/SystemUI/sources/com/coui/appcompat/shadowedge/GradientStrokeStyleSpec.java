package com.coui.appcompat.shadowedge;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.PathSegment$$ExternalSyntheticOutline0;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GradientStrokeStyleSpec {
    public static final Companion Companion = new Companion();
    public final float angle;
    private final float[] rectLineAlpha;
    private final float[] rectLineColor;
    private final float[] rectLineFade;
    private final float[] rectLineFar;
    private final float[] rectLineNear;
    public final float rectLinePara1;
    public final float rectLinePara2;
    private final float[] rectLineSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: default, reason: not valid java name */
        public final GradientStrokeStyleSpec m8932default() {
            return new GradientStrokeStyleSpec(new float[]{400.0f, 400.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{1.0f, 6.0f}, new float[]{1.0f, 4.0f}, new float[]{1.0f, 0.8f}, new float[]{0.2f, 0.5f, 0.0f, 0.35f}, 0.0f, 2.0f, 0.0f);
        }
    }

    public GradientStrokeStyleSpec(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float[] fArr6, float f, float f2, float f3) {
        this.rectLineSize = fArr;
        this.rectLineColor = fArr2;
        this.rectLineNear = fArr3;
        this.rectLineFar = fArr4;
        this.rectLineAlpha = fArr5;
        this.rectLineFade = fArr6;
        this.angle = f;
        this.rectLinePara1 = f2;
        this.rectLinePara2 = f3;
    }

    public final float[] component1() {
        return this.rectLineSize;
    }

    public final float[] component2() {
        return this.rectLineColor;
    }

    public final float[] component3() {
        return this.rectLineNear;
    }

    public final float[] component4() {
        return this.rectLineFar;
    }

    public final float[] component5() {
        return this.rectLineAlpha;
    }

    public final float[] component6() {
        return this.rectLineFade;
    }

    public final GradientStrokeStyleSpec copy(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float[] fArr6, float f, float f2, float f3) {
        return new GradientStrokeStyleSpec(fArr, fArr2, fArr3, fArr4, fArr5, fArr6, f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!GradientStrokeStyleSpec.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        GradientStrokeStyleSpec gradientStrokeStyleSpec = (GradientStrokeStyleSpec) obj;
        return this.angle == gradientStrokeStyleSpec.angle && this.rectLinePara1 == gradientStrokeStyleSpec.rectLinePara1 && this.rectLinePara2 == gradientStrokeStyleSpec.rectLinePara2 && Arrays.equals(this.rectLineSize, gradientStrokeStyleSpec.rectLineSize) && Arrays.equals(this.rectLineColor, gradientStrokeStyleSpec.rectLineColor) && Arrays.equals(this.rectLineNear, gradientStrokeStyleSpec.rectLineNear) && Arrays.equals(this.rectLineFar, gradientStrokeStyleSpec.rectLineFar) && Arrays.equals(this.rectLineAlpha, gradientStrokeStyleSpec.rectLineAlpha) && Arrays.equals(this.rectLineFade, gradientStrokeStyleSpec.rectLineFade);
    }

    public final float getAngle() {
        return this.angle;
    }

    public final float[] getRectLineAlpha() {
        return this.rectLineAlpha;
    }

    public final float[] getRectLineColor() {
        return this.rectLineColor;
    }

    public final float[] getRectLineFade() {
        return this.rectLineFade;
    }

    public final float[] getRectLineFar() {
        return this.rectLineFar;
    }

    public final float[] getRectLineNear() {
        return this.rectLineNear;
    }

    public final float getRectLinePara1() {
        return this.rectLinePara1;
    }

    public final float getRectLinePara2() {
        return this.rectLinePara2;
    }

    public final float[] getRectLineSize() {
        return this.rectLineSize;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.rectLineFade) + DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.rectLineAlpha, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.rectLineFar, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.rectLineNear, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.rectLineColor, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.rectLineSize, ChangeSize$$ExternalSyntheticOutline0.m(this.rectLinePara2, ChangeSize$$ExternalSyntheticOutline0.m(this.rectLinePara1, Float.hashCode(this.angle) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GradientStrokeStyleSpec(rectLineSize=");
        PathSegment$$ExternalSyntheticOutline0.m(this.rectLineSize, sb, ", rectLineColor=");
        PathSegment$$ExternalSyntheticOutline0.m(this.rectLineColor, sb, ", rectLineNear=");
        PathSegment$$ExternalSyntheticOutline0.m(this.rectLineNear, sb, ", rectLineFar=");
        PathSegment$$ExternalSyntheticOutline0.m(this.rectLineFar, sb, ", rectLineAlpha=");
        PathSegment$$ExternalSyntheticOutline0.m(this.rectLineAlpha, sb, ", rectLineFade=");
        PathSegment$$ExternalSyntheticOutline0.m(this.rectLineFade, sb, ", angle=");
        sb.append(this.angle);
        sb.append(", rectLinePara1=");
        sb.append(this.rectLinePara1);
        sb.append(", rectLinePara2=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.rectLinePara2, ')');
    }
}
