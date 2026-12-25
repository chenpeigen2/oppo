package com.coui.appcompat.passworddial.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.iola.ColorData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PasswordDialKeyStrokeParams {
    public static final Companion Companion = new Companion();
    public float alphaFarEnabled;
    public float alphaNearEnabled;
    public float mix;
    public float pow;
    public float ratio;
    private ColorData strokeColor;
    public float transverseFarFade;
    public float transverseFarSolid;
    public float transverseNearFade;
    public float transverseNearSolid;
    public float verticalFarFade;
    public float verticalFarSolid;
    public float verticalNearFade;
    public float verticalNearSolid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PasswordDialKeyStrokeParams(ColorData colorData, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        this.strokeColor = colorData;
        this.verticalNearSolid = f;
        this.verticalNearFade = f2;
        this.verticalFarSolid = f3;
        this.verticalFarFade = f4;
        this.transverseNearSolid = f5;
        this.transverseNearFade = f6;
        this.transverseFarSolid = f7;
        this.transverseFarFade = f8;
        this.ratio = f9;
        this.pow = f10;
        this.mix = f11;
        this.alphaNearEnabled = f12;
        this.alphaFarEnabled = f13;
    }

    public static /* synthetic */ void getAlphaFarEnabled$annotations() {
    }

    public static /* synthetic */ void getAlphaNearEnabled$annotations() {
    }

    public static /* synthetic */ void getMix$annotations() {
    }

    public static /* synthetic */ void getPow$annotations() {
    }

    public static /* synthetic */ void getRatio$annotations() {
    }

    public static /* synthetic */ void getStrokeColor$annotations() {
    }

    public static /* synthetic */ void getTransverseFarFade$annotations() {
    }

    public static /* synthetic */ void getTransverseFarSolid$annotations() {
    }

    public static /* synthetic */ void getTransverseNearFade$annotations() {
    }

    public static /* synthetic */ void getTransverseNearSolid$annotations() {
    }

    public static /* synthetic */ void getVerticalFarFade$annotations() {
    }

    public static /* synthetic */ void getVerticalFarSolid$annotations() {
    }

    public static /* synthetic */ void getVerticalNearFade$annotations() {
    }

    public static /* synthetic */ void getVerticalNearSolid$annotations() {
    }

    public final ColorData component1() {
        return this.strokeColor;
    }

    public final PasswordDialKeyStrokeParams copy(ColorData colorData, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        return new PasswordDialKeyStrokeParams(colorData, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialKeyStrokeParams)) {
            return false;
        }
        PasswordDialKeyStrokeParams passwordDialKeyStrokeParams = (PasswordDialKeyStrokeParams) obj;
        return Intrinsics.areEqual(this.strokeColor, passwordDialKeyStrokeParams.strokeColor) && Float.compare(this.verticalNearSolid, passwordDialKeyStrokeParams.verticalNearSolid) == 0 && Float.compare(this.verticalNearFade, passwordDialKeyStrokeParams.verticalNearFade) == 0 && Float.compare(this.verticalFarSolid, passwordDialKeyStrokeParams.verticalFarSolid) == 0 && Float.compare(this.verticalFarFade, passwordDialKeyStrokeParams.verticalFarFade) == 0 && Float.compare(this.transverseNearSolid, passwordDialKeyStrokeParams.transverseNearSolid) == 0 && Float.compare(this.transverseNearFade, passwordDialKeyStrokeParams.transverseNearFade) == 0 && Float.compare(this.transverseFarSolid, passwordDialKeyStrokeParams.transverseFarSolid) == 0 && Float.compare(this.transverseFarFade, passwordDialKeyStrokeParams.transverseFarFade) == 0 && Float.compare(this.ratio, passwordDialKeyStrokeParams.ratio) == 0 && Float.compare(this.pow, passwordDialKeyStrokeParams.pow) == 0 && Float.compare(this.mix, passwordDialKeyStrokeParams.mix) == 0 && Float.compare(this.alphaNearEnabled, passwordDialKeyStrokeParams.alphaNearEnabled) == 0 && Float.compare(this.alphaFarEnabled, passwordDialKeyStrokeParams.alphaFarEnabled) == 0;
    }

    public final float getAlphaFarEnabled() {
        return this.alphaFarEnabled;
    }

    public final float getAlphaNearEnabled() {
        return this.alphaNearEnabled;
    }

    public final float getMix() {
        return this.mix;
    }

    public final float getPow() {
        return this.pow;
    }

    public final float getRatio() {
        return this.ratio;
    }

    public final ColorData getStrokeColor() {
        return this.strokeColor;
    }

    public final float getTransverseFarFade() {
        return this.transverseFarFade;
    }

    public final float getTransverseFarSolid() {
        return this.transverseFarSolid;
    }

    public final float getTransverseNearFade() {
        return this.transverseNearFade;
    }

    public final float getTransverseNearSolid() {
        return this.transverseNearSolid;
    }

    public final float getVerticalFarFade() {
        return this.verticalFarFade;
    }

    public final float getVerticalFarSolid() {
        return this.verticalFarSolid;
    }

    public final float getVerticalNearFade() {
        return this.verticalNearFade;
    }

    public final float getVerticalNearSolid() {
        return this.verticalNearSolid;
    }

    public final int hashCode() {
        return Float.hashCode(this.alphaFarEnabled) + ChangeSize$$ExternalSyntheticOutline0.m(this.alphaNearEnabled, ChangeSize$$ExternalSyntheticOutline0.m(this.mix, ChangeSize$$ExternalSyntheticOutline0.m(this.pow, ChangeSize$$ExternalSyntheticOutline0.m(this.ratio, ChangeSize$$ExternalSyntheticOutline0.m(this.transverseFarFade, ChangeSize$$ExternalSyntheticOutline0.m(this.transverseFarSolid, ChangeSize$$ExternalSyntheticOutline0.m(this.transverseNearFade, ChangeSize$$ExternalSyntheticOutline0.m(this.transverseNearSolid, ChangeSize$$ExternalSyntheticOutline0.m(this.verticalFarFade, ChangeSize$$ExternalSyntheticOutline0.m(this.verticalFarSolid, ChangeSize$$ExternalSyntheticOutline0.m(this.verticalNearFade, ChangeSize$$ExternalSyntheticOutline0.m(this.verticalNearSolid, this.strokeColor.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setAlphaFarEnabled(float f) {
        this.alphaFarEnabled = f;
    }

    public final void setAlphaNearEnabled(float f) {
        this.alphaNearEnabled = f;
    }

    public final void setMix(float f) {
        this.mix = f;
    }

    public final void setPow(float f) {
        this.pow = f;
    }

    public final void setRatio(float f) {
        this.ratio = f;
    }

    public final void setStrokeColor(ColorData colorData) {
        this.strokeColor = colorData;
    }

    public final void setTransverseFarFade(float f) {
        this.transverseFarFade = f;
    }

    public final void setTransverseFarSolid(float f) {
        this.transverseFarSolid = f;
    }

    public final void setTransverseNearFade(float f) {
        this.transverseNearFade = f;
    }

    public final void setTransverseNearSolid(float f) {
        this.transverseNearSolid = f;
    }

    public final void setVerticalFarFade(float f) {
        this.verticalFarFade = f;
    }

    public final void setVerticalFarSolid(float f) {
        this.verticalFarSolid = f;
    }

    public final void setVerticalNearFade(float f) {
        this.verticalNearFade = f;
    }

    public final void setVerticalNearSolid(float f) {
        this.verticalNearSolid = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialKeyStrokeParams(strokeColor=");
        sb.append(this.strokeColor);
        sb.append(", verticalNearSolid=");
        sb.append(this.verticalNearSolid);
        sb.append(", verticalNearFade=");
        sb.append(this.verticalNearFade);
        sb.append(", verticalFarSolid=");
        sb.append(this.verticalFarSolid);
        sb.append(", verticalFarFade=");
        sb.append(this.verticalFarFade);
        sb.append(", transverseNearSolid=");
        sb.append(this.transverseNearSolid);
        sb.append(", transverseNearFade=");
        sb.append(this.transverseNearFade);
        sb.append(", transverseFarSolid=");
        sb.append(this.transverseFarSolid);
        sb.append(", transverseFarFade=");
        sb.append(this.transverseFarFade);
        sb.append(", ratio=");
        sb.append(this.ratio);
        sb.append(", pow=");
        sb.append(this.pow);
        sb.append(", mix=");
        sb.append(this.mix);
        sb.append(", alphaNearEnabled=");
        sb.append(this.alphaNearEnabled);
        sb.append(", alphaFarEnabled=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.alphaFarEnabled, ')');
    }
}
