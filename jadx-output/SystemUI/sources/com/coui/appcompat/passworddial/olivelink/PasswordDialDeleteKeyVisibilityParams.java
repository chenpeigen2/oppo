package com.coui.appcompat.passworddial.olivelink;

import com.coui.appcompat.anim.param.PopupGravityMotionParams$$ExternalSyntheticOutline0;
import com.coui.iola.SpringData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialDeleteKeyVisibilityParams {
    public static final Companion Companion = new Companion();
    private SpringData alphaHideSpring;
    public float alphaMinVisibleChange;
    private SpringData alphaShowSpring;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public PasswordDialDeleteKeyVisibilityParams(float f, SpringData springData, SpringData springData2) {
        this.alphaMinVisibleChange = f;
        this.alphaShowSpring = springData;
        this.alphaHideSpring = springData2;
    }

    public static /* synthetic */ void getAlphaHideSpring$annotations() {
    }

    public static /* synthetic */ void getAlphaMinVisibleChange$annotations() {
    }

    public static /* synthetic */ void getAlphaShowSpring$annotations() {
    }

    public final SpringData component2() {
        return this.alphaShowSpring;
    }

    public final SpringData component3() {
        return this.alphaHideSpring;
    }

    public final PasswordDialDeleteKeyVisibilityParams copy(float f, SpringData springData, SpringData springData2) {
        return new PasswordDialDeleteKeyVisibilityParams(f, springData, springData2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialDeleteKeyVisibilityParams)) {
            return false;
        }
        PasswordDialDeleteKeyVisibilityParams passwordDialDeleteKeyVisibilityParams = (PasswordDialDeleteKeyVisibilityParams) obj;
        return Float.compare(this.alphaMinVisibleChange, passwordDialDeleteKeyVisibilityParams.alphaMinVisibleChange) == 0 && Intrinsics.areEqual(this.alphaShowSpring, passwordDialDeleteKeyVisibilityParams.alphaShowSpring) && Intrinsics.areEqual(this.alphaHideSpring, passwordDialDeleteKeyVisibilityParams.alphaHideSpring);
    }

    public final SpringData getAlphaHideSpring() {
        return this.alphaHideSpring;
    }

    public final float getAlphaMinVisibleChange() {
        return this.alphaMinVisibleChange;
    }

    public final SpringData getAlphaShowSpring() {
        return this.alphaShowSpring;
    }

    public final int hashCode() {
        return this.alphaHideSpring.hashCode() + PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.alphaShowSpring, Float.hashCode(this.alphaMinVisibleChange) * 31, 31);
    }

    public final void setAlphaHideSpring(SpringData springData) {
        this.alphaHideSpring = springData;
    }

    public final void setAlphaMinVisibleChange(float f) {
        this.alphaMinVisibleChange = f;
    }

    public final void setAlphaShowSpring(SpringData springData) {
        this.alphaShowSpring = springData;
    }

    public String toString() {
        return "PasswordDialDeleteKeyVisibilityParams(alphaMinVisibleChange=" + this.alphaMinVisibleChange + ", alphaShowSpring=" + this.alphaShowSpring + ", alphaHideSpring=" + this.alphaHideSpring + ')';
    }
}
