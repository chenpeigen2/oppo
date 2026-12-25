package com.coui.appcompat.animation.touchanimation;

import android.view.animation.Interpolator;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PressCalc {
    public static final PressCalc INSTANCE = new PressCalc();
    public static final String TAG = "COUI:PressCalc";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AreaScaleConfig {
        public final float maxArea;
        public final float maxScale;
        public final float minArea;
        public final float minScale;

        public AreaScaleConfig(float f, float f2, float f3, float f4) {
            this.minArea = f;
            this.maxArea = f2;
            this.minScale = f3;
            this.maxScale = f4;
        }

        public final AreaScaleConfig copy(float f, float f2, float f3, float f4) {
            return new AreaScaleConfig(f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AreaScaleConfig)) {
                return false;
            }
            AreaScaleConfig areaScaleConfig = (AreaScaleConfig) obj;
            return Float.compare(this.minArea, areaScaleConfig.minArea) == 0 && Float.compare(this.maxArea, areaScaleConfig.maxArea) == 0 && Float.compare(this.minScale, areaScaleConfig.minScale) == 0 && Float.compare(this.maxScale, areaScaleConfig.maxScale) == 0;
        }

        public final float getMaxArea() {
            return this.maxArea;
        }

        public final float getMaxScale() {
            return this.maxScale;
        }

        public final float getMinArea() {
            return this.minArea;
        }

        public final float getMinScale() {
            return this.minScale;
        }

        public final int hashCode() {
            return Float.hashCode(this.maxScale) + ChangeSize$$ExternalSyntheticOutline0.m(this.minScale, ChangeSize$$ExternalSyntheticOutline0.m(this.maxArea, Float.hashCode(this.minArea) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("AreaScaleConfig(minArea=");
            sb.append(this.minArea);
            sb.append(", maxArea=");
            sb.append(this.maxArea);
            sb.append(", minScale=");
            sb.append(this.minScale);
            sb.append(", maxScale=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.maxScale, ')');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AspectRatioScaleConfig {
        public final float activationThreshold;
        public final float baseScale;
        public final float extremeAspectRatio;
        public final float extremeScale;

        public AspectRatioScaleConfig(float f, float f2, float f3, float f4) {
            this.activationThreshold = f;
            this.extremeAspectRatio = f2;
            this.baseScale = f3;
            this.extremeScale = f4;
        }

        public final AspectRatioScaleConfig copy(float f, float f2, float f3, float f4) {
            return new AspectRatioScaleConfig(f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AspectRatioScaleConfig)) {
                return false;
            }
            AspectRatioScaleConfig aspectRatioScaleConfig = (AspectRatioScaleConfig) obj;
            return Float.compare(this.activationThreshold, aspectRatioScaleConfig.activationThreshold) == 0 && Float.compare(this.extremeAspectRatio, aspectRatioScaleConfig.extremeAspectRatio) == 0 && Float.compare(this.baseScale, aspectRatioScaleConfig.baseScale) == 0 && Float.compare(this.extremeScale, aspectRatioScaleConfig.extremeScale) == 0;
        }

        public final float getActivationThreshold() {
            return this.activationThreshold;
        }

        public final float getBaseScale() {
            return this.baseScale;
        }

        public final float getExtremeAspectRatio() {
            return this.extremeAspectRatio;
        }

        public final float getExtremeScale() {
            return this.extremeScale;
        }

        public final int hashCode() {
            return Float.hashCode(this.extremeScale) + ChangeSize$$ExternalSyntheticOutline0.m(this.baseScale, ChangeSize$$ExternalSyntheticOutline0.m(this.extremeAspectRatio, Float.hashCode(this.activationThreshold) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("AspectRatioScaleConfig(activationThreshold=");
            sb.append(this.activationThreshold);
            sb.append(", extremeAspectRatio=");
            sb.append(this.extremeAspectRatio);
            sb.append(", baseScale=");
            sb.append(this.baseScale);
            sb.append(", extremeScale=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.extremeScale, ')');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UniformScaleBreakdown {
        public final boolean arChannelActive;
        public final float arScale;
        public final float areaScale;
        public final float blendedScale;

        public UniformScaleBreakdown(float f, float f2, float f3, boolean z) {
            this.areaScale = f;
            this.arChannelActive = z;
            this.arScale = f2;
            this.blendedScale = f3;
        }

        public final UniformScaleBreakdown copy(float f, boolean z, float f2, float f3) {
            return new UniformScaleBreakdown(f, f2, f3, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UniformScaleBreakdown)) {
                return false;
            }
            UniformScaleBreakdown uniformScaleBreakdown = (UniformScaleBreakdown) obj;
            return Float.compare(this.areaScale, uniformScaleBreakdown.areaScale) == 0 && this.arChannelActive == uniformScaleBreakdown.arChannelActive && Float.compare(this.arScale, uniformScaleBreakdown.arScale) == 0 && Float.compare(this.blendedScale, uniformScaleBreakdown.blendedScale) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.blendedScale) + ChangeSize$$ExternalSyntheticOutline0.m(this.arScale, ChangeSize$$ExternalSyntheticOutline0.m(Float.hashCode(this.areaScale) * 31, 31, this.arChannelActive), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("UniformScaleBreakdown(areaScale=");
            sb.append(this.areaScale);
            sb.append(", arChannelActive=");
            sb.append(this.arChannelActive);
            sb.append(", arScale=");
            sb.append(this.arScale);
            sb.append(", blendedScale=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.blendedScale, ')');
        }
    }

    public static final float calculateUniformScale(float f, float f2, float f3, AreaScaleConfig areaScaleConfig, AspectRatioScaleConfig aspectRatioScaleConfig, Interpolator interpolator) {
        return calculateUniformScaleBreakdown(f, f2, areaScaleConfig, aspectRatioScaleConfig, interpolator).blendedScale;
    }

    public static final UniformScaleBreakdown calculateUniformScaleBreakdown(float f, float f2, AreaScaleConfig areaScaleConfig, AspectRatioScaleConfig aspectRatioScaleConfig, Interpolator interpolator) {
        float f3 = f * f2;
        if (f3 <= 0.0f) {
            return new UniformScaleBreakdown(1.0f, 1.0f, 1.0f, false);
        }
        float interpolation = interpolator.getInterpolation((RangesKt___RangesKt.coerceIn(f3, areaScaleConfig.getMinArea(), areaScaleConfig.getMaxArea()) - areaScaleConfig.getMinArea()) / (areaScaleConfig.getMaxArea() - areaScaleConfig.getMinArea()));
        float maxScale = ((areaScaleConfig.getMaxScale() - areaScaleConfig.getMinScale()) * interpolation) + areaScaleConfig.getMinScale();
        float f4 = f / f2;
        float fMax = Math.max(f4, 1.0f / f4);
        if (fMax <= aspectRatioScaleConfig.getActivationThreshold()) {
            return new UniformScaleBreakdown(maxScale, maxScale, maxScale, false);
        }
        float interpolation2 = interpolator.getInterpolation(RangesKt___RangesKt.coerceIn((fMax - aspectRatioScaleConfig.getActivationThreshold()) / (aspectRatioScaleConfig.getExtremeAspectRatio() - aspectRatioScaleConfig.getActivationThreshold()), 0.0f, 1.0f));
        float extremeScale = ((aspectRatioScaleConfig.getExtremeScale() - aspectRatioScaleConfig.getBaseScale()) * interpolation2) + aspectRatioScaleConfig.getBaseScale();
        return new UniformScaleBreakdown(maxScale, extremeScale, (maxScale + extremeScale) / 2.0f, true);
    }
}
