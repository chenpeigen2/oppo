package com.coui.animatekit.progressive;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HorizontalProgressiveConfig {
    public float dragBaseResponse;
    public float dragBlendDuration;
    public float dragBounce;
    public float dragResponseStep;
    public float maxDragResponse;
    public float maxReleaseResponse;
    public float maxReleaseVelocityPxPerSecond;
    public float releaseBlendDuration;
    public float releaseBounce;
    public float releaseBounceVelocityDelta;
    public float releaseResponse;
    public float releaseResponseStep;
    public float releaseResponseVelocityDelta;

    public HorizontalProgressiveConfig() {
        this(0.15f, 0.25f, 0.04f, 5.85f, 0.5f, 0.2f, 0.04f, Float.MAX_VALUE, 12000.0f, 0.1f, 0.25f, 0.25f, 0.25f);
    }

    public final HorizontalProgressiveConfig copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        return new HorizontalProgressiveConfig(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HorizontalProgressiveConfig)) {
            return false;
        }
        HorizontalProgressiveConfig horizontalProgressiveConfig = (HorizontalProgressiveConfig) obj;
        return Float.compare(this.dragBaseResponse, horizontalProgressiveConfig.dragBaseResponse) == 0 && Float.compare(this.dragBounce, horizontalProgressiveConfig.dragBounce) == 0 && Float.compare(this.dragResponseStep, horizontalProgressiveConfig.dragResponseStep) == 0 && Float.compare(this.maxDragResponse, horizontalProgressiveConfig.maxDragResponse) == 0 && Float.compare(this.releaseResponse, horizontalProgressiveConfig.releaseResponse) == 0 && Float.compare(this.releaseBounce, horizontalProgressiveConfig.releaseBounce) == 0 && Float.compare(this.releaseResponseStep, horizontalProgressiveConfig.releaseResponseStep) == 0 && Float.compare(this.maxReleaseResponse, horizontalProgressiveConfig.maxReleaseResponse) == 0 && Float.compare(this.maxReleaseVelocityPxPerSecond, horizontalProgressiveConfig.maxReleaseVelocityPxPerSecond) == 0 && Float.compare(this.releaseResponseVelocityDelta, horizontalProgressiveConfig.releaseResponseVelocityDelta) == 0 && Float.compare(this.releaseBounceVelocityDelta, horizontalProgressiveConfig.releaseBounceVelocityDelta) == 0 && Float.compare(this.dragBlendDuration, horizontalProgressiveConfig.dragBlendDuration) == 0 && Float.compare(this.releaseBlendDuration, horizontalProgressiveConfig.releaseBlendDuration) == 0;
    }

    public final float getDragBaseResponse() {
        return this.dragBaseResponse;
    }

    public final float getDragBlendDuration() {
        return this.dragBlendDuration;
    }

    public final float getDragBounce() {
        return this.dragBounce;
    }

    public final float getDragResponseStep() {
        return this.dragResponseStep;
    }

    public final float getMaxDragResponse() {
        return this.maxDragResponse;
    }

    public final float getMaxReleaseResponse() {
        return this.maxReleaseResponse;
    }

    public final float getMaxReleaseVelocityPxPerSecond() {
        return this.maxReleaseVelocityPxPerSecond;
    }

    public final float getReleaseBlendDuration() {
        return this.releaseBlendDuration;
    }

    public final float getReleaseBounce() {
        return this.releaseBounce;
    }

    public final float getReleaseBounceVelocityDelta() {
        return this.releaseBounceVelocityDelta;
    }

    public final float getReleaseResponse() {
        return this.releaseResponse;
    }

    public final float getReleaseResponseStep() {
        return this.releaseResponseStep;
    }

    public final float getReleaseResponseVelocityDelta() {
        return this.releaseResponseVelocityDelta;
    }

    public final int hashCode() {
        return Float.hashCode(this.releaseBlendDuration) + ChangeSize$$ExternalSyntheticOutline0.m(this.dragBlendDuration, ChangeSize$$ExternalSyntheticOutline0.m(this.releaseBounceVelocityDelta, ChangeSize$$ExternalSyntheticOutline0.m(this.releaseResponseVelocityDelta, ChangeSize$$ExternalSyntheticOutline0.m(this.maxReleaseVelocityPxPerSecond, ChangeSize$$ExternalSyntheticOutline0.m(this.maxReleaseResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.releaseResponseStep, ChangeSize$$ExternalSyntheticOutline0.m(this.releaseBounce, ChangeSize$$ExternalSyntheticOutline0.m(this.releaseResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.maxDragResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.dragResponseStep, ChangeSize$$ExternalSyntheticOutline0.m(this.dragBounce, Float.hashCode(this.dragBaseResponse) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setDragBaseResponse(float f) {
        this.dragBaseResponse = f;
    }

    public final void setDragBlendDuration(float f) {
        this.dragBlendDuration = f;
    }

    public final void setDragBounce(float f) {
        this.dragBounce = f;
    }

    public final void setDragResponseStep(float f) {
        this.dragResponseStep = f;
    }

    public final void setMaxDragResponse(float f) {
        this.maxDragResponse = f;
    }

    public final void setMaxReleaseResponse(float f) {
        this.maxReleaseResponse = f;
    }

    public final void setMaxReleaseVelocityPxPerSecond(float f) {
        this.maxReleaseVelocityPxPerSecond = f;
    }

    public final void setReleaseBlendDuration(float f) {
        this.releaseBlendDuration = f;
    }

    public final void setReleaseBounce(float f) {
        this.releaseBounce = f;
    }

    public final void setReleaseBounceVelocityDelta(float f) {
        this.releaseBounceVelocityDelta = f;
    }

    public final void setReleaseResponse(float f) {
        this.releaseResponse = f;
    }

    public final void setReleaseResponseStep(float f) {
        this.releaseResponseStep = f;
    }

    public final void setReleaseResponseVelocityDelta(float f) {
        this.releaseResponseVelocityDelta = f;
    }

    public String toString() {
        float f = this.dragBaseResponse;
        float f2 = this.dragBounce;
        float f3 = this.dragResponseStep;
        float f4 = this.maxDragResponse;
        float f5 = this.releaseResponse;
        float f6 = this.releaseBounce;
        float f7 = this.releaseResponseStep;
        float f8 = this.maxReleaseResponse;
        float f9 = this.maxReleaseVelocityPxPerSecond;
        float f10 = this.releaseResponseVelocityDelta;
        float f11 = this.releaseBounceVelocityDelta;
        float f12 = this.dragBlendDuration;
        float f13 = this.releaseBlendDuration;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("HorizontalProgressiveConfig(dragBaseResponse=", f, ", dragBounce=", f2, ", dragResponseStep=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, ", maxDragResponse=", f4, ", releaseResponse=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f5, ", releaseBounce=", f6, ", releaseResponseStep=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f7, ", maxReleaseResponse=", f8, ", maxReleaseVelocityPxPerSecond=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f9, ", releaseResponseVelocityDelta=", f10, ", releaseBounceVelocityDelta=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f11, ", dragBlendDuration=", f12, ", releaseBlendDuration=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(f13, ")", sbM);
    }

    public HorizontalProgressiveConfig(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        this.dragBaseResponse = f;
        this.dragBounce = f2;
        this.dragResponseStep = f3;
        this.maxDragResponse = f4;
        this.releaseResponse = f5;
        this.releaseBounce = f6;
        this.releaseResponseStep = f7;
        this.maxReleaseResponse = f8;
        this.maxReleaseVelocityPxPerSecond = f9;
        this.releaseResponseVelocityDelta = f10;
        this.releaseBounceVelocityDelta = f11;
        this.dragBlendDuration = f12;
        this.releaseBlendDuration = f13;
    }
}
