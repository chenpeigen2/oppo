package com.coui.appcompat.passworddial.olivelink;

import com.coui.appcompat.anim.param.PopupGravityMotionParams$$ExternalSyntheticOutline0;
import com.coui.iola.SpringData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PasswordDialKeyPressLightParams {
    public static final Companion Companion = new Companion();
    public float pressFactorMinVisibleChange;
    private SpringData pressSpring;
    private SpringData releaseSpring;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PasswordDialKeyPressLightParams(float f, SpringData springData, SpringData springData2) {
        this.pressFactorMinVisibleChange = f;
        this.pressSpring = springData;
        this.releaseSpring = springData2;
    }

    public static /* synthetic */ void getPressFactorMinVisibleChange$annotations() {
    }

    public static /* synthetic */ void getPressSpring$annotations() {
    }

    public static /* synthetic */ void getReleaseSpring$annotations() {
    }

    public final SpringData component2() {
        return this.pressSpring;
    }

    public final SpringData component3() {
        return this.releaseSpring;
    }

    public final PasswordDialKeyPressLightParams copy(float f, SpringData springData, SpringData springData2) {
        return new PasswordDialKeyPressLightParams(f, springData, springData2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialKeyPressLightParams)) {
            return false;
        }
        PasswordDialKeyPressLightParams passwordDialKeyPressLightParams = (PasswordDialKeyPressLightParams) obj;
        return Float.compare(this.pressFactorMinVisibleChange, passwordDialKeyPressLightParams.pressFactorMinVisibleChange) == 0 && Intrinsics.areEqual(this.pressSpring, passwordDialKeyPressLightParams.pressSpring) && Intrinsics.areEqual(this.releaseSpring, passwordDialKeyPressLightParams.releaseSpring);
    }

    public final float getPressFactorMinVisibleChange() {
        return this.pressFactorMinVisibleChange;
    }

    public final SpringData getPressSpring() {
        return this.pressSpring;
    }

    public final SpringData getReleaseSpring() {
        return this.releaseSpring;
    }

    public final int hashCode() {
        return this.releaseSpring.hashCode() + PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.pressSpring, Float.hashCode(this.pressFactorMinVisibleChange) * 31, 31);
    }

    public final void setPressFactorMinVisibleChange(float f) {
        this.pressFactorMinVisibleChange = f;
    }

    public final void setPressSpring(SpringData springData) {
        this.pressSpring = springData;
    }

    public final void setReleaseSpring(SpringData springData) {
        this.releaseSpring = springData;
    }

    public String toString() {
        return "PasswordDialKeyPressLightParams(pressFactorMinVisibleChange=" + this.pressFactorMinVisibleChange + ", pressSpring=" + this.pressSpring + ", releaseSpring=" + this.releaseSpring + ')';
    }
}
