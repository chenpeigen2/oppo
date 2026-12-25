package com.coui.appcompat.passworddial.gesture;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.appcompat.anim.param.PopupGravityMotionParams$$ExternalSyntheticOutline0;
import com.coui.iola.SpringData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialProgressiveParams {
    public static final Companion Companion = new Companion();
    public boolean chainAnimPreviewExit;
    public boolean gestureDebugEnabled;
    public float gestureRevealTravelDp;
    public float gestureSnapThresholdDp;
    public float keyRevealBlurRadiusDp;
    public float keyRevealDeformAmount;
    public float keyRevealLightPeakIntensity;
    public float keyRevealScaleFrom;
    public float keyRevealScaleTo;
    private SpringData keyRevealSpring;
    public float panelDismissBlurRadiusDp;
    public float panelRevealAlphaMin;
    public float snapFlingRatio;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PasswordDialProgressiveParams(boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, SpringData springData, float f6, float f7, float f8, float f9, float f10) {
        this.gestureDebugEnabled = z;
        this.chainAnimPreviewExit = z2;
        this.gestureRevealTravelDp = f;
        this.gestureSnapThresholdDp = f2;
        this.snapFlingRatio = f3;
        this.panelRevealAlphaMin = f4;
        this.panelDismissBlurRadiusDp = f5;
        this.keyRevealSpring = springData;
        this.keyRevealScaleFrom = f6;
        this.keyRevealScaleTo = f7;
        this.keyRevealBlurRadiusDp = f8;
        this.keyRevealDeformAmount = f9;
        this.keyRevealLightPeakIntensity = f10;
    }

    public static /* synthetic */ void getChainAnimPreviewExit$annotations() {
    }

    public static /* synthetic */ void getGestureDebugEnabled$annotations() {
    }

    public static /* synthetic */ void getGestureRevealTravelDp$annotations() {
    }

    public static /* synthetic */ void getGestureSnapThresholdDp$annotations() {
    }

    public static /* synthetic */ void getKeyRevealBlurRadiusDp$annotations() {
    }

    public static /* synthetic */ void getKeyRevealDeformAmount$annotations() {
    }

    public static /* synthetic */ void getKeyRevealLightPeakIntensity$annotations() {
    }

    public static /* synthetic */ void getKeyRevealScaleFrom$annotations() {
    }

    public static /* synthetic */ void getKeyRevealScaleTo$annotations() {
    }

    public static /* synthetic */ void getKeyRevealSpring$annotations() {
    }

    public static /* synthetic */ void getPanelDismissBlurRadiusDp$annotations() {
    }

    public static /* synthetic */ void getPanelRevealAlphaMin$annotations() {
    }

    public static /* synthetic */ void getSnapFlingRatio$annotations() {
    }

    public final SpringData component8() {
        return this.keyRevealSpring;
    }

    public final PasswordDialProgressiveParams copy(boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, SpringData springData, float f6, float f7, float f8, float f9, float f10) {
        return new PasswordDialProgressiveParams(z, z2, f, f2, f3, f4, f5, springData, f6, f7, f8, f9, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialProgressiveParams)) {
            return false;
        }
        PasswordDialProgressiveParams passwordDialProgressiveParams = (PasswordDialProgressiveParams) obj;
        return this.gestureDebugEnabled == passwordDialProgressiveParams.gestureDebugEnabled && this.chainAnimPreviewExit == passwordDialProgressiveParams.chainAnimPreviewExit && Float.compare(this.gestureRevealTravelDp, passwordDialProgressiveParams.gestureRevealTravelDp) == 0 && Float.compare(this.gestureSnapThresholdDp, passwordDialProgressiveParams.gestureSnapThresholdDp) == 0 && Float.compare(this.snapFlingRatio, passwordDialProgressiveParams.snapFlingRatio) == 0 && Float.compare(this.panelRevealAlphaMin, passwordDialProgressiveParams.panelRevealAlphaMin) == 0 && Float.compare(this.panelDismissBlurRadiusDp, passwordDialProgressiveParams.panelDismissBlurRadiusDp) == 0 && Intrinsics.areEqual(this.keyRevealSpring, passwordDialProgressiveParams.keyRevealSpring) && Float.compare(this.keyRevealScaleFrom, passwordDialProgressiveParams.keyRevealScaleFrom) == 0 && Float.compare(this.keyRevealScaleTo, passwordDialProgressiveParams.keyRevealScaleTo) == 0 && Float.compare(this.keyRevealBlurRadiusDp, passwordDialProgressiveParams.keyRevealBlurRadiusDp) == 0 && Float.compare(this.keyRevealDeformAmount, passwordDialProgressiveParams.keyRevealDeformAmount) == 0 && Float.compare(this.keyRevealLightPeakIntensity, passwordDialProgressiveParams.keyRevealLightPeakIntensity) == 0;
    }

    public final boolean getChainAnimPreviewExit() {
        return this.chainAnimPreviewExit;
    }

    public final boolean getGestureDebugEnabled() {
        return this.gestureDebugEnabled;
    }

    public final float getGestureRevealTravelDp() {
        return this.gestureRevealTravelDp;
    }

    public final float getGestureSnapThresholdDp() {
        return this.gestureSnapThresholdDp;
    }

    public final float getKeyRevealBlurRadiusDp() {
        return this.keyRevealBlurRadiusDp;
    }

    public final float getKeyRevealDeformAmount() {
        return this.keyRevealDeformAmount;
    }

    public final float getKeyRevealLightPeakIntensity() {
        return this.keyRevealLightPeakIntensity;
    }

    public final float getKeyRevealScaleFrom() {
        return this.keyRevealScaleFrom;
    }

    public final float getKeyRevealScaleTo() {
        return this.keyRevealScaleTo;
    }

    public final SpringData getKeyRevealSpring() {
        return this.keyRevealSpring;
    }

    public final float getPanelDismissBlurRadiusDp() {
        return this.panelDismissBlurRadiusDp;
    }

    public final float getPanelRevealAlphaMin() {
        return this.panelRevealAlphaMin;
    }

    public final float getSnapFlingRatio() {
        return this.snapFlingRatio;
    }

    public final int hashCode() {
        return Float.hashCode(this.keyRevealLightPeakIntensity) + ChangeSize$$ExternalSyntheticOutline0.m(this.keyRevealDeformAmount, ChangeSize$$ExternalSyntheticOutline0.m(this.keyRevealBlurRadiusDp, ChangeSize$$ExternalSyntheticOutline0.m(this.keyRevealScaleTo, ChangeSize$$ExternalSyntheticOutline0.m(this.keyRevealScaleFrom, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.keyRevealSpring, ChangeSize$$ExternalSyntheticOutline0.m(this.panelDismissBlurRadiusDp, ChangeSize$$ExternalSyntheticOutline0.m(this.panelRevealAlphaMin, ChangeSize$$ExternalSyntheticOutline0.m(this.snapFlingRatio, ChangeSize$$ExternalSyntheticOutline0.m(this.gestureSnapThresholdDp, ChangeSize$$ExternalSyntheticOutline0.m(this.gestureRevealTravelDp, ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.gestureDebugEnabled) * 31, 31, this.chainAnimPreviewExit), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setChainAnimPreviewExit(boolean z) {
        this.chainAnimPreviewExit = z;
    }

    public final void setGestureDebugEnabled(boolean z) {
        this.gestureDebugEnabled = z;
    }

    public final void setGestureRevealTravelDp(float f) {
        this.gestureRevealTravelDp = f;
    }

    public final void setGestureSnapThresholdDp(float f) {
        this.gestureSnapThresholdDp = f;
    }

    public final void setKeyRevealBlurRadiusDp(float f) {
        this.keyRevealBlurRadiusDp = f;
    }

    public final void setKeyRevealDeformAmount(float f) {
        this.keyRevealDeformAmount = f;
    }

    public final void setKeyRevealLightPeakIntensity(float f) {
        this.keyRevealLightPeakIntensity = f;
    }

    public final void setKeyRevealScaleFrom(float f) {
        this.keyRevealScaleFrom = f;
    }

    public final void setKeyRevealScaleTo(float f) {
        this.keyRevealScaleTo = f;
    }

    public final void setKeyRevealSpring(SpringData springData) {
        this.keyRevealSpring = springData;
    }

    public final void setPanelDismissBlurRadiusDp(float f) {
        this.panelDismissBlurRadiusDp = f;
    }

    public final void setPanelRevealAlphaMin(float f) {
        this.panelRevealAlphaMin = f;
    }

    public final void setSnapFlingRatio(float f) {
        this.snapFlingRatio = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialProgressiveParams(gestureDebugEnabled=");
        sb.append(this.gestureDebugEnabled);
        sb.append(", chainAnimPreviewExit=");
        sb.append(this.chainAnimPreviewExit);
        sb.append(", gestureRevealTravelDp=");
        sb.append(this.gestureRevealTravelDp);
        sb.append(", gestureSnapThresholdDp=");
        sb.append(this.gestureSnapThresholdDp);
        sb.append(", snapFlingRatio=");
        sb.append(this.snapFlingRatio);
        sb.append(", panelRevealAlphaMin=");
        sb.append(this.panelRevealAlphaMin);
        sb.append(", panelDismissBlurRadiusDp=");
        sb.append(this.panelDismissBlurRadiusDp);
        sb.append(", keyRevealSpring=");
        sb.append(this.keyRevealSpring);
        sb.append(", keyRevealScaleFrom=");
        sb.append(this.keyRevealScaleFrom);
        sb.append(", keyRevealScaleTo=");
        sb.append(this.keyRevealScaleTo);
        sb.append(", keyRevealBlurRadiusDp=");
        sb.append(this.keyRevealBlurRadiusDp);
        sb.append(", keyRevealDeformAmount=");
        sb.append(this.keyRevealDeformAmount);
        sb.append(", keyRevealLightPeakIntensity=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.keyRevealLightPeakIntensity, ')');
    }
}
