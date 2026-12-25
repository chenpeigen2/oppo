package com.coui.appcompat.passworddial.gesture;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.appcompat.anim.param.PopupGravityMotionParams$$ExternalSyntheticOutline0;
import com.coui.iola.SpringData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PasswordDialChainParams {
    public static final Companion Companion = new Companion();
    public float dragBlendDuration;
    public float dragResponseStep;
    private SpringData dragSpring;
    public float maxDragResponse;
    public float releaseBlendDuration;
    public float releaseBounceVelocityDelta;
    public float releaseResponseStep;
    public float releaseResponseVelocityDelta;
    private SpringData releaseSpring;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PasswordDialChainParams(SpringData springData, SpringData springData2, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.dragSpring = springData;
        this.releaseSpring = springData2;
        this.dragResponseStep = f;
        this.maxDragResponse = f2;
        this.releaseResponseStep = f3;
        this.dragBlendDuration = f4;
        this.releaseBlendDuration = f5;
        this.releaseResponseVelocityDelta = f6;
        this.releaseBounceVelocityDelta = f7;
    }

    public static /* synthetic */ void getDragBlendDuration$annotations() {
    }

    public static /* synthetic */ void getDragResponseStep$annotations() {
    }

    public static /* synthetic */ void getDragSpring$annotations() {
    }

    public static /* synthetic */ void getMaxDragResponse$annotations() {
    }

    public static /* synthetic */ void getReleaseBlendDuration$annotations() {
    }

    public static /* synthetic */ void getReleaseBounceVelocityDelta$annotations() {
    }

    public static /* synthetic */ void getReleaseResponseStep$annotations() {
    }

    public static /* synthetic */ void getReleaseResponseVelocityDelta$annotations() {
    }

    public static /* synthetic */ void getReleaseSpring$annotations() {
    }

    public final SpringData component1() {
        return this.dragSpring;
    }

    public final SpringData component2() {
        return this.releaseSpring;
    }

    public final PasswordDialChainParams copy(SpringData springData, SpringData springData2, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        return new PasswordDialChainParams(springData, springData2, f, f2, f3, f4, f5, f6, f7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialChainParams)) {
            return false;
        }
        PasswordDialChainParams passwordDialChainParams = (PasswordDialChainParams) obj;
        return Intrinsics.areEqual(this.dragSpring, passwordDialChainParams.dragSpring) && Intrinsics.areEqual(this.releaseSpring, passwordDialChainParams.releaseSpring) && Float.compare(this.dragResponseStep, passwordDialChainParams.dragResponseStep) == 0 && Float.compare(this.maxDragResponse, passwordDialChainParams.maxDragResponse) == 0 && Float.compare(this.releaseResponseStep, passwordDialChainParams.releaseResponseStep) == 0 && Float.compare(this.dragBlendDuration, passwordDialChainParams.dragBlendDuration) == 0 && Float.compare(this.releaseBlendDuration, passwordDialChainParams.releaseBlendDuration) == 0 && Float.compare(this.releaseResponseVelocityDelta, passwordDialChainParams.releaseResponseVelocityDelta) == 0 && Float.compare(this.releaseBounceVelocityDelta, passwordDialChainParams.releaseBounceVelocityDelta) == 0;
    }

    public final float getDragBlendDuration() {
        return this.dragBlendDuration;
    }

    public final float getDragResponseStep() {
        return this.dragResponseStep;
    }

    public final SpringData getDragSpring() {
        return this.dragSpring;
    }

    public final float getMaxDragResponse() {
        return this.maxDragResponse;
    }

    public final float getReleaseBlendDuration() {
        return this.releaseBlendDuration;
    }

    public final float getReleaseBounceVelocityDelta() {
        return this.releaseBounceVelocityDelta;
    }

    public final float getReleaseResponseStep() {
        return this.releaseResponseStep;
    }

    public final float getReleaseResponseVelocityDelta() {
        return this.releaseResponseVelocityDelta;
    }

    public final SpringData getReleaseSpring() {
        return this.releaseSpring;
    }

    public final int hashCode() {
        return Float.hashCode(this.releaseBounceVelocityDelta) + ChangeSize$$ExternalSyntheticOutline0.m(this.releaseResponseVelocityDelta, ChangeSize$$ExternalSyntheticOutline0.m(this.releaseBlendDuration, ChangeSize$$ExternalSyntheticOutline0.m(this.dragBlendDuration, ChangeSize$$ExternalSyntheticOutline0.m(this.releaseResponseStep, ChangeSize$$ExternalSyntheticOutline0.m(this.maxDragResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.dragResponseStep, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.releaseSpring, this.dragSpring.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setDragBlendDuration(float f) {
        this.dragBlendDuration = f;
    }

    public final void setDragResponseStep(float f) {
        this.dragResponseStep = f;
    }

    public final void setDragSpring(SpringData springData) {
        this.dragSpring = springData;
    }

    public final void setMaxDragResponse(float f) {
        this.maxDragResponse = f;
    }

    public final void setReleaseBlendDuration(float f) {
        this.releaseBlendDuration = f;
    }

    public final void setReleaseBounceVelocityDelta(float f) {
        this.releaseBounceVelocityDelta = f;
    }

    public final void setReleaseResponseStep(float f) {
        this.releaseResponseStep = f;
    }

    public final void setReleaseResponseVelocityDelta(float f) {
        this.releaseResponseVelocityDelta = f;
    }

    public final void setReleaseSpring(SpringData springData) {
        this.releaseSpring = springData;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialChainParams(dragSpring=");
        sb.append(this.dragSpring);
        sb.append(", releaseSpring=");
        sb.append(this.releaseSpring);
        sb.append(", dragResponseStep=");
        sb.append(this.dragResponseStep);
        sb.append(", maxDragResponse=");
        sb.append(this.maxDragResponse);
        sb.append(", releaseResponseStep=");
        sb.append(this.releaseResponseStep);
        sb.append(", dragBlendDuration=");
        sb.append(this.dragBlendDuration);
        sb.append(", releaseBlendDuration=");
        sb.append(this.releaseBlendDuration);
        sb.append(", releaseResponseVelocityDelta=");
        sb.append(this.releaseResponseVelocityDelta);
        sb.append(", releaseBounceVelocityDelta=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.releaseBounceVelocityDelta, ')');
    }
}
