package com.android.systemui.haptics.slider;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SliderHapticFeedbackConfig {
    public final float additionalVelocityMaxBump;
    public final float deltaMillisForDragInterval;
    public final float deltaProgressForDragThreshold;
    public final float exponent;
    private final SliderHapticFeedbackFilter filter;
    public final float lowerBookendScale;
    public final float maxVelocityToScale;
    public final int numberOfLowTicks;
    public final float progressBasedDragMaxScale;
    public final float progressBasedDragMinScale;
    public final float progressInterpolatorFactor;
    public final float sliderStepSize;
    public final float upperBookendScale;
    public final int velocityAxis;
    public final float velocityInterpolatorFactor;

    public /* synthetic */ SliderHapticFeedbackConfig(float f, float f2, float f3, float f4, int i, float f5, float f6, float f7, SliderHapticFeedbackFilter sliderHapticFeedbackFilter, int i2) {
        this(1.0f, 1.0f, (i2 & 4) != 0 ? 0.0f : f, (i2 & 8) != 0 ? 0.2f : f2, (i2 & 16) != 0 ? 0.15f : f3, 0.0f, (i2 & 64) != 0 ? 0.015f : f4, (i2 & 128) != 0 ? 5 : i, (i2 & 256) != 0 ? 2000.0f : f5, 0, 1.0f, (i2 & 2048) != 0 ? 0.05f : f6, 1.1235955f, (i2 & 8192) != 0 ? 0.0f : f7, (i2 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? new SliderHapticFeedbackFilter(false, 3) : sliderHapticFeedbackFilter);
    }

    public final SliderHapticFeedbackFilter component15() {
        return this.filter;
    }

    public final SliderHapticFeedbackConfig copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, float f8, int i2, float f9, float f10, float f11, float f12, SliderHapticFeedbackFilter sliderHapticFeedbackFilter) {
        return new SliderHapticFeedbackConfig(f, f2, f3, f4, f5, f6, f7, i, f8, i2, f9, f10, f11, f12, sliderHapticFeedbackFilter);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SliderHapticFeedbackConfig)) {
            return false;
        }
        SliderHapticFeedbackConfig sliderHapticFeedbackConfig = (SliderHapticFeedbackConfig) obj;
        return Float.compare(this.velocityInterpolatorFactor, sliderHapticFeedbackConfig.velocityInterpolatorFactor) == 0 && Float.compare(this.progressInterpolatorFactor, sliderHapticFeedbackConfig.progressInterpolatorFactor) == 0 && Float.compare(this.progressBasedDragMinScale, sliderHapticFeedbackConfig.progressBasedDragMinScale) == 0 && Float.compare(this.progressBasedDragMaxScale, sliderHapticFeedbackConfig.progressBasedDragMaxScale) == 0 && Float.compare(this.additionalVelocityMaxBump, sliderHapticFeedbackConfig.additionalVelocityMaxBump) == 0 && Float.compare(this.deltaMillisForDragInterval, sliderHapticFeedbackConfig.deltaMillisForDragInterval) == 0 && Float.compare(this.deltaProgressForDragThreshold, sliderHapticFeedbackConfig.deltaProgressForDragThreshold) == 0 && this.numberOfLowTicks == sliderHapticFeedbackConfig.numberOfLowTicks && Float.compare(this.maxVelocityToScale, sliderHapticFeedbackConfig.maxVelocityToScale) == 0 && this.velocityAxis == sliderHapticFeedbackConfig.velocityAxis && Float.compare(this.upperBookendScale, sliderHapticFeedbackConfig.upperBookendScale) == 0 && Float.compare(this.lowerBookendScale, sliderHapticFeedbackConfig.lowerBookendScale) == 0 && Float.compare(this.exponent, sliderHapticFeedbackConfig.exponent) == 0 && Float.compare(this.sliderStepSize, sliderHapticFeedbackConfig.sliderStepSize) == 0 && Intrinsics.areEqual(this.filter, sliderHapticFeedbackConfig.filter);
    }

    public final float getAdditionalVelocityMaxBump() {
        return this.additionalVelocityMaxBump;
    }

    public final float getDeltaMillisForDragInterval() {
        return this.deltaMillisForDragInterval;
    }

    public final float getDeltaProgressForDragThreshold() {
        return this.deltaProgressForDragThreshold;
    }

    public final float getExponent() {
        return this.exponent;
    }

    public final SliderHapticFeedbackFilter getFilter() {
        return this.filter;
    }

    public final float getLowerBookendScale() {
        return this.lowerBookendScale;
    }

    public final float getMaxVelocityToScale() {
        return this.maxVelocityToScale;
    }

    public final int getNumberOfLowTicks() {
        return this.numberOfLowTicks;
    }

    public final float getProgressBasedDragMaxScale() {
        return this.progressBasedDragMaxScale;
    }

    public final float getProgressBasedDragMinScale() {
        return this.progressBasedDragMinScale;
    }

    public final float getProgressInterpolatorFactor() {
        return this.progressInterpolatorFactor;
    }

    public final float getSliderStepSize() {
        return this.sliderStepSize;
    }

    public final float getUpperBookendScale() {
        return this.upperBookendScale;
    }

    public final int getVelocityAxis() {
        return this.velocityAxis;
    }

    public final float getVelocityInterpolatorFactor() {
        return this.velocityInterpolatorFactor;
    }

    public final int hashCode() {
        return this.filter.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.sliderStepSize, ChangeSize$$ExternalSyntheticOutline0.m(this.exponent, ChangeSize$$ExternalSyntheticOutline0.m(this.lowerBookendScale, ChangeSize$$ExternalSyntheticOutline0.m(this.upperBookendScale, MonoSpline$$ExternalSyntheticOutline0.m(this.velocityAxis, ChangeSize$$ExternalSyntheticOutline0.m(this.maxVelocityToScale, MonoSpline$$ExternalSyntheticOutline0.m(this.numberOfLowTicks, ChangeSize$$ExternalSyntheticOutline0.m(this.deltaProgressForDragThreshold, ChangeSize$$ExternalSyntheticOutline0.m(this.deltaMillisForDragInterval, ChangeSize$$ExternalSyntheticOutline0.m(this.additionalVelocityMaxBump, ChangeSize$$ExternalSyntheticOutline0.m(this.progressBasedDragMaxScale, ChangeSize$$ExternalSyntheticOutline0.m(this.progressBasedDragMinScale, ChangeSize$$ExternalSyntheticOutline0.m(this.progressInterpolatorFactor, Float.hashCode(this.velocityInterpolatorFactor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        SliderHapticFeedbackFilter sliderHapticFeedbackFilter = this.filter;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("SliderHapticFeedbackConfig(velocityInterpolatorFactor=", this.velocityInterpolatorFactor, ", progressInterpolatorFactor=", this.progressInterpolatorFactor, ", progressBasedDragMinScale=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.progressBasedDragMinScale, ", progressBasedDragMaxScale=", this.progressBasedDragMaxScale, ", additionalVelocityMaxBump=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.additionalVelocityMaxBump, ", deltaMillisForDragInterval=", this.deltaMillisForDragInterval, ", deltaProgressForDragThreshold=");
        ChildHelper$$ExternalSyntheticOutline0.m(this.deltaProgressForDragThreshold, this.numberOfLowTicks, ", numberOfLowTicks=", ", maxVelocityToScale=", sbM);
        ChildHelper$$ExternalSyntheticOutline0.m(this.maxVelocityToScale, this.velocityAxis, ", velocityAxis=", ", upperBookendScale=", sbM);
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.upperBookendScale, ", lowerBookendScale=", this.lowerBookendScale, ", exponent=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.exponent, ", sliderStepSize=", this.sliderStepSize, ", filter=");
        sbM.append(sliderHapticFeedbackFilter);
        sbM.append(")");
        return sbM.toString();
    }

    public SliderHapticFeedbackConfig(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, float f8, int i2, float f9, float f10, float f11, float f12, SliderHapticFeedbackFilter sliderHapticFeedbackFilter) {
        this.velocityInterpolatorFactor = f;
        this.progressInterpolatorFactor = f2;
        this.progressBasedDragMinScale = f3;
        this.progressBasedDragMaxScale = f4;
        this.additionalVelocityMaxBump = f5;
        this.deltaMillisForDragInterval = f6;
        this.deltaProgressForDragThreshold = f7;
        this.numberOfLowTicks = i;
        this.maxVelocityToScale = f8;
        this.velocityAxis = i2;
        this.upperBookendScale = f9;
        this.lowerBookendScale = f10;
        this.exponent = f11;
        this.sliderStepSize = f12;
        this.filter = sliderHapticFeedbackFilter;
    }
}
