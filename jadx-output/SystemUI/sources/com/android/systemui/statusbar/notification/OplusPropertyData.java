package com.android.systemui.statusbar.notification;

import android.util.Property;
import android.view.View;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.mergeanimator.OplusMergedAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPropertyData {
    private COUISpringAnimation animator;
    private Property<View, Float> bindProperty;
    private Runnable delayRunnable;
    public float finalValue;
    public boolean forceSetFinalValue;
    private OplusMergedAnimator mergedAnimator;
    public float offset;
    public float startValue;

    public OplusPropertyData(float f, float f2, float f3, COUISpringAnimation cOUISpringAnimation, Runnable runnable, OplusMergedAnimator oplusMergedAnimator, Property<View, Float> property, boolean z) {
        this.startValue = f;
        this.finalValue = f2;
        this.offset = f3;
        this.animator = cOUISpringAnimation;
        this.delayRunnable = runnable;
        this.mergedAnimator = oplusMergedAnimator;
        this.bindProperty = property;
        this.forceSetFinalValue = z;
    }

    public final COUISpringAnimation component4() {
        return this.animator;
    }

    public final Runnable component5() {
        return this.delayRunnable;
    }

    public final OplusMergedAnimator component6() {
        return this.mergedAnimator;
    }

    public final Property<View, Float> component7() {
        return this.bindProperty;
    }

    public final OplusPropertyData copy(float f, float f2, float f3, COUISpringAnimation cOUISpringAnimation, Runnable runnable, OplusMergedAnimator oplusMergedAnimator, Property<View, Float> property, boolean z) {
        return new OplusPropertyData(f, f2, f3, cOUISpringAnimation, runnable, oplusMergedAnimator, property, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusPropertyData)) {
            return false;
        }
        OplusPropertyData oplusPropertyData = (OplusPropertyData) obj;
        return Float.compare(this.startValue, oplusPropertyData.startValue) == 0 && Float.compare(this.finalValue, oplusPropertyData.finalValue) == 0 && Float.compare(this.offset, oplusPropertyData.offset) == 0 && Intrinsics.areEqual(this.animator, oplusPropertyData.animator) && Intrinsics.areEqual(this.delayRunnable, oplusPropertyData.delayRunnable) && Intrinsics.areEqual(this.mergedAnimator, oplusPropertyData.mergedAnimator) && Intrinsics.areEqual(this.bindProperty, oplusPropertyData.bindProperty) && this.forceSetFinalValue == oplusPropertyData.forceSetFinalValue;
    }

    public final COUISpringAnimation getAnimator() {
        return this.animator;
    }

    public final Property<View, Float> getBindProperty() {
        return this.bindProperty;
    }

    public final Runnable getDelayRunnable() {
        return this.delayRunnable;
    }

    public final float getFinalValue() {
        return this.finalValue;
    }

    public final boolean getForceSetFinalValue() {
        return this.forceSetFinalValue;
    }

    public final OplusMergedAnimator getMergedAnimator() {
        return this.mergedAnimator;
    }

    public final float getOffset() {
        return this.offset;
    }

    public final float getStartValue() {
        return this.startValue;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.offset, ChangeSize$$ExternalSyntheticOutline0.m(this.finalValue, Float.hashCode(this.startValue) * 31, 31), 31);
        COUISpringAnimation cOUISpringAnimation = this.animator;
        int iHashCode = (iM + (cOUISpringAnimation == null ? 0 : cOUISpringAnimation.hashCode())) * 31;
        Runnable runnable = this.delayRunnable;
        int iHashCode2 = (iHashCode + (runnable == null ? 0 : runnable.hashCode())) * 31;
        OplusMergedAnimator oplusMergedAnimator = this.mergedAnimator;
        int iHashCode3 = (iHashCode2 + (oplusMergedAnimator == null ? 0 : oplusMergedAnimator.hashCode())) * 31;
        Property<View, Float> property = this.bindProperty;
        return Boolean.hashCode(this.forceSetFinalValue) + ((iHashCode3 + (property != null ? property.hashCode() : 0)) * 31);
    }

    public final boolean isRunning() {
        OplusMergedAnimator oplusMergedAnimator;
        COUISpringAnimation cOUISpringAnimation = this.animator;
        return (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) || ((oplusMergedAnimator = this.mergedAnimator) != null && oplusMergedAnimator.getAnimation().mRunning);
    }

    public final void setAnimator(COUISpringAnimation cOUISpringAnimation) {
        this.animator = cOUISpringAnimation;
    }

    public final void setBindProperty(Property<View, Float> property) {
        this.bindProperty = property;
    }

    public final void setDelayRunnable(Runnable runnable) {
        this.delayRunnable = runnable;
    }

    public final void setFinalValue(float f) {
        this.finalValue = f;
    }

    public final void setForceSetFinalValue(boolean z) {
        this.forceSetFinalValue = z;
    }

    public final void setMergedAnimator(OplusMergedAnimator oplusMergedAnimator) {
        this.mergedAnimator = oplusMergedAnimator;
    }

    public final void setOffset(float f) {
        this.offset = f;
    }

    public final void setStartValue(float f) {
        this.startValue = f;
    }

    public String toString() {
        float f = this.startValue;
        float f2 = this.finalValue;
        float f3 = this.offset;
        COUISpringAnimation cOUISpringAnimation = this.animator;
        Runnable runnable = this.delayRunnable;
        OplusMergedAnimator oplusMergedAnimator = this.mergedAnimator;
        Property<View, Float> property = this.bindProperty;
        boolean z = this.forceSetFinalValue;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("OplusPropertyData(startValue=", f, ", finalValue=", f2, ", offset=");
        sbM.append(f3);
        sbM.append(", animator=");
        sbM.append(cOUISpringAnimation);
        sbM.append(", delayRunnable=");
        sbM.append(runnable);
        sbM.append(", mergedAnimator=");
        sbM.append(oplusMergedAnimator);
        sbM.append(", bindProperty=");
        sbM.append(property);
        sbM.append(", forceSetFinalValue=");
        sbM.append(z);
        sbM.append(")");
        return sbM.toString();
    }
}
