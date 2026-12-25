package com.coui.appcompat.passworddial.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.iola.ColorData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PasswordDialKeyBlurParams {
    public static final Companion Companion = new Companion();
    private ColorData blendLayer1Color;
    private ColorData blendLayer2Color;
    public float blurRadiusDp;
    public float cornerWeight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PasswordDialKeyBlurParams(float f, float f2, ColorData colorData, ColorData colorData2) {
        this.blurRadiusDp = f;
        this.cornerWeight = f2;
        this.blendLayer1Color = colorData;
        this.blendLayer2Color = colorData2;
    }

    public static /* synthetic */ void getBlendLayer1Color$annotations() {
    }

    public static /* synthetic */ void getBlendLayer2Color$annotations() {
    }

    public static /* synthetic */ void getBlurRadiusDp$annotations() {
    }

    public static /* synthetic */ void getCornerWeight$annotations() {
    }

    public final ColorData component3() {
        return this.blendLayer1Color;
    }

    public final ColorData component4() {
        return this.blendLayer2Color;
    }

    public final PasswordDialKeyBlurParams copy(float f, float f2, ColorData colorData, ColorData colorData2) {
        return new PasswordDialKeyBlurParams(f, f2, colorData, colorData2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialKeyBlurParams)) {
            return false;
        }
        PasswordDialKeyBlurParams passwordDialKeyBlurParams = (PasswordDialKeyBlurParams) obj;
        return Float.compare(this.blurRadiusDp, passwordDialKeyBlurParams.blurRadiusDp) == 0 && Float.compare(this.cornerWeight, passwordDialKeyBlurParams.cornerWeight) == 0 && Intrinsics.areEqual(this.blendLayer1Color, passwordDialKeyBlurParams.blendLayer1Color) && Intrinsics.areEqual(this.blendLayer2Color, passwordDialKeyBlurParams.blendLayer2Color);
    }

    public final ColorData getBlendLayer1Color() {
        return this.blendLayer1Color;
    }

    public final ColorData getBlendLayer2Color() {
        return this.blendLayer2Color;
    }

    public final float getBlurRadiusDp() {
        return this.blurRadiusDp;
    }

    public final float getCornerWeight() {
        return this.cornerWeight;
    }

    public final int hashCode() {
        return this.blendLayer2Color.hashCode() + ((this.blendLayer1Color.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.cornerWeight, Float.hashCode(this.blurRadiusDp) * 31, 31)) * 31);
    }

    public final void setBlendLayer1Color(ColorData colorData) {
        this.blendLayer1Color = colorData;
    }

    public final void setBlendLayer2Color(ColorData colorData) {
        this.blendLayer2Color = colorData;
    }

    public final void setBlurRadiusDp(float f) {
        this.blurRadiusDp = f;
    }

    public final void setCornerWeight(float f) {
        this.cornerWeight = f;
    }

    public String toString() {
        return "PasswordDialKeyBlurParams(blurRadiusDp=" + this.blurRadiusDp + ", cornerWeight=" + this.cornerWeight + ", blendLayer1Color=" + this.blendLayer1Color + ", blendLayer2Color=" + this.blendLayer2Color + ')';
    }
}
