package com.coui.appcompat.passworddial.gesture;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialMediumFoldAlignParams {
    public static final Companion Companion = new Companion();
    public float alignEpsilonPx;
    public float catchUpBoostMax;
    public float catchUpGain;
    public float convergeResponse;
    public float errorReferencePx;
    public float minCatchUpResponse;
    public float rapidSwitchWindowMs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PasswordDialMediumFoldAlignParams(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.catchUpGain = f;
        this.catchUpBoostMax = f2;
        this.minCatchUpResponse = f3;
        this.convergeResponse = f4;
        this.errorReferencePx = f5;
        this.rapidSwitchWindowMs = f6;
        this.alignEpsilonPx = f7;
    }

    public static /* synthetic */ void getAlignEpsilonPx$annotations() {
    }

    public static /* synthetic */ void getCatchUpBoostMax$annotations() {
    }

    public static /* synthetic */ void getCatchUpGain$annotations() {
    }

    public static /* synthetic */ void getConvergeResponse$annotations() {
    }

    public static /* synthetic */ void getErrorReferencePx$annotations() {
    }

    public static /* synthetic */ void getMinCatchUpResponse$annotations() {
    }

    public static /* synthetic */ void getRapidSwitchWindowMs$annotations() {
    }

    public final PasswordDialMediumFoldAlignParams copy(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        return new PasswordDialMediumFoldAlignParams(f, f2, f3, f4, f5, f6, f7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialMediumFoldAlignParams)) {
            return false;
        }
        PasswordDialMediumFoldAlignParams passwordDialMediumFoldAlignParams = (PasswordDialMediumFoldAlignParams) obj;
        return Float.compare(this.catchUpGain, passwordDialMediumFoldAlignParams.catchUpGain) == 0 && Float.compare(this.catchUpBoostMax, passwordDialMediumFoldAlignParams.catchUpBoostMax) == 0 && Float.compare(this.minCatchUpResponse, passwordDialMediumFoldAlignParams.minCatchUpResponse) == 0 && Float.compare(this.convergeResponse, passwordDialMediumFoldAlignParams.convergeResponse) == 0 && Float.compare(this.errorReferencePx, passwordDialMediumFoldAlignParams.errorReferencePx) == 0 && Float.compare(this.rapidSwitchWindowMs, passwordDialMediumFoldAlignParams.rapidSwitchWindowMs) == 0 && Float.compare(this.alignEpsilonPx, passwordDialMediumFoldAlignParams.alignEpsilonPx) == 0;
    }

    public final float getAlignEpsilonPx() {
        return this.alignEpsilonPx;
    }

    public final float getCatchUpBoostMax() {
        return this.catchUpBoostMax;
    }

    public final float getCatchUpGain() {
        return this.catchUpGain;
    }

    public final float getConvergeResponse() {
        return this.convergeResponse;
    }

    public final float getErrorReferencePx() {
        return this.errorReferencePx;
    }

    public final float getMinCatchUpResponse() {
        return this.minCatchUpResponse;
    }

    public final float getRapidSwitchWindowMs() {
        return this.rapidSwitchWindowMs;
    }

    public final int hashCode() {
        return Float.hashCode(this.alignEpsilonPx) + ChangeSize$$ExternalSyntheticOutline0.m(this.rapidSwitchWindowMs, ChangeSize$$ExternalSyntheticOutline0.m(this.errorReferencePx, ChangeSize$$ExternalSyntheticOutline0.m(this.convergeResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.minCatchUpResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.catchUpBoostMax, Float.hashCode(this.catchUpGain) * 31, 31), 31), 31), 31), 31);
    }

    public final void setAlignEpsilonPx(float f) {
        this.alignEpsilonPx = f;
    }

    public final void setCatchUpBoostMax(float f) {
        this.catchUpBoostMax = f;
    }

    public final void setCatchUpGain(float f) {
        this.catchUpGain = f;
    }

    public final void setConvergeResponse(float f) {
        this.convergeResponse = f;
    }

    public final void setErrorReferencePx(float f) {
        this.errorReferencePx = f;
    }

    public final void setMinCatchUpResponse(float f) {
        this.minCatchUpResponse = f;
    }

    public final void setRapidSwitchWindowMs(float f) {
        this.rapidSwitchWindowMs = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialMediumFoldAlignParams(catchUpGain=");
        sb.append(this.catchUpGain);
        sb.append(", catchUpBoostMax=");
        sb.append(this.catchUpBoostMax);
        sb.append(", minCatchUpResponse=");
        sb.append(this.minCatchUpResponse);
        sb.append(", convergeResponse=");
        sb.append(this.convergeResponse);
        sb.append(", errorReferencePx=");
        sb.append(this.errorReferencePx);
        sb.append(", rapidSwitchWindowMs=");
        sb.append(this.rapidSwitchWindowMs);
        sb.append(", alignEpsilonPx=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.alignEpsilonPx, ')');
    }
}
