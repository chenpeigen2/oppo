package com.android.systemui.statusbar.notification;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PropertyData {
    private SpringAnimation animator;
    private Runnable delayRunnable;
    private DynamicAnimation.OnAnimationUpdateListener doubleOvershootAvoidingListener;
    private Function1 endedBeforeStartingCleanupHandler;
    public float finalValue;
    public float offset;
    public float startOffset;

    public PropertyData(float f, float f2, SpringAnimation springAnimation, Runnable runnable, Function1 function1, float f3, DynamicAnimation.OnAnimationUpdateListener onAnimationUpdateListener) {
        this.finalValue = f;
        this.offset = f2;
        this.animator = springAnimation;
        this.delayRunnable = runnable;
        this.endedBeforeStartingCleanupHandler = function1;
        this.startOffset = f3;
        this.doubleOvershootAvoidingListener = onAnimationUpdateListener;
    }

    public final SpringAnimation component3() {
        return this.animator;
    }

    public final Runnable component4() {
        return this.delayRunnable;
    }

    public final Function1 component5() {
        return this.endedBeforeStartingCleanupHandler;
    }

    public final DynamicAnimation.OnAnimationUpdateListener component7() {
        return this.doubleOvershootAvoidingListener;
    }

    public final PropertyData copy(float f, float f2, SpringAnimation springAnimation, Runnable runnable, Function1 function1, float f3, DynamicAnimation.OnAnimationUpdateListener onAnimationUpdateListener) {
        return new PropertyData(f, f2, springAnimation, runnable, function1, f3, onAnimationUpdateListener);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropertyData)) {
            return false;
        }
        PropertyData propertyData = (PropertyData) obj;
        return Float.compare(this.finalValue, propertyData.finalValue) == 0 && Float.compare(this.offset, propertyData.offset) == 0 && Intrinsics.areEqual(this.animator, propertyData.animator) && Intrinsics.areEqual(this.delayRunnable, propertyData.delayRunnable) && Intrinsics.areEqual(this.endedBeforeStartingCleanupHandler, propertyData.endedBeforeStartingCleanupHandler) && Float.compare(this.startOffset, propertyData.startOffset) == 0 && Intrinsics.areEqual(this.doubleOvershootAvoidingListener, propertyData.doubleOvershootAvoidingListener);
    }

    public final SpringAnimation getAnimator() {
        return this.animator;
    }

    public final Runnable getDelayRunnable() {
        return this.delayRunnable;
    }

    public final DynamicAnimation.OnAnimationUpdateListener getDoubleOvershootAvoidingListener() {
        return this.doubleOvershootAvoidingListener;
    }

    public final Function1 getEndedBeforeStartingCleanupHandler() {
        return this.endedBeforeStartingCleanupHandler;
    }

    public final float getFinalValue() {
        return this.finalValue;
    }

    public final float getOffset() {
        return this.offset;
    }

    public final float getStartOffset() {
        return this.startOffset;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.offset, Float.hashCode(this.finalValue) * 31, 31);
        SpringAnimation springAnimation = this.animator;
        int iHashCode = (iM + (springAnimation == null ? 0 : springAnimation.hashCode())) * 31;
        Runnable runnable = this.delayRunnable;
        int iHashCode2 = (iHashCode + (runnable == null ? 0 : runnable.hashCode())) * 31;
        Function1 function1 = this.endedBeforeStartingCleanupHandler;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m(this.startOffset, (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31, 31);
        DynamicAnimation.OnAnimationUpdateListener onAnimationUpdateListener = this.doubleOvershootAvoidingListener;
        return iM2 + (onAnimationUpdateListener != null ? onAnimationUpdateListener.hashCode() : 0);
    }

    public final void setAnimator(SpringAnimation springAnimation) {
        this.animator = springAnimation;
    }

    public final void setDelayRunnable(Runnable runnable) {
        this.delayRunnable = runnable;
    }

    public final void setDoubleOvershootAvoidingListener(DynamicAnimation.OnAnimationUpdateListener onAnimationUpdateListener) {
        this.doubleOvershootAvoidingListener = onAnimationUpdateListener;
    }

    public final void setEndedBeforeStartingCleanupHandler(Function1 function1) {
        this.endedBeforeStartingCleanupHandler = function1;
    }

    public final void setFinalValue(float f) {
        this.finalValue = f;
    }

    public final void setOffset(float f) {
        this.offset = f;
    }

    public final void setStartOffset(float f) {
        this.startOffset = f;
    }

    public String toString() {
        float f = this.finalValue;
        float f2 = this.offset;
        SpringAnimation springAnimation = this.animator;
        Runnable runnable = this.delayRunnable;
        Function1 function1 = this.endedBeforeStartingCleanupHandler;
        float f3 = this.startOffset;
        DynamicAnimation.OnAnimationUpdateListener onAnimationUpdateListener = this.doubleOvershootAvoidingListener;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("PropertyData(finalValue=", f, ", offset=", f2, ", animator=");
        sbM.append(springAnimation);
        sbM.append(", delayRunnable=");
        sbM.append(runnable);
        sbM.append(", endedBeforeStartingCleanupHandler=");
        sbM.append(function1);
        sbM.append(", startOffset=");
        sbM.append(f3);
        sbM.append(", doubleOvershootAvoidingListener=");
        sbM.append(onAnimationUpdateListener);
        sbM.append(")");
        return sbM.toString();
    }
}
