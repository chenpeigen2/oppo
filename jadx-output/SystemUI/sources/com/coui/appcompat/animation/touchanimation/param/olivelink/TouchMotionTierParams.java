package com.coui.appcompat.animation.touchanimation.param.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coui.appcompat.anim.param.PopupGravityMotionParams$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams;
import com.coui.iola.BezierData;
import com.coui.iola.SpringData;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TouchMotionTierParams implements ITouchMotionTierParams {
    public static final Companion Companion = new Companion();
    public float iolDeformRubberCurveRatio;
    private SpringData iolDragSpring;
    public boolean iolHandUpAreaAttenuationEnabled;
    private BezierData iolHandUpAreaBezier;
    public int iolHandUpLargeAreaRefWidthDp;
    public float iolHandUpMaxInitialVelocity;
    public int iolHandUpSmallAreaRefWidthDp;
    private SpringData iolHandUpSpring;
    private SpringData iolHandUpSpringLargeArea;
    public float iolMaxDeformRubberDistance;
    public float iolMaxStretchDistance;
    public float iolRubberCurveRatio;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public TouchMotionTierParams(float f, float f2, float f3, float f4, SpringData springData, SpringData springData2, SpringData springData3, float f5, int i, int i2, BezierData bezierData, boolean z) {
        this.iolMaxStretchDistance = f;
        this.iolRubberCurveRatio = f2;
        this.iolMaxDeformRubberDistance = f3;
        this.iolDeformRubberCurveRatio = f4;
        this.iolDragSpring = springData;
        this.iolHandUpSpring = springData2;
        this.iolHandUpSpringLargeArea = springData3;
        this.iolHandUpMaxInitialVelocity = f5;
        this.iolHandUpSmallAreaRefWidthDp = i;
        this.iolHandUpLargeAreaRefWidthDp = i2;
        this.iolHandUpAreaBezier = bezierData;
        this.iolHandUpAreaAttenuationEnabled = z;
    }

    public static /* synthetic */ void getIolDeformRubberCurveRatio$annotations() {
    }

    public static /* synthetic */ void getIolDragSpring$annotations() {
    }

    public static /* synthetic */ void getIolHandUpAreaAttenuationEnabled$annotations() {
    }

    public static /* synthetic */ void getIolHandUpAreaBezier$annotations() {
    }

    public static /* synthetic */ void getIolHandUpLargeAreaRefWidthDp$annotations() {
    }

    public static /* synthetic */ void getIolHandUpMaxInitialVelocity$annotations() {
    }

    public static /* synthetic */ void getIolHandUpSmallAreaRefWidthDp$annotations() {
    }

    public static /* synthetic */ void getIolHandUpSpring$annotations() {
    }

    public static /* synthetic */ void getIolHandUpSpringLargeArea$annotations() {
    }

    public static /* synthetic */ void getIolMaxDeformRubberDistance$annotations() {
    }

    public static /* synthetic */ void getIolMaxStretchDistance$annotations() {
    }

    public static /* synthetic */ void getIolRubberCurveRatio$annotations() {
    }

    public final BezierData component11() {
        return this.iolHandUpAreaBezier;
    }

    public final SpringData component5() {
        return this.iolDragSpring;
    }

    public final SpringData component6() {
        return this.iolHandUpSpring;
    }

    public final SpringData component7() {
        return this.iolHandUpSpringLargeArea;
    }

    public final TouchMotionTierParams copy(float f, float f2, float f3, float f4, SpringData springData, SpringData springData2, SpringData springData3, float f5, int i, int i2, BezierData bezierData, boolean z) {
        return new TouchMotionTierParams(f, f2, f3, f4, springData, springData2, springData3, f5, i, i2, bezierData, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TouchMotionTierParams)) {
            return false;
        }
        TouchMotionTierParams touchMotionTierParams = (TouchMotionTierParams) obj;
        return Float.compare(this.iolMaxStretchDistance, touchMotionTierParams.iolMaxStretchDistance) == 0 && Float.compare(this.iolRubberCurveRatio, touchMotionTierParams.iolRubberCurveRatio) == 0 && Float.compare(this.iolMaxDeformRubberDistance, touchMotionTierParams.iolMaxDeformRubberDistance) == 0 && Float.compare(this.iolDeformRubberCurveRatio, touchMotionTierParams.iolDeformRubberCurveRatio) == 0 && Intrinsics.areEqual(this.iolDragSpring, touchMotionTierParams.iolDragSpring) && Intrinsics.areEqual(this.iolHandUpSpring, touchMotionTierParams.iolHandUpSpring) && Intrinsics.areEqual(this.iolHandUpSpringLargeArea, touchMotionTierParams.iolHandUpSpringLargeArea) && Float.compare(this.iolHandUpMaxInitialVelocity, touchMotionTierParams.iolHandUpMaxInitialVelocity) == 0 && this.iolHandUpSmallAreaRefWidthDp == touchMotionTierParams.iolHandUpSmallAreaRefWidthDp && this.iolHandUpLargeAreaRefWidthDp == touchMotionTierParams.iolHandUpLargeAreaRefWidthDp && Intrinsics.areEqual(this.iolHandUpAreaBezier, touchMotionTierParams.iolHandUpAreaBezier) && this.iolHandUpAreaAttenuationEnabled == touchMotionTierParams.iolHandUpAreaAttenuationEnabled;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getDeformRubberCurveRatio() {
        return this.iolDeformRubberCurveRatio;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getDragSpringBounce() {
        return this.iolDragSpring.getBounce();
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getDragSpringResponse() {
        return this.iolDragSpring.getResponse();
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public BezierData getHandUpAreaBezier() {
        return this.iolHandUpAreaBezier;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public int getHandUpLargeAreaRefWidthDp() {
        return this.iolHandUpLargeAreaRefWidthDp;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getHandUpLargeAreaSpringBounce() {
        return this.iolHandUpSpringLargeArea.getBounce();
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getHandUpLargeAreaSpringResponse() {
        return this.iolHandUpSpringLargeArea.getResponse();
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getHandUpMaxInitialVelocity() {
        return this.iolHandUpMaxInitialVelocity;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public int getHandUpSmallAreaRefWidthDp() {
        return this.iolHandUpSmallAreaRefWidthDp;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getHandUpSpringBounce() {
        return this.iolHandUpSpring.getBounce();
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getHandUpSpringResponse() {
        return this.iolHandUpSpring.getResponse();
    }

    public final float getIolDeformRubberCurveRatio() {
        return this.iolDeformRubberCurveRatio;
    }

    public final SpringData getIolDragSpring() {
        return this.iolDragSpring;
    }

    public final boolean getIolHandUpAreaAttenuationEnabled() {
        return this.iolHandUpAreaAttenuationEnabled;
    }

    public final BezierData getIolHandUpAreaBezier() {
        return this.iolHandUpAreaBezier;
    }

    public final int getIolHandUpLargeAreaRefWidthDp() {
        return this.iolHandUpLargeAreaRefWidthDp;
    }

    public final float getIolHandUpMaxInitialVelocity() {
        return this.iolHandUpMaxInitialVelocity;
    }

    public final int getIolHandUpSmallAreaRefWidthDp() {
        return this.iolHandUpSmallAreaRefWidthDp;
    }

    public final SpringData getIolHandUpSpring() {
        return this.iolHandUpSpring;
    }

    public final SpringData getIolHandUpSpringLargeArea() {
        return this.iolHandUpSpringLargeArea;
    }

    public final float getIolMaxDeformRubberDistance() {
        return this.iolMaxDeformRubberDistance;
    }

    public final float getIolMaxStretchDistance() {
        return this.iolMaxStretchDistance;
    }

    public final float getIolRubberCurveRatio() {
        return this.iolRubberCurveRatio;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getMaxDeformRubberDistance() {
        return this.iolMaxDeformRubberDistance;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    @Deprecated
    public float getMaxGestureDragDistance() {
        return this.iolMaxDeformRubberDistance;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getMaxStretchDistance() {
        return this.iolMaxStretchDistance;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public float getRubberCurveRatio() {
        return this.iolRubberCurveRatio;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.iolHandUpAreaAttenuationEnabled) + ((this.iolHandUpAreaBezier.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.iolHandUpLargeAreaRefWidthDp, MonoSpline$$ExternalSyntheticOutline0.m(this.iolHandUpSmallAreaRefWidthDp, ChangeSize$$ExternalSyntheticOutline0.m(this.iolHandUpMaxInitialVelocity, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.iolHandUpSpringLargeArea, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.iolHandUpSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.iolDragSpring, ChangeSize$$ExternalSyntheticOutline0.m(this.iolDeformRubberCurveRatio, ChangeSize$$ExternalSyntheticOutline0.m(this.iolMaxDeformRubberDistance, ChangeSize$$ExternalSyntheticOutline0.m(this.iolRubberCurveRatio, Float.hashCode(this.iolMaxStretchDistance) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31);
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public void setDeformRubberCurveRatio(float f) {
        this.iolDeformRubberCurveRatio = f;
    }

    public final void setIolDeformRubberCurveRatio(float f) {
        this.iolDeformRubberCurveRatio = f;
    }

    public final void setIolDragSpring(SpringData springData) {
        this.iolDragSpring = springData;
    }

    public final void setIolHandUpAreaAttenuationEnabled(boolean z) {
        this.iolHandUpAreaAttenuationEnabled = z;
    }

    public final void setIolHandUpAreaBezier(BezierData bezierData) {
        this.iolHandUpAreaBezier = bezierData;
    }

    public final void setIolHandUpLargeAreaRefWidthDp(int i) {
        this.iolHandUpLargeAreaRefWidthDp = i;
    }

    public final void setIolHandUpMaxInitialVelocity(float f) {
        this.iolHandUpMaxInitialVelocity = f;
    }

    public final void setIolHandUpSmallAreaRefWidthDp(int i) {
        this.iolHandUpSmallAreaRefWidthDp = i;
    }

    public final void setIolHandUpSpring(SpringData springData) {
        this.iolHandUpSpring = springData;
    }

    public final void setIolHandUpSpringLargeArea(SpringData springData) {
        this.iolHandUpSpringLargeArea = springData;
    }

    public final void setIolMaxDeformRubberDistance(float f) {
        this.iolMaxDeformRubberDistance = f;
    }

    public final void setIolMaxStretchDistance(float f) {
        this.iolMaxStretchDistance = f;
    }

    public final void setIolRubberCurveRatio(float f) {
        this.iolRubberCurveRatio = f;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public void setMaxDeformRubberDistance(float f) {
        this.iolMaxDeformRubberDistance = f;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    @Deprecated
    public void setMaxGestureDragDistance(float f) {
        this.iolMaxDeformRubberDistance = f;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public void setMaxStretchDistance(float f) {
        this.iolMaxStretchDistance = f;
    }

    @Override // com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams
    public void setRubberCurveRatio(float f) {
        this.iolRubberCurveRatio = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TouchMotionTierParams(iolMaxStretchDistance=");
        sb.append(this.iolMaxStretchDistance);
        sb.append(", iolRubberCurveRatio=");
        sb.append(this.iolRubberCurveRatio);
        sb.append(", iolMaxDeformRubberDistance=");
        sb.append(this.iolMaxDeformRubberDistance);
        sb.append(", iolDeformRubberCurveRatio=");
        sb.append(this.iolDeformRubberCurveRatio);
        sb.append(", iolDragSpring=");
        sb.append(this.iolDragSpring);
        sb.append(", iolHandUpSpring=");
        sb.append(this.iolHandUpSpring);
        sb.append(", iolHandUpSpringLargeArea=");
        sb.append(this.iolHandUpSpringLargeArea);
        sb.append(", iolHandUpMaxInitialVelocity=");
        sb.append(this.iolHandUpMaxInitialVelocity);
        sb.append(", iolHandUpSmallAreaRefWidthDp=");
        sb.append(this.iolHandUpSmallAreaRefWidthDp);
        sb.append(", iolHandUpLargeAreaRefWidthDp=");
        sb.append(this.iolHandUpLargeAreaRefWidthDp);
        sb.append(", iolHandUpAreaBezier=");
        sb.append(this.iolHandUpAreaBezier);
        sb.append(", iolHandUpAreaAttenuationEnabled=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.iolHandUpAreaAttenuationEnabled, ')');
    }
}
