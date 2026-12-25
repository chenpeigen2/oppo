package com.android.systemui.surfaceeffects.core.ripple;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RippleAnimationConfig {
    public static final Companion Companion = new Companion();
    private final RippleShader.FadeParams baseRingFadeParams;
    public final float blurEnd;
    public final float blurStart;
    private final RippleShader.FadeParams centerFillFadeParams;
    public final float centerX;
    public final float centerY;
    public int color;
    public final long duration;
    public final float maxHeight;
    public final float maxWidth;
    public final int opacity;
    public final float pixelDensity;
    private final RippleShader.RippleShape rippleShape;
    public final boolean shouldDistort;
    private final RippleShader.FadeParams sparkleRingFadeParams;
    public final float sparkleStrength;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public RippleAnimationConfig(RippleShader.RippleShape rippleShape, long j, float f, float f2, float f3, float f4, float f5, int i, int i2, float f6, RippleShader.FadeParams fadeParams, RippleShader.FadeParams fadeParams2, RippleShader.FadeParams fadeParams3, boolean z, float f7, float f8) {
        this.rippleShape = rippleShape;
        this.duration = j;
        this.centerX = f;
        this.centerY = f2;
        this.maxWidth = f3;
        this.maxHeight = f4;
        this.pixelDensity = f5;
        this.color = i;
        this.opacity = i2;
        this.sparkleStrength = f6;
        this.baseRingFadeParams = fadeParams;
        this.sparkleRingFadeParams = fadeParams2;
        this.centerFillFadeParams = fadeParams3;
        this.shouldDistort = z;
        this.blurStart = f7;
        this.blurEnd = f8;
    }

    public final RippleShader.RippleShape component1() {
        return this.rippleShape;
    }

    public final RippleShader.FadeParams component11() {
        return this.baseRingFadeParams;
    }

    public final RippleShader.FadeParams component12() {
        return this.sparkleRingFadeParams;
    }

    public final RippleShader.FadeParams component13() {
        return this.centerFillFadeParams;
    }

    public final RippleAnimationConfig copy(RippleShader.RippleShape rippleShape, long j, float f, float f2, float f3, float f4, float f5, int i, int i2, float f6, RippleShader.FadeParams fadeParams, RippleShader.FadeParams fadeParams2, RippleShader.FadeParams fadeParams3, boolean z, float f7, float f8) {
        return new RippleAnimationConfig(rippleShape, j, f, f2, f3, f4, f5, i, i2, f6, fadeParams, fadeParams2, fadeParams3, z, f7, f8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RippleAnimationConfig)) {
            return false;
        }
        RippleAnimationConfig rippleAnimationConfig = (RippleAnimationConfig) obj;
        return this.rippleShape == rippleAnimationConfig.rippleShape && this.duration == rippleAnimationConfig.duration && Float.compare(this.centerX, rippleAnimationConfig.centerX) == 0 && Float.compare(this.centerY, rippleAnimationConfig.centerY) == 0 && Float.compare(this.maxWidth, rippleAnimationConfig.maxWidth) == 0 && Float.compare(this.maxHeight, rippleAnimationConfig.maxHeight) == 0 && Float.compare(this.pixelDensity, rippleAnimationConfig.pixelDensity) == 0 && this.color == rippleAnimationConfig.color && this.opacity == rippleAnimationConfig.opacity && Float.compare(this.sparkleStrength, rippleAnimationConfig.sparkleStrength) == 0 && Intrinsics.areEqual(this.baseRingFadeParams, rippleAnimationConfig.baseRingFadeParams) && Intrinsics.areEqual(this.sparkleRingFadeParams, rippleAnimationConfig.sparkleRingFadeParams) && Intrinsics.areEqual(this.centerFillFadeParams, rippleAnimationConfig.centerFillFadeParams) && this.shouldDistort == rippleAnimationConfig.shouldDistort && Float.compare(this.blurStart, rippleAnimationConfig.blurStart) == 0 && Float.compare(this.blurEnd, rippleAnimationConfig.blurEnd) == 0;
    }

    public final RippleShader.FadeParams getBaseRingFadeParams() {
        return this.baseRingFadeParams;
    }

    public final float getBlurEnd() {
        return this.blurEnd;
    }

    public final float getBlurStart() {
        return this.blurStart;
    }

    public final RippleShader.FadeParams getCenterFillFadeParams() {
        return this.centerFillFadeParams;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final int getColor() {
        return this.color;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final float getMaxHeight() {
        return this.maxHeight;
    }

    public final float getMaxWidth() {
        return this.maxWidth;
    }

    public final int getOpacity() {
        return this.opacity;
    }

    public final float getPixelDensity() {
        return this.pixelDensity;
    }

    public final RippleShader.RippleShape getRippleShape() {
        return this.rippleShape;
    }

    public final boolean getShouldDistort() {
        return this.shouldDistort;
    }

    public final RippleShader.FadeParams getSparkleRingFadeParams() {
        return this.sparkleRingFadeParams;
    }

    public final float getSparkleStrength() {
        return this.sparkleStrength;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.sparkleStrength, MonoSpline$$ExternalSyntheticOutline0.m(this.opacity, MonoSpline$$ExternalSyntheticOutline0.m(this.color, ChangeSize$$ExternalSyntheticOutline0.m(this.pixelDensity, ChangeSize$$ExternalSyntheticOutline0.m(this.maxHeight, ChangeSize$$ExternalSyntheticOutline0.m(this.maxWidth, ChangeSize$$ExternalSyntheticOutline0.m(this.centerY, ChangeSize$$ExternalSyntheticOutline0.m(this.centerX, ChangeSize$$ExternalSyntheticOutline0.m(this.rippleShape.hashCode() * 31, 31, this.duration), 31), 31), 31), 31), 31), 31), 31), 31);
        RippleShader.FadeParams fadeParams = this.baseRingFadeParams;
        int iHashCode = (iM + (fadeParams == null ? 0 : fadeParams.hashCode())) * 31;
        RippleShader.FadeParams fadeParams2 = this.sparkleRingFadeParams;
        int iHashCode2 = (iHashCode + (fadeParams2 == null ? 0 : fadeParams2.hashCode())) * 31;
        RippleShader.FadeParams fadeParams3 = this.centerFillFadeParams;
        return Float.hashCode(this.blurEnd) + ChangeSize$$ExternalSyntheticOutline0.m(this.blurStart, ChangeSize$$ExternalSyntheticOutline0.m((iHashCode2 + (fadeParams3 != null ? fadeParams3.hashCode() : 0)) * 31, 31, this.shouldDistort), 31);
    }

    public final void setColor(int i) {
        this.color = i;
    }

    public String toString() {
        return "RippleAnimationConfig(rippleShape=" + this.rippleShape + ", duration=" + this.duration + ", centerX=" + this.centerX + ", centerY=" + this.centerY + ", maxWidth=" + this.maxWidth + ", maxHeight=" + this.maxHeight + ", pixelDensity=" + this.pixelDensity + ", color=" + this.color + ", opacity=" + this.opacity + ", sparkleStrength=" + this.sparkleStrength + ", baseRingFadeParams=" + this.baseRingFadeParams + ", sparkleRingFadeParams=" + this.sparkleRingFadeParams + ", centerFillFadeParams=" + this.centerFillFadeParams + ", shouldDistort=" + this.shouldDistort + ", blurStart=" + this.blurStart + ", blurEnd=" + this.blurEnd + ")";
    }

    public RippleAnimationConfig(RippleShader.RippleShape rippleShape, long j, float f, float f2, float f3, float f4, float f5, int i, int i2, float f6, RippleShader.FadeParams fadeParams, RippleShader.FadeParams fadeParams2, RippleShader.FadeParams fadeParams3, boolean z) {
        this(rippleShape, j, f, f2, f3, f4, f5, i, i2, f6, fadeParams, fadeParams2, fadeParams3, z, 1.25f, 0.5f);
    }
}
