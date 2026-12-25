package com.coui.appcompat.animation.touchanimation;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.touchanimation.PressCalc;
import com.coui.iola.BezierData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PressPhysicsEngine {
    public static final PressPhysicsEngine INSTANCE = new PressPhysicsEngine();
    private static final Object bezierInterpolatorCacheLock = new Object();
    private static Interpolator cachedBezierInterpolator;
    private static Float cachedBezierKeyX1;
    private static Float cachedBezierKeyX2;
    private static Float cachedBezierKeyY1;
    private static Float cachedBezierKeyY2;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PressScaleTuning {
        public final float aspectActivationThreshold;
        public final float aspectBaseScale;
        public final float aspectExtremeRatio;
        public final float aspectExtremeScale;
        public final BezierData bezier;
        public final float mappingMaxArea;
        public final float mappingMinArea;

        public PressScaleTuning(float f, float f2, float f3, float f4, float f5, float f6, BezierData bezierData) {
            this.mappingMinArea = f;
            this.mappingMaxArea = f2;
            this.aspectActivationThreshold = f3;
            this.aspectExtremeRatio = f4;
            this.aspectBaseScale = f5;
            this.aspectExtremeScale = f6;
            this.bezier = bezierData;
        }

        public final BezierData component7() {
            return this.bezier;
        }

        public final PressScaleTuning copy(float f, float f2, float f3, float f4, float f5, float f6, BezierData bezierData) {
            return new PressScaleTuning(f, f2, f3, f4, f5, f6, bezierData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PressScaleTuning)) {
                return false;
            }
            PressScaleTuning pressScaleTuning = (PressScaleTuning) obj;
            return Float.compare(this.mappingMinArea, pressScaleTuning.mappingMinArea) == 0 && Float.compare(this.mappingMaxArea, pressScaleTuning.mappingMaxArea) == 0 && Float.compare(this.aspectActivationThreshold, pressScaleTuning.aspectActivationThreshold) == 0 && Float.compare(this.aspectExtremeRatio, pressScaleTuning.aspectExtremeRatio) == 0 && Float.compare(this.aspectBaseScale, pressScaleTuning.aspectBaseScale) == 0 && Float.compare(this.aspectExtremeScale, pressScaleTuning.aspectExtremeScale) == 0 && Intrinsics.areEqual(this.bezier, pressScaleTuning.bezier);
        }

        public final int hashCode() {
            return this.bezier.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.aspectExtremeScale, ChangeSize$$ExternalSyntheticOutline0.m(this.aspectBaseScale, ChangeSize$$ExternalSyntheticOutline0.m(this.aspectExtremeRatio, ChangeSize$$ExternalSyntheticOutline0.m(this.aspectActivationThreshold, ChangeSize$$ExternalSyntheticOutline0.m(this.mappingMaxArea, Float.hashCode(this.mappingMinArea) * 31, 31), 31), 31), 31), 31);
        }

        public String toString() {
            return "PressScaleTuning(mappingMinArea=" + this.mappingMinArea + ", mappingMaxArea=" + this.mappingMaxArea + ", aspectActivationThreshold=" + this.aspectActivationThreshold + ", aspectExtremeRatio=" + this.aspectExtremeRatio + ", aspectBaseScale=" + this.aspectBaseScale + ", aspectExtremeScale=" + this.aspectExtremeScale + ", bezier=" + this.bezier + ')';
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PressTargetScaleBreakdown {
        public final boolean arChannelActive;
        public final float arScale;
        public final float areaScale;
        public final BezierData bezier;
        public final float scaleBeforeClamp;
        public final float scaleClamped;

        public PressTargetScaleBreakdown(float f, boolean z, float f2, float f3, float f4, BezierData bezierData) {
            this.areaScale = f;
            this.arChannelActive = z;
            this.arScale = f2;
            this.scaleBeforeClamp = f3;
            this.scaleClamped = f4;
            this.bezier = bezierData;
        }

        public final BezierData component6() {
            return this.bezier;
        }

        public final PressTargetScaleBreakdown copy(float f, boolean z, float f2, float f3, float f4, BezierData bezierData) {
            return new PressTargetScaleBreakdown(f, z, f2, f3, f4, bezierData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PressTargetScaleBreakdown)) {
                return false;
            }
            PressTargetScaleBreakdown pressTargetScaleBreakdown = (PressTargetScaleBreakdown) obj;
            return Float.compare(this.areaScale, pressTargetScaleBreakdown.areaScale) == 0 && this.arChannelActive == pressTargetScaleBreakdown.arChannelActive && Float.compare(this.arScale, pressTargetScaleBreakdown.arScale) == 0 && Float.compare(this.scaleBeforeClamp, pressTargetScaleBreakdown.scaleBeforeClamp) == 0 && Float.compare(this.scaleClamped, pressTargetScaleBreakdown.scaleClamped) == 0 && Intrinsics.areEqual(this.bezier, pressTargetScaleBreakdown.bezier);
        }

        public final int hashCode() {
            return this.bezier.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.scaleClamped, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleBeforeClamp, ChangeSize$$ExternalSyntheticOutline0.m(this.arScale, ChangeSize$$ExternalSyntheticOutline0.m(Float.hashCode(this.areaScale) * 31, 31, this.arChannelActive), 31), 31), 31);
        }

        public String toString() {
            return "PressTargetScaleBreakdown(areaScale=" + this.areaScale + ", arChannelActive=" + this.arChannelActive + ", arScale=" + this.arScale + ", scaleBeforeClamp=" + this.scaleBeforeClamp + ", scaleClamped=" + this.scaleClamped + ", bezier=" + this.bezier + ')';
        }
    }

    public static final PressTargetScaleBreakdown calculateTargetScaleBreakdown(float f, float f2, float f3, float f4, PressScaleTuning pressScaleTuning, float f5, float f6, boolean z) {
        PressCalc.UniformScaleBreakdown uniformScaleBreakdownCalculateUniformScaleBreakdown = PressCalc.calculateUniformScaleBreakdown(f, f2, new PressCalc.AreaScaleConfig(pressScaleTuning.mappingMinArea, pressScaleTuning.mappingMaxArea, f3, f4), new PressCalc.AspectRatioScaleConfig(pressScaleTuning.aspectActivationThreshold, pressScaleTuning.aspectExtremeRatio, pressScaleTuning.aspectBaseScale, pressScaleTuning.aspectExtremeScale), interpolatorForBezier(pressScaleTuning.bezier));
        float f7 = z ? uniformScaleBreakdownCalculateUniformScaleBreakdown.areaScale : uniformScaleBreakdownCalculateUniformScaleBreakdown.blendedScale;
        return new PressTargetScaleBreakdown(uniformScaleBreakdownCalculateUniformScaleBreakdown.areaScale, uniformScaleBreakdownCalculateUniformScaleBreakdown.arChannelActive, uniformScaleBreakdownCalculateUniformScaleBreakdown.arScale, f7, Math.max(f5, Math.min(f6, f7)), pressScaleTuning.bezier);
    }

    public static /* synthetic */ PressTargetScaleBreakdown calculateTargetScaleBreakdown$default(float f, float f2, float f3, float f4, PressScaleTuning pressScaleTuning, float f5, float f6, int i) {
        if ((i & 32) != 0) {
            f5 = 0.4f;
        }
        float f7 = f5;
        if ((i & 64) != 0) {
            f6 = 1.0f;
        }
        return calculateTargetScaleBreakdown(f, f2, f3, f4, pressScaleTuning, f7, f6, false);
    }

    public static final Interpolator interpolatorForBezier(BezierData bezierData) {
        float x1 = bezierData.getX1();
        float y1 = bezierData.getY1();
        float x2 = bezierData.getX2();
        float y2 = bezierData.getY2();
        synchronized (bezierInterpolatorCacheLock) {
            if (cachedBezierInterpolator != null && Intrinsics.areEqual(cachedBezierKeyX1, x1) && Intrinsics.areEqual(cachedBezierKeyY1, y1) && Intrinsics.areEqual(cachedBezierKeyX2, x2) && Intrinsics.areEqual(cachedBezierKeyY2, y2)) {
                return cachedBezierInterpolator;
            }
            PathInterpolator pathInterpolator = new PathInterpolator(x1, y1, x2, y2);
            cachedBezierKeyX1 = Float.valueOf(x1);
            cachedBezierKeyY1 = Float.valueOf(y1);
            cachedBezierKeyX2 = Float.valueOf(x2);
            cachedBezierKeyY2 = Float.valueOf(y2);
            cachedBezierInterpolator = pathInterpolator;
            return pathInterpolator;
        }
    }

    public static final PressTargetScaleBreakdown calculateTargetScaleBreakdown(float f, float f2, float f3, float f4, PressScaleTuning pressScaleTuning, float f5) {
        return calculateTargetScaleBreakdown$default(f, f2, f3, f4, pressScaleTuning, f5, 0.0f, 192);
    }

    public static final PressTargetScaleBreakdown calculateTargetScaleBreakdown(float f, float f2, float f3, float f4, PressScaleTuning pressScaleTuning, float f5, float f6) {
        return calculateTargetScaleBreakdown$default(f, f2, f3, f4, pressScaleTuning, f5, f6, 128);
    }

    public static final PressTargetScaleBreakdown calculateTargetScaleBreakdown(float f, float f2, float f3, float f4, PressScaleTuning pressScaleTuning) {
        return calculateTargetScaleBreakdown$default(f, f2, f3, f4, pressScaleTuning, 0.0f, 0.0f, 224);
    }
}
