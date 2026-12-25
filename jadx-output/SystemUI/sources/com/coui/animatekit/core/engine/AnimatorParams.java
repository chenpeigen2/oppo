package com.coui.animatekit.core.engine;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimatorParams {
    private Integer continueFromKey;
    public float finalValue;
    public float maxValue;
    public float minValue;
    private Float startValue;
    public float startVelocity;

    public AnimatorParams(Float f, float f2, float f3, float f4, float f5, Integer num) {
        this.startValue = f;
        this.finalValue = f2;
        this.startVelocity = f3;
        this.minValue = f4;
        this.maxValue = f5;
        this.continueFromKey = num;
    }

    public final Float component1() {
        return this.startValue;
    }

    public final Integer component6() {
        return this.continueFromKey;
    }

    public final AnimatorParams copy(Float f, float f2, float f3, float f4, float f5, Integer num) {
        return new AnimatorParams(f, f2, f3, f4, f5, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimatorParams)) {
            return false;
        }
        AnimatorParams animatorParams = (AnimatorParams) obj;
        return Intrinsics.areEqual((Object) this.startValue, (Object) animatorParams.startValue) && Float.compare(this.finalValue, animatorParams.finalValue) == 0 && Float.compare(this.startVelocity, animatorParams.startVelocity) == 0 && Float.compare(this.minValue, animatorParams.minValue) == 0 && Float.compare(this.maxValue, animatorParams.maxValue) == 0 && Intrinsics.areEqual(this.continueFromKey, animatorParams.continueFromKey);
    }

    public final Integer getContinueFromKey() {
        return this.continueFromKey;
    }

    public final float getFinalValue() {
        return this.finalValue;
    }

    public final float getMaxValue() {
        return this.maxValue;
    }

    public final float getMinValue() {
        return this.minValue;
    }

    public final Float getStartValue() {
        return this.startValue;
    }

    public final float getStartVelocity() {
        return this.startVelocity;
    }

    public final int hashCode() {
        Float f = this.startValue;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.maxValue, ChangeSize$$ExternalSyntheticOutline0.m(this.minValue, ChangeSize$$ExternalSyntheticOutline0.m(this.startVelocity, ChangeSize$$ExternalSyntheticOutline0.m(this.finalValue, (f == null ? 0 : f.hashCode()) * 31, 31), 31), 31), 31);
        Integer num = this.continueFromKey;
        return iM + (num != null ? num.hashCode() : 0);
    }

    public final void setContinueFromKey(Integer num) {
        this.continueFromKey = num;
    }

    public final void setFinalValue(float f) {
        this.finalValue = f;
    }

    public final void setMaxValue(float f) {
        this.maxValue = f;
    }

    public final void setMinValue(float f) {
        this.minValue = f;
    }

    public final void setStartValue(Float f) {
        this.startValue = f;
    }

    public final void setStartVelocity(float f) {
        this.startVelocity = f;
    }

    public String toString() {
        Float f = this.startValue;
        float f2 = this.finalValue;
        float f3 = this.startVelocity;
        float f4 = this.minValue;
        float f5 = this.maxValue;
        Integer num = this.continueFromKey;
        StringBuilder sb = new StringBuilder("AnimatorParams(startValue=");
        sb.append(f);
        sb.append(", finalValue=");
        sb.append(f2);
        sb.append(", startVelocity=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, f3, ", minValue=", f4, ", maxValue=");
        sb.append(f5);
        sb.append(", continueFromKey=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ AnimatorParams(float f, Float f2) {
        this(f2, f, 0.0f, Float.NEGATIVE_INFINITY, Float.POSITIVE_INFINITY, null);
    }
}
