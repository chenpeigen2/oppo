package com.coui.appcompat.shadowedge;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.PathSegment$$ExternalSyntheticOutline0;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class InnerShadowStyleSpec {
    public static final Companion Companion = new Companion();
    private final float[] fadeAlpha;
    private final float[] fadeColor;
    public final float fadeIn;
    public final float fadeInPara1;
    public final float fadeInPara2;
    private final float[] fadeOffset;
    public final float fadeOut;
    public final float fadeOutPara1;
    public final float fadeOutPara2;
    private final float[] fadeScale;
    private final float[] fadeSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: default, reason: not valid java name */
        public final InnerShadowStyleSpec m8933default() {
            return new InnerShadowStyleSpec(new float[]{400.0f, 400.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.25f, 0.0f, 0.1f}, new float[]{0.0f, 15.0f}, new float[]{1.005f, 1.035f}, 50.0f, 2.0f, 0.0f, 15.0f, 2.0f, 0.0f);
        }
    }

    public InnerShadowStyleSpec(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f, float f2, float f3, float f4, float f5, float f6) {
        this.fadeSize = fArr;
        this.fadeColor = fArr2;
        this.fadeAlpha = fArr3;
        this.fadeOffset = fArr4;
        this.fadeScale = fArr5;
        this.fadeIn = f;
        this.fadeInPara1 = f2;
        this.fadeInPara2 = f3;
        this.fadeOut = f4;
        this.fadeOutPara1 = f5;
        this.fadeOutPara2 = f6;
    }

    public final float[] component1() {
        return this.fadeSize;
    }

    public final float[] component2() {
        return this.fadeColor;
    }

    public final float[] component3() {
        return this.fadeAlpha;
    }

    public final float[] component4() {
        return this.fadeOffset;
    }

    public final float[] component5() {
        return this.fadeScale;
    }

    public final InnerShadowStyleSpec copy(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f, float f2, float f3, float f4, float f5, float f6) {
        return new InnerShadowStyleSpec(fArr, fArr2, fArr3, fArr4, fArr5, f, f2, f3, f4, f5, f6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!InnerShadowStyleSpec.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        InnerShadowStyleSpec innerShadowStyleSpec = (InnerShadowStyleSpec) obj;
        return this.fadeIn == innerShadowStyleSpec.fadeIn && this.fadeInPara1 == innerShadowStyleSpec.fadeInPara1 && this.fadeInPara2 == innerShadowStyleSpec.fadeInPara2 && this.fadeOut == innerShadowStyleSpec.fadeOut && this.fadeOutPara1 == innerShadowStyleSpec.fadeOutPara1 && this.fadeOutPara2 == innerShadowStyleSpec.fadeOutPara2 && Arrays.equals(this.fadeSize, innerShadowStyleSpec.fadeSize) && Arrays.equals(this.fadeColor, innerShadowStyleSpec.fadeColor) && Arrays.equals(this.fadeAlpha, innerShadowStyleSpec.fadeAlpha) && Arrays.equals(this.fadeOffset, innerShadowStyleSpec.fadeOffset) && Arrays.equals(this.fadeScale, innerShadowStyleSpec.fadeScale);
    }

    public final float[] getFadeAlpha() {
        return this.fadeAlpha;
    }

    public final float[] getFadeColor() {
        return this.fadeColor;
    }

    public final float getFadeIn() {
        return this.fadeIn;
    }

    public final float getFadeInPara1() {
        return this.fadeInPara1;
    }

    public final float getFadeInPara2() {
        return this.fadeInPara2;
    }

    public final float[] getFadeOffset() {
        return this.fadeOffset;
    }

    public final float getFadeOut() {
        return this.fadeOut;
    }

    public final float getFadeOutPara1() {
        return this.fadeOutPara1;
    }

    public final float getFadeOutPara2() {
        return this.fadeOutPara2;
    }

    public final float[] getFadeScale() {
        return this.fadeScale;
    }

    public final float[] getFadeSize() {
        return this.fadeSize;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.fadeScale) + DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.fadeOffset, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.fadeAlpha, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.fadeColor, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.fadeSize, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeOutPara2, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeOutPara1, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeOut, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeInPara2, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeInPara1, Float.hashCode(this.fadeIn) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("InnerShadowStyleSpec(fadeSize=");
        PathSegment$$ExternalSyntheticOutline0.m(this.fadeSize, sb, ", fadeColor=");
        PathSegment$$ExternalSyntheticOutline0.m(this.fadeColor, sb, ", fadeAlpha=");
        PathSegment$$ExternalSyntheticOutline0.m(this.fadeAlpha, sb, ", fadeOffset=");
        PathSegment$$ExternalSyntheticOutline0.m(this.fadeOffset, sb, ", fadeScale=");
        PathSegment$$ExternalSyntheticOutline0.m(this.fadeScale, sb, ", fadeIn=");
        sb.append(this.fadeIn);
        sb.append(", fadeInPara1=");
        sb.append(this.fadeInPara1);
        sb.append(", fadeInPara2=");
        sb.append(this.fadeInPara2);
        sb.append(", fadeOut=");
        sb.append(this.fadeOut);
        sb.append(", fadeOutPara1=");
        sb.append(this.fadeOutPara1);
        sb.append(", fadeOutPara2=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.fadeOutPara2, ')');
    }
}
