package com.coui.appcompat.anim.param;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.coui.iola.SpringData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PopupGravityMotionParams {
    public static final Companion Companion = new Companion();
    public float alphaScaleSpringMinVisibleChange;
    private SpringData closeOpacitySpring;
    private SpringData closePathSpring;
    private SpringData closeScaleSpring;
    public float gravityArcMaxPx;
    public float gravityDistanceMaxPx;
    public float gravityDistanceMinPx;
    private SpringData openOpacitySpring;
    private SpringData openPathSpring;
    private SpringData openScaleSpring;
    public float p1T;
    public float p2T;
    public float pathAnchorAutoPadding;
    public float pathAnchorEdgeOffsetY;
    public float pathAnchorMode;
    public float pathAnchorSlotOverride;
    public float pathTSpringMinVisibleChange;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PopupGravityMotionParams(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, SpringData springData, SpringData springData2, SpringData springData3, SpringData springData4, SpringData springData5, SpringData springData6) {
        this.gravityDistanceMinPx = f;
        this.gravityDistanceMaxPx = f2;
        this.gravityArcMaxPx = f3;
        this.p1T = f4;
        this.p2T = f5;
        this.pathAnchorEdgeOffsetY = f6;
        this.pathAnchorMode = f7;
        this.pathAnchorAutoPadding = f8;
        this.pathAnchorSlotOverride = f9;
        this.pathTSpringMinVisibleChange = f10;
        this.alphaScaleSpringMinVisibleChange = f11;
        this.openPathSpring = springData;
        this.openScaleSpring = springData2;
        this.openOpacitySpring = springData3;
        this.closePathSpring = springData4;
        this.closeScaleSpring = springData5;
        this.closeOpacitySpring = springData6;
    }

    public static /* synthetic */ void getAlphaScaleSpringMinVisibleChange$annotations() {
    }

    public static /* synthetic */ void getCloseOpacitySpring$annotations() {
    }

    public static /* synthetic */ void getClosePathSpring$annotations() {
    }

    public static /* synthetic */ void getCloseScaleSpring$annotations() {
    }

    public static /* synthetic */ void getGravityArcMaxPx$annotations() {
    }

    public static /* synthetic */ void getGravityDistanceMaxPx$annotations() {
    }

    public static /* synthetic */ void getGravityDistanceMinPx$annotations() {
    }

    public static /* synthetic */ void getOpenOpacitySpring$annotations() {
    }

    public static /* synthetic */ void getOpenPathSpring$annotations() {
    }

    public static /* synthetic */ void getOpenScaleSpring$annotations() {
    }

    public static /* synthetic */ void getP1T$annotations() {
    }

    public static /* synthetic */ void getP2T$annotations() {
    }

    public static /* synthetic */ void getPathAnchorAutoPadding$annotations() {
    }

    public static /* synthetic */ void getPathAnchorEdgeOffsetY$annotations() {
    }

    public static /* synthetic */ void getPathAnchorMode$annotations() {
    }

    public static /* synthetic */ void getPathAnchorSlotOverride$annotations() {
    }

    public static /* synthetic */ void getPathTSpringMinVisibleChange$annotations() {
    }

    public final SpringData component12() {
        return this.openPathSpring;
    }

    public final SpringData component13() {
        return this.openScaleSpring;
    }

    public final SpringData component14() {
        return this.openOpacitySpring;
    }

    public final SpringData component15() {
        return this.closePathSpring;
    }

    public final SpringData component16() {
        return this.closeScaleSpring;
    }

    public final SpringData component17() {
        return this.closeOpacitySpring;
    }

    public final PopupGravityMotionParams copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, SpringData springData, SpringData springData2, SpringData springData3, SpringData springData4, SpringData springData5, SpringData springData6) {
        return new PopupGravityMotionParams(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, springData, springData2, springData3, springData4, springData5, springData6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopupGravityMotionParams)) {
            return false;
        }
        PopupGravityMotionParams popupGravityMotionParams = (PopupGravityMotionParams) obj;
        return Float.compare(this.gravityDistanceMinPx, popupGravityMotionParams.gravityDistanceMinPx) == 0 && Float.compare(this.gravityDistanceMaxPx, popupGravityMotionParams.gravityDistanceMaxPx) == 0 && Float.compare(this.gravityArcMaxPx, popupGravityMotionParams.gravityArcMaxPx) == 0 && Float.compare(this.p1T, popupGravityMotionParams.p1T) == 0 && Float.compare(this.p2T, popupGravityMotionParams.p2T) == 0 && Float.compare(this.pathAnchorEdgeOffsetY, popupGravityMotionParams.pathAnchorEdgeOffsetY) == 0 && Float.compare(this.pathAnchorMode, popupGravityMotionParams.pathAnchorMode) == 0 && Float.compare(this.pathAnchorAutoPadding, popupGravityMotionParams.pathAnchorAutoPadding) == 0 && Float.compare(this.pathAnchorSlotOverride, popupGravityMotionParams.pathAnchorSlotOverride) == 0 && Float.compare(this.pathTSpringMinVisibleChange, popupGravityMotionParams.pathTSpringMinVisibleChange) == 0 && Float.compare(this.alphaScaleSpringMinVisibleChange, popupGravityMotionParams.alphaScaleSpringMinVisibleChange) == 0 && Intrinsics.areEqual(this.openPathSpring, popupGravityMotionParams.openPathSpring) && Intrinsics.areEqual(this.openScaleSpring, popupGravityMotionParams.openScaleSpring) && Intrinsics.areEqual(this.openOpacitySpring, popupGravityMotionParams.openOpacitySpring) && Intrinsics.areEqual(this.closePathSpring, popupGravityMotionParams.closePathSpring) && Intrinsics.areEqual(this.closeScaleSpring, popupGravityMotionParams.closeScaleSpring) && Intrinsics.areEqual(this.closeOpacitySpring, popupGravityMotionParams.closeOpacitySpring);
    }

    public final float getAlphaScaleSpringMinVisibleChange() {
        return this.alphaScaleSpringMinVisibleChange;
    }

    public final SpringData getCloseOpacitySpring() {
        return this.closeOpacitySpring;
    }

    public final SpringData getClosePathSpring() {
        return this.closePathSpring;
    }

    public final SpringData getCloseScaleSpring() {
        return this.closeScaleSpring;
    }

    public final float getGravityArcMaxPx() {
        return this.gravityArcMaxPx;
    }

    public final float getGravityDistanceMaxPx() {
        return this.gravityDistanceMaxPx;
    }

    public final float getGravityDistanceMinPx() {
        return this.gravityDistanceMinPx;
    }

    public final SpringData getOpenOpacitySpring() {
        return this.openOpacitySpring;
    }

    public final SpringData getOpenPathSpring() {
        return this.openPathSpring;
    }

    public final SpringData getOpenScaleSpring() {
        return this.openScaleSpring;
    }

    public final float getP1T() {
        return this.p1T;
    }

    public final float getP2T() {
        return this.p2T;
    }

    public final float getPathAnchorAutoPadding() {
        return this.pathAnchorAutoPadding;
    }

    public final float getPathAnchorEdgeOffsetY() {
        return this.pathAnchorEdgeOffsetY;
    }

    public final float getPathAnchorMode() {
        return this.pathAnchorMode;
    }

    public final float getPathAnchorSlotOverride() {
        return this.pathAnchorSlotOverride;
    }

    public final float getPathTSpringMinVisibleChange() {
        return this.pathTSpringMinVisibleChange;
    }

    public final int hashCode() {
        return this.closeOpacitySpring.hashCode() + PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.closeScaleSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.closePathSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.openOpacitySpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.openScaleSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.openPathSpring, ChangeSize$$ExternalSyntheticOutline0.m(this.alphaScaleSpringMinVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.pathTSpringMinVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.pathAnchorSlotOverride, ChangeSize$$ExternalSyntheticOutline0.m(this.pathAnchorAutoPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.pathAnchorMode, ChangeSize$$ExternalSyntheticOutline0.m(this.pathAnchorEdgeOffsetY, ChangeSize$$ExternalSyntheticOutline0.m(this.p2T, ChangeSize$$ExternalSyntheticOutline0.m(this.p1T, ChangeSize$$ExternalSyntheticOutline0.m(this.gravityArcMaxPx, ChangeSize$$ExternalSyntheticOutline0.m(this.gravityDistanceMaxPx, Float.hashCode(this.gravityDistanceMinPx) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setAlphaScaleSpringMinVisibleChange(float f) {
        this.alphaScaleSpringMinVisibleChange = f;
    }

    public final void setCloseOpacitySpring(SpringData springData) {
        this.closeOpacitySpring = springData;
    }

    public final void setClosePathSpring(SpringData springData) {
        this.closePathSpring = springData;
    }

    public final void setCloseScaleSpring(SpringData springData) {
        this.closeScaleSpring = springData;
    }

    public final void setGravityArcMaxPx(float f) {
        this.gravityArcMaxPx = f;
    }

    public final void setGravityDistanceMaxPx(float f) {
        this.gravityDistanceMaxPx = f;
    }

    public final void setGravityDistanceMinPx(float f) {
        this.gravityDistanceMinPx = f;
    }

    public final void setOpenOpacitySpring(SpringData springData) {
        this.openOpacitySpring = springData;
    }

    public final void setOpenPathSpring(SpringData springData) {
        this.openPathSpring = springData;
    }

    public final void setOpenScaleSpring(SpringData springData) {
        this.openScaleSpring = springData;
    }

    public final void setP1T(float f) {
        this.p1T = f;
    }

    public final void setP2T(float f) {
        this.p2T = f;
    }

    public final void setPathAnchorAutoPadding(float f) {
        this.pathAnchorAutoPadding = f;
    }

    public final void setPathAnchorEdgeOffsetY(float f) {
        this.pathAnchorEdgeOffsetY = f;
    }

    public final void setPathAnchorMode(float f) {
        this.pathAnchorMode = f;
    }

    public final void setPathAnchorSlotOverride(float f) {
        this.pathAnchorSlotOverride = f;
    }

    public final void setPathTSpringMinVisibleChange(float f) {
        this.pathTSpringMinVisibleChange = f;
    }

    public String toString() {
        float f = this.gravityDistanceMinPx;
        float f2 = this.gravityDistanceMaxPx;
        float f3 = this.gravityArcMaxPx;
        float f4 = this.p1T;
        float f5 = this.p2T;
        float f6 = this.pathAnchorEdgeOffsetY;
        float f7 = this.pathAnchorMode;
        float f8 = this.pathAnchorAutoPadding;
        float f9 = this.pathAnchorSlotOverride;
        float f10 = this.pathTSpringMinVisibleChange;
        float f11 = this.alphaScaleSpringMinVisibleChange;
        SpringData springData = this.openPathSpring;
        SpringData springData2 = this.openScaleSpring;
        SpringData springData3 = this.openOpacitySpring;
        SpringData springData4 = this.closePathSpring;
        SpringData springData5 = this.closeScaleSpring;
        SpringData springData6 = this.closeOpacitySpring;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("PopupGravityMotionParams(gravityDistanceMinPx=", f, ", gravityDistanceMaxPx=", f2, ", gravityArcMaxPx=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, ", p1T=", f4, ", p2T=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f5, ", pathAnchorEdgeOffsetY=", f6, ", pathAnchorMode=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f7, ", pathAnchorAutoPadding=", f8, ", pathAnchorSlotOverride=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f9, ", pathTSpringMinVisibleChange=", f10, ", alphaScaleSpringMinVisibleChange=");
        sbM.append(f11);
        sbM.append(", openPathSpring=");
        sbM.append(springData);
        sbM.append(", openScaleSpring=");
        sbM.append(springData2);
        sbM.append(", openOpacitySpring=");
        sbM.append(springData3);
        sbM.append(", closePathSpring=");
        sbM.append(springData4);
        sbM.append(", closeScaleSpring=");
        sbM.append(springData5);
        sbM.append(", closeOpacitySpring=");
        sbM.append(springData6);
        sbM.append(")");
        return sbM.toString();
    }
}
