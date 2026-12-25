package com.coui.appcompat.animation.touchanimation.param.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coui.appcompat.anim.param.PopupGravityMotionParams$$ExternalSyntheticOutline0;
import com.coui.iola.BezierData;
import com.coui.iola.SpringData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PressParams {
    public static final Companion Companion = new Companion();
    public float aspectActivationThreshold;
    public float aspectBaseScale;
    public float aspectExtremeRatio;
    public float aspectExtremeScale;
    private BezierData bezier;
    private SpringData candyHandUpSpring;
    private SpringData candyPressSpring;
    private SpringData enlargeHandUpSpring;
    private SpringData enlargePressSpring;
    public float enlargeScaleRangeMax;
    public float enlargeScaleRangeMin;
    private SpringData jellyHandupSpring;
    private SpringData jellyPressSpring;
    public int maxAreaWidthDp;
    public int minAreaWidthDp;
    public float scaleRangeMax;
    public float scaleRangeMin;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PressParams(SpringData springData, SpringData springData2, SpringData springData3, SpringData springData4, SpringData springData5, SpringData springData6, float f, float f2, float f3, int i, int i2, float f4, float f5, float f6, float f7, float f8, BezierData bezierData) {
        this.jellyPressSpring = springData;
        this.jellyHandupSpring = springData2;
        this.candyPressSpring = springData3;
        this.candyHandUpSpring = springData4;
        this.enlargePressSpring = springData5;
        this.enlargeHandUpSpring = springData6;
        this.enlargeScaleRangeMin = f;
        this.enlargeScaleRangeMax = f2;
        this.aspectActivationThreshold = f3;
        this.minAreaWidthDp = i;
        this.maxAreaWidthDp = i2;
        this.scaleRangeMin = f4;
        this.scaleRangeMax = f5;
        this.aspectExtremeRatio = f6;
        this.aspectBaseScale = f7;
        this.aspectExtremeScale = f8;
        this.bezier = bezierData;
    }

    public static /* synthetic */ void getAspectActivationThreshold$annotations() {
    }

    public static /* synthetic */ void getAspectBaseScale$annotations() {
    }

    public static /* synthetic */ void getAspectExtremeRatio$annotations() {
    }

    public static /* synthetic */ void getAspectExtremeScale$annotations() {
    }

    public static /* synthetic */ void getBezier$annotations() {
    }

    public static /* synthetic */ void getCandyHandUpSpring$annotations() {
    }

    public static /* synthetic */ void getCandyPressSpring$annotations() {
    }

    public static /* synthetic */ void getEnlargeHandUpSpring$annotations() {
    }

    public static /* synthetic */ void getEnlargePressSpring$annotations() {
    }

    public static /* synthetic */ void getEnlargeScaleRangeMax$annotations() {
    }

    public static /* synthetic */ void getEnlargeScaleRangeMin$annotations() {
    }

    public static /* synthetic */ void getJellyHandupSpring$annotations() {
    }

    public static /* synthetic */ void getJellyPressSpring$annotations() {
    }

    public static /* synthetic */ void getMaxAreaWidthDp$annotations() {
    }

    public static /* synthetic */ void getMinAreaWidthDp$annotations() {
    }

    public static /* synthetic */ void getScaleRangeMax$annotations() {
    }

    public static /* synthetic */ void getScaleRangeMin$annotations() {
    }

    public final SpringData component1() {
        return this.jellyPressSpring;
    }

    public final BezierData component17() {
        return this.bezier;
    }

    public final SpringData component2() {
        return this.jellyHandupSpring;
    }

    public final SpringData component3() {
        return this.candyPressSpring;
    }

    public final SpringData component4() {
        return this.candyHandUpSpring;
    }

    public final SpringData component5() {
        return this.enlargePressSpring;
    }

    public final SpringData component6() {
        return this.enlargeHandUpSpring;
    }

    public final PressParams copy(SpringData springData, SpringData springData2, SpringData springData3, SpringData springData4, SpringData springData5, SpringData springData6, float f, float f2, float f3, int i, int i2, float f4, float f5, float f6, float f7, float f8, BezierData bezierData) {
        return new PressParams(springData, springData2, springData3, springData4, springData5, springData6, f, f2, f3, i, i2, f4, f5, f6, f7, f8, bezierData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PressParams)) {
            return false;
        }
        PressParams pressParams = (PressParams) obj;
        return Intrinsics.areEqual(this.jellyPressSpring, pressParams.jellyPressSpring) && Intrinsics.areEqual(this.jellyHandupSpring, pressParams.jellyHandupSpring) && Intrinsics.areEqual(this.candyPressSpring, pressParams.candyPressSpring) && Intrinsics.areEqual(this.candyHandUpSpring, pressParams.candyHandUpSpring) && Intrinsics.areEqual(this.enlargePressSpring, pressParams.enlargePressSpring) && Intrinsics.areEqual(this.enlargeHandUpSpring, pressParams.enlargeHandUpSpring) && Float.compare(this.enlargeScaleRangeMin, pressParams.enlargeScaleRangeMin) == 0 && Float.compare(this.enlargeScaleRangeMax, pressParams.enlargeScaleRangeMax) == 0 && Float.compare(this.aspectActivationThreshold, pressParams.aspectActivationThreshold) == 0 && this.minAreaWidthDp == pressParams.minAreaWidthDp && this.maxAreaWidthDp == pressParams.maxAreaWidthDp && Float.compare(this.scaleRangeMin, pressParams.scaleRangeMin) == 0 && Float.compare(this.scaleRangeMax, pressParams.scaleRangeMax) == 0 && Float.compare(this.aspectExtremeRatio, pressParams.aspectExtremeRatio) == 0 && Float.compare(this.aspectBaseScale, pressParams.aspectBaseScale) == 0 && Float.compare(this.aspectExtremeScale, pressParams.aspectExtremeScale) == 0 && Intrinsics.areEqual(this.bezier, pressParams.bezier);
    }

    public final float getAspectActivationThreshold() {
        return this.aspectActivationThreshold;
    }

    public final float getAspectBaseScale() {
        return this.aspectBaseScale;
    }

    public final float getAspectExtremeRatio() {
        return this.aspectExtremeRatio;
    }

    public final float getAspectExtremeScale() {
        return this.aspectExtremeScale;
    }

    public final BezierData getBezier() {
        return this.bezier;
    }

    public final SpringData getCandyHandUpSpring() {
        return this.candyHandUpSpring;
    }

    public final SpringData getCandyPressSpring() {
        return this.candyPressSpring;
    }

    public final SpringData getEnlargeHandUpSpring() {
        return this.enlargeHandUpSpring;
    }

    public final SpringData getEnlargePressSpring() {
        return this.enlargePressSpring;
    }

    public final float getEnlargeScaleRangeMax() {
        return this.enlargeScaleRangeMax;
    }

    public final float getEnlargeScaleRangeMin() {
        return this.enlargeScaleRangeMin;
    }

    public final SpringData getJellyHandupSpring() {
        return this.jellyHandupSpring;
    }

    public final SpringData getJellyPressSpring() {
        return this.jellyPressSpring;
    }

    public final int getMaxAreaWidthDp() {
        return this.maxAreaWidthDp;
    }

    public final int getMinAreaWidthDp() {
        return this.minAreaWidthDp;
    }

    public final float getScaleRangeMax() {
        return this.scaleRangeMax;
    }

    public final float getScaleRangeMin() {
        return this.scaleRangeMin;
    }

    public final int hashCode() {
        return this.bezier.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.aspectExtremeScale, ChangeSize$$ExternalSyntheticOutline0.m(this.aspectBaseScale, ChangeSize$$ExternalSyntheticOutline0.m(this.aspectExtremeRatio, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleRangeMax, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleRangeMin, MonoSpline$$ExternalSyntheticOutline0.m(this.maxAreaWidthDp, MonoSpline$$ExternalSyntheticOutline0.m(this.minAreaWidthDp, ChangeSize$$ExternalSyntheticOutline0.m(this.aspectActivationThreshold, ChangeSize$$ExternalSyntheticOutline0.m(this.enlargeScaleRangeMax, ChangeSize$$ExternalSyntheticOutline0.m(this.enlargeScaleRangeMin, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.enlargeHandUpSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.enlargePressSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.candyHandUpSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.candyPressSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.jellyHandupSpring, this.jellyPressSpring.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setAspectActivationThreshold(float f) {
        this.aspectActivationThreshold = f;
    }

    public final void setAspectBaseScale(float f) {
        this.aspectBaseScale = f;
    }

    public final void setAspectExtremeRatio(float f) {
        this.aspectExtremeRatio = f;
    }

    public final void setAspectExtremeScale(float f) {
        this.aspectExtremeScale = f;
    }

    public final void setBezier(BezierData bezierData) {
        this.bezier = bezierData;
    }

    public final void setCandyHandUpSpring(SpringData springData) {
        this.candyHandUpSpring = springData;
    }

    public final void setCandyPressSpring(SpringData springData) {
        this.candyPressSpring = springData;
    }

    public final void setEnlargeHandUpSpring(SpringData springData) {
        this.enlargeHandUpSpring = springData;
    }

    public final void setEnlargePressSpring(SpringData springData) {
        this.enlargePressSpring = springData;
    }

    public final void setEnlargeScaleRangeMax(float f) {
        this.enlargeScaleRangeMax = f;
    }

    public final void setEnlargeScaleRangeMin(float f) {
        this.enlargeScaleRangeMin = f;
    }

    public final void setJellyHandupSpring(SpringData springData) {
        this.jellyHandupSpring = springData;
    }

    public final void setJellyPressSpring(SpringData springData) {
        this.jellyPressSpring = springData;
    }

    public final void setMaxAreaWidthDp(int i) {
        this.maxAreaWidthDp = i;
    }

    public final void setMinAreaWidthDp(int i) {
        this.minAreaWidthDp = i;
    }

    public final void setScaleRangeMax(float f) {
        this.scaleRangeMax = f;
    }

    public final void setScaleRangeMin(float f) {
        this.scaleRangeMin = f;
    }

    public String toString() {
        return "PressParams(jellyPressSpring=" + this.jellyPressSpring + ", jellyHandupSpring=" + this.jellyHandupSpring + ", candyPressSpring=" + this.candyPressSpring + ", candyHandUpSpring=" + this.candyHandUpSpring + ", enlargePressSpring=" + this.enlargePressSpring + ", enlargeHandUpSpring=" + this.enlargeHandUpSpring + ", enlargeScaleRangeMin=" + this.enlargeScaleRangeMin + ", enlargeScaleRangeMax=" + this.enlargeScaleRangeMax + ", aspectActivationThreshold=" + this.aspectActivationThreshold + ", minAreaWidthDp=" + this.minAreaWidthDp + ", maxAreaWidthDp=" + this.maxAreaWidthDp + ", scaleRangeMin=" + this.scaleRangeMin + ", scaleRangeMax=" + this.scaleRangeMax + ", aspectExtremeRatio=" + this.aspectExtremeRatio + ", aspectBaseScale=" + this.aspectBaseScale + ", aspectExtremeScale=" + this.aspectExtremeScale + ", bezier=" + this.bezier + ')';
    }
}
