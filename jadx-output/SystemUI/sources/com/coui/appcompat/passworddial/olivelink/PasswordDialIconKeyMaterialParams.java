package com.coui.appcompat.passworddial.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.appcompat.anim.param.PopupGravityMotionParams$$ExternalSyntheticOutline0;
import com.coui.iola.SpringData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialIconKeyMaterialParams {
    public static final Companion Companion = new Companion();
    public float alphaMinVisibleChange;
    private SpringData alphaPressSpring;
    private SpringData alphaReleaseSpring;
    public float iconAlphaMax;
    public float iconAlphaMin;
    public float materialAlphaMax;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PasswordDialIconKeyMaterialParams(float f, SpringData springData, SpringData springData2, float f2, float f3, float f4) {
        this.alphaMinVisibleChange = f;
        this.alphaPressSpring = springData;
        this.alphaReleaseSpring = springData2;
        this.materialAlphaMax = f2;
        this.iconAlphaMin = f3;
        this.iconAlphaMax = f4;
    }

    public static /* synthetic */ void getAlphaMinVisibleChange$annotations() {
    }

    public static /* synthetic */ void getAlphaPressSpring$annotations() {
    }

    public static /* synthetic */ void getAlphaReleaseSpring$annotations() {
    }

    public static /* synthetic */ void getIconAlphaMax$annotations() {
    }

    public static /* synthetic */ void getIconAlphaMin$annotations() {
    }

    public static /* synthetic */ void getMaterialAlphaMax$annotations() {
    }

    public final SpringData component2() {
        return this.alphaPressSpring;
    }

    public final SpringData component3() {
        return this.alphaReleaseSpring;
    }

    public final PasswordDialIconKeyMaterialParams copy(float f, SpringData springData, SpringData springData2, float f2, float f3, float f4) {
        return new PasswordDialIconKeyMaterialParams(f, springData, springData2, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialIconKeyMaterialParams)) {
            return false;
        }
        PasswordDialIconKeyMaterialParams passwordDialIconKeyMaterialParams = (PasswordDialIconKeyMaterialParams) obj;
        return Float.compare(this.alphaMinVisibleChange, passwordDialIconKeyMaterialParams.alphaMinVisibleChange) == 0 && Intrinsics.areEqual(this.alphaPressSpring, passwordDialIconKeyMaterialParams.alphaPressSpring) && Intrinsics.areEqual(this.alphaReleaseSpring, passwordDialIconKeyMaterialParams.alphaReleaseSpring) && Float.compare(this.materialAlphaMax, passwordDialIconKeyMaterialParams.materialAlphaMax) == 0 && Float.compare(this.iconAlphaMin, passwordDialIconKeyMaterialParams.iconAlphaMin) == 0 && Float.compare(this.iconAlphaMax, passwordDialIconKeyMaterialParams.iconAlphaMax) == 0;
    }

    public final float getAlphaMinVisibleChange() {
        return this.alphaMinVisibleChange;
    }

    public final SpringData getAlphaPressSpring() {
        return this.alphaPressSpring;
    }

    public final SpringData getAlphaReleaseSpring() {
        return this.alphaReleaseSpring;
    }

    public final float getIconAlphaMax() {
        return this.iconAlphaMax;
    }

    public final float getIconAlphaMin() {
        return this.iconAlphaMin;
    }

    public final float getMaterialAlphaMax() {
        return this.materialAlphaMax;
    }

    public final int hashCode() {
        return Float.hashCode(this.iconAlphaMax) + ChangeSize$$ExternalSyntheticOutline0.m(this.iconAlphaMin, ChangeSize$$ExternalSyntheticOutline0.m(this.materialAlphaMax, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.alphaReleaseSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.alphaPressSpring, Float.hashCode(this.alphaMinVisibleChange) * 31, 31), 31), 31), 31);
    }

    public final void setAlphaMinVisibleChange(float f) {
        this.alphaMinVisibleChange = f;
    }

    public final void setAlphaPressSpring(SpringData springData) {
        this.alphaPressSpring = springData;
    }

    public final void setAlphaReleaseSpring(SpringData springData) {
        this.alphaReleaseSpring = springData;
    }

    public final void setIconAlphaMax(float f) {
        this.iconAlphaMax = f;
    }

    public final void setIconAlphaMin(float f) {
        this.iconAlphaMin = f;
    }

    public final void setMaterialAlphaMax(float f) {
        this.materialAlphaMax = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialIconKeyMaterialParams(alphaMinVisibleChange=");
        sb.append(this.alphaMinVisibleChange);
        sb.append(", alphaPressSpring=");
        sb.append(this.alphaPressSpring);
        sb.append(", alphaReleaseSpring=");
        sb.append(this.alphaReleaseSpring);
        sb.append(", materialAlphaMax=");
        sb.append(this.materialAlphaMax);
        sb.append(", iconAlphaMin=");
        sb.append(this.iconAlphaMin);
        sb.append(", iconAlphaMax=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.iconAlphaMax, ')');
    }
}
