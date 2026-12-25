package com.coui.appcompat.couiswitch.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.iola.SpringData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUISwitchParams {
    public static final Companion Companion = new Companion();
    public float bounceAttach;
    public float bounceDrag;
    public float responseAttach;
    public float responseDrag;
    private SpringData toggleSpring;
    public float transformDistance;
    public float transformVelocity;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public COUISwitchParams(SpringData springData, float f, float f2, float f3, float f4, float f5, float f6) {
        this.toggleSpring = springData;
        this.responseDrag = f;
        this.bounceDrag = f2;
        this.responseAttach = f3;
        this.bounceAttach = f4;
        this.transformVelocity = f5;
        this.transformDistance = f6;
    }

    public static /* synthetic */ void getBounceAttach$annotations() {
    }

    public static /* synthetic */ void getBounceDrag$annotations() {
    }

    public static /* synthetic */ void getResponseAttach$annotations() {
    }

    public static /* synthetic */ void getResponseDrag$annotations() {
    }

    public static /* synthetic */ void getToggleSpring$annotations() {
    }

    public static /* synthetic */ void getTransformDistance$annotations() {
    }

    public static /* synthetic */ void getTransformVelocity$annotations() {
    }

    public final SpringData component1() {
        return this.toggleSpring;
    }

    public final COUISwitchParams copy(SpringData springData, float f, float f2, float f3, float f4, float f5, float f6) {
        return new COUISwitchParams(springData, f, f2, f3, f4, f5, f6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof COUISwitchParams)) {
            return false;
        }
        COUISwitchParams cOUISwitchParams = (COUISwitchParams) obj;
        return Intrinsics.areEqual(this.toggleSpring, cOUISwitchParams.toggleSpring) && Float.compare(this.responseDrag, cOUISwitchParams.responseDrag) == 0 && Float.compare(this.bounceDrag, cOUISwitchParams.bounceDrag) == 0 && Float.compare(this.responseAttach, cOUISwitchParams.responseAttach) == 0 && Float.compare(this.bounceAttach, cOUISwitchParams.bounceAttach) == 0 && Float.compare(this.transformVelocity, cOUISwitchParams.transformVelocity) == 0 && Float.compare(this.transformDistance, cOUISwitchParams.transformDistance) == 0;
    }

    public final float getBounceAttach() {
        return this.bounceAttach;
    }

    public final float getBounceDrag() {
        return this.bounceDrag;
    }

    public final float getResponseAttach() {
        return this.responseAttach;
    }

    public final float getResponseDrag() {
        return this.responseDrag;
    }

    public final SpringData getToggleSpring() {
        return this.toggleSpring;
    }

    public final float getTransformDistance() {
        return this.transformDistance;
    }

    public final float getTransformVelocity() {
        return this.transformVelocity;
    }

    public final int hashCode() {
        return Float.hashCode(this.transformDistance) + ChangeSize$$ExternalSyntheticOutline0.m(this.transformVelocity, ChangeSize$$ExternalSyntheticOutline0.m(this.bounceAttach, ChangeSize$$ExternalSyntheticOutline0.m(this.responseAttach, ChangeSize$$ExternalSyntheticOutline0.m(this.bounceDrag, ChangeSize$$ExternalSyntheticOutline0.m(this.responseDrag, this.toggleSpring.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final void setBounceAttach(float f) {
        this.bounceAttach = f;
    }

    public final void setBounceDrag(float f) {
        this.bounceDrag = f;
    }

    public final void setResponseAttach(float f) {
        this.responseAttach = f;
    }

    public final void setResponseDrag(float f) {
        this.responseDrag = f;
    }

    public final void setToggleSpring(SpringData springData) {
        this.toggleSpring = springData;
    }

    public final void setTransformDistance(float f) {
        this.transformDistance = f;
    }

    public final void setTransformVelocity(float f) {
        this.transformVelocity = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("COUISwitchParams(toggleSpring=");
        sb.append(this.toggleSpring);
        sb.append(", responseDrag=");
        sb.append(this.responseDrag);
        sb.append(", bounceDrag=");
        sb.append(this.bounceDrag);
        sb.append(", responseAttach=");
        sb.append(this.responseAttach);
        sb.append(", bounceAttach=");
        sb.append(this.bounceAttach);
        sb.append(", transformVelocity=");
        sb.append(this.transformVelocity);
        sb.append(", transformDistance=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.transformDistance, ')');
    }
}
