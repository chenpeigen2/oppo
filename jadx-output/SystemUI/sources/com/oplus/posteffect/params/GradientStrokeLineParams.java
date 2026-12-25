package com.oplus.posteffect.params;

import android.graphics.Color;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GradientStrokeLineParams {
    public static final Companion Companion = new Companion();
    public float ratio;
    public float strokeLineAlphaFar;
    public float strokeLineAlphaNear;
    private Color strokeLineColor;
    public float strokeLineMix;
    public float strokeLinePow;
    public float strokeLineTransverseFarFade;
    public float strokeLineTransverseFarSolid;
    public float strokeLineTransverseNearFade;
    public float strokeLineTransverseNearSolid;
    public float strokeLineVerticalFarFade;
    public float strokeLineVerticalFarSolid;
    public float strokeLineVerticalNearFade;
    public float strokeLineVerticalNearSolid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public GradientStrokeLineParams(Color color, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        this.strokeLineColor = color;
        this.strokeLineVerticalNearSolid = f;
        this.strokeLineVerticalNearFade = f2;
        this.strokeLineVerticalFarSolid = f3;
        this.strokeLineVerticalFarFade = f4;
        this.strokeLineAlphaNear = f5;
        this.strokeLineAlphaFar = f6;
        this.strokeLineTransverseNearSolid = f7;
        this.strokeLineTransverseNearFade = f8;
        this.strokeLineTransverseFarSolid = f9;
        this.strokeLineTransverseFarFade = f10;
        this.ratio = f11;
        this.strokeLinePow = f12;
        this.strokeLineMix = f13;
    }

    public static /* synthetic */ GradientStrokeLineParams copy$default(GradientStrokeLineParams gradientStrokeLineParams, Color color, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, int i) {
        Color color2;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        Color color3 = (i & 1) != 0 ? gradientStrokeLineParams.strokeLineColor : color;
        float f19 = (i & 2) != 0 ? gradientStrokeLineParams.strokeLineVerticalNearSolid : f;
        float f20 = (i & 4) != 0 ? gradientStrokeLineParams.strokeLineVerticalNearFade : f2;
        float f21 = (i & 8) != 0 ? gradientStrokeLineParams.strokeLineVerticalFarSolid : f3;
        float f22 = (i & 16) != 0 ? gradientStrokeLineParams.strokeLineVerticalFarFade : f4;
        float f23 = gradientStrokeLineParams.strokeLineAlphaNear;
        Color color4 = color3;
        float f24 = f19;
        float f25 = f20;
        float f26 = f21;
        float f27 = f22;
        float f28 = gradientStrokeLineParams.strokeLineAlphaFar;
        float f29 = (i & 128) != 0 ? gradientStrokeLineParams.strokeLineTransverseNearSolid : f5;
        float f30 = (i & 256) != 0 ? gradientStrokeLineParams.strokeLineTransverseNearFade : f6;
        float f31 = (i & 512) != 0 ? gradientStrokeLineParams.strokeLineTransverseFarSolid : f7;
        float f32 = (i & 1024) != 0 ? gradientStrokeLineParams.strokeLineTransverseFarFade : f8;
        float f33 = (i & 2048) != 0 ? gradientStrokeLineParams.ratio : f9;
        float f34 = (i & 4096) != 0 ? gradientStrokeLineParams.strokeLinePow : f10;
        if ((i & 8192) != 0) {
            float f35 = f34;
            f18 = gradientStrokeLineParams.strokeLineMix;
            color2 = color4;
            f12 = f29;
            f13 = f30;
            f14 = f31;
            f15 = f32;
            f16 = f33;
            f17 = f35;
        } else {
            color2 = color4;
            f12 = f29;
            f13 = f30;
            f14 = f31;
            f15 = f32;
            f16 = f33;
            f17 = f34;
            f18 = f11;
        }
        return gradientStrokeLineParams.copy(color2, f24, f25, f26, f27, f23, f28, f12, f13, f14, f15, f16, f17, f18);
    }

    public final Color component1() {
        return this.strokeLineColor;
    }

    public final GradientStrokeLineParams copy(Color color, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        return new GradientStrokeLineParams(color, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13);
    }

    public final void copyFrom(GradientStrokeLineParams gradientStrokeLineParams) {
        Color colorValueOf;
        if (gradientStrokeLineParams == null || (colorValueOf = gradientStrokeLineParams.strokeLineColor) == null) {
            colorValueOf = Color.valueOf(-1);
        }
        this.strokeLineColor = colorValueOf;
        this.strokeLineVerticalNearSolid = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineVerticalNearSolid : 0.0f;
        this.strokeLineVerticalNearFade = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineVerticalNearFade : 0.0f;
        this.strokeLineVerticalFarSolid = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineVerticalFarSolid : 0.0f;
        this.strokeLineVerticalFarFade = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineVerticalFarFade : 0.0f;
        this.strokeLineAlphaNear = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineAlphaNear : 0.0f;
        this.strokeLineAlphaFar = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineAlphaFar : 0.0f;
        this.strokeLineTransverseNearSolid = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineTransverseNearSolid : 0.0f;
        this.strokeLineTransverseNearFade = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineTransverseNearFade : 0.0f;
        this.strokeLineTransverseFarSolid = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineTransverseFarSolid : 0.0f;
        this.strokeLineTransverseFarFade = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineTransverseFarFade : 0.0f;
        this.ratio = gradientStrokeLineParams != null ? gradientStrokeLineParams.ratio : 0.0f;
        this.strokeLinePow = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLinePow : 0.0f;
        this.strokeLineMix = gradientStrokeLineParams != null ? gradientStrokeLineParams.strokeLineMix : 0.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GradientStrokeLineParams)) {
            return false;
        }
        GradientStrokeLineParams gradientStrokeLineParams = (GradientStrokeLineParams) obj;
        return Intrinsics.areEqual(this.strokeLineColor, gradientStrokeLineParams.strokeLineColor) && Float.compare(this.strokeLineVerticalNearSolid, gradientStrokeLineParams.strokeLineVerticalNearSolid) == 0 && Float.compare(this.strokeLineVerticalNearFade, gradientStrokeLineParams.strokeLineVerticalNearFade) == 0 && Float.compare(this.strokeLineVerticalFarSolid, gradientStrokeLineParams.strokeLineVerticalFarSolid) == 0 && Float.compare(this.strokeLineVerticalFarFade, gradientStrokeLineParams.strokeLineVerticalFarFade) == 0 && Float.compare(this.strokeLineAlphaNear, gradientStrokeLineParams.strokeLineAlphaNear) == 0 && Float.compare(this.strokeLineAlphaFar, gradientStrokeLineParams.strokeLineAlphaFar) == 0 && Float.compare(this.strokeLineTransverseNearSolid, gradientStrokeLineParams.strokeLineTransverseNearSolid) == 0 && Float.compare(this.strokeLineTransverseNearFade, gradientStrokeLineParams.strokeLineTransverseNearFade) == 0 && Float.compare(this.strokeLineTransverseFarSolid, gradientStrokeLineParams.strokeLineTransverseFarSolid) == 0 && Float.compare(this.strokeLineTransverseFarFade, gradientStrokeLineParams.strokeLineTransverseFarFade) == 0 && Float.compare(this.ratio, gradientStrokeLineParams.ratio) == 0 && Float.compare(this.strokeLinePow, gradientStrokeLineParams.strokeLinePow) == 0 && Float.compare(this.strokeLineMix, gradientStrokeLineParams.strokeLineMix) == 0;
    }

    public final float getRatio() {
        return this.ratio;
    }

    public final float getStrokeLineAlphaFar() {
        return this.strokeLineAlphaFar;
    }

    public final float getStrokeLineAlphaNear() {
        return this.strokeLineAlphaNear;
    }

    public final Color getStrokeLineColor() {
        return this.strokeLineColor;
    }

    public final float getStrokeLineMix() {
        return this.strokeLineMix;
    }

    public final float getStrokeLinePow() {
        return this.strokeLinePow;
    }

    public final float getStrokeLineTransverseFarFade() {
        return this.strokeLineTransverseFarFade;
    }

    public final float getStrokeLineTransverseFarSolid() {
        return this.strokeLineTransverseFarSolid;
    }

    public final float getStrokeLineTransverseNearFade() {
        return this.strokeLineTransverseNearFade;
    }

    public final float getStrokeLineTransverseNearSolid() {
        return this.strokeLineTransverseNearSolid;
    }

    public final float getStrokeLineVerticalFarFade() {
        return this.strokeLineVerticalFarFade;
    }

    public final float getStrokeLineVerticalFarSolid() {
        return this.strokeLineVerticalFarSolid;
    }

    public final float getStrokeLineVerticalNearFade() {
        return this.strokeLineVerticalNearFade;
    }

    public final float getStrokeLineVerticalNearSolid() {
        return this.strokeLineVerticalNearSolid;
    }

    public final int hashCode() {
        return Float.hashCode(this.strokeLineMix) + ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLinePow, ChangeSize$$ExternalSyntheticOutline0.m(this.ratio, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLineTransverseFarFade, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLineTransverseFarSolid, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLineTransverseNearFade, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLineTransverseNearSolid, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLineAlphaFar, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLineAlphaNear, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLineVerticalFarFade, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLineVerticalFarSolid, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLineVerticalNearFade, ChangeSize$$ExternalSyntheticOutline0.m(this.strokeLineVerticalNearSolid, this.strokeLineColor.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final boolean isValid() {
        return this.strokeLineAlphaNear > 0.0f || this.strokeLineAlphaFar > 0.0f;
    }

    public final void setRatio(float f) {
        this.ratio = f;
    }

    public final void setStrokeLineAlphaFar(float f) {
        this.strokeLineAlphaFar = f;
    }

    public final void setStrokeLineAlphaNear(float f) {
        this.strokeLineAlphaNear = f;
    }

    public final void setStrokeLineColor(Color color) {
        this.strokeLineColor = color;
    }

    public final void setStrokeLineMix(float f) {
        this.strokeLineMix = f;
    }

    public final void setStrokeLinePow(float f) {
        this.strokeLinePow = f;
    }

    public final void setStrokeLineTransverseFarFade(float f) {
        this.strokeLineTransverseFarFade = f;
    }

    public final void setStrokeLineTransverseFarSolid(float f) {
        this.strokeLineTransverseFarSolid = f;
    }

    public final void setStrokeLineTransverseNearFade(float f) {
        this.strokeLineTransverseNearFade = f;
    }

    public final void setStrokeLineTransverseNearSolid(float f) {
        this.strokeLineTransverseNearSolid = f;
    }

    public final void setStrokeLineVerticalFarFade(float f) {
        this.strokeLineVerticalFarFade = f;
    }

    public final void setStrokeLineVerticalFarSolid(float f) {
        this.strokeLineVerticalFarSolid = f;
    }

    public final void setStrokeLineVerticalNearFade(float f) {
        this.strokeLineVerticalNearFade = f;
    }

    public final void setStrokeLineVerticalNearSolid(float f) {
        this.strokeLineVerticalNearSolid = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GradientStrokeLineParams(strokeLineColor=");
        sb.append(this.strokeLineColor);
        sb.append(", strokeLineVerticalNearSolid=");
        sb.append(this.strokeLineVerticalNearSolid);
        sb.append(", strokeLineVerticalNearFade=");
        sb.append(this.strokeLineVerticalNearFade);
        sb.append(", strokeLineVerticalFarSolid=");
        sb.append(this.strokeLineVerticalFarSolid);
        sb.append(", strokeLineVerticalFarFade=");
        sb.append(this.strokeLineVerticalFarFade);
        sb.append(", strokeLineAlphaNear=");
        sb.append(this.strokeLineAlphaNear);
        sb.append(", strokeLineAlphaFar=");
        sb.append(this.strokeLineAlphaFar);
        sb.append(", strokeLineTransverseNearSolid=");
        sb.append(this.strokeLineTransverseNearSolid);
        sb.append(", strokeLineTransverseNearFade=");
        sb.append(this.strokeLineTransverseNearFade);
        sb.append(", strokeLineTransverseFarSolid=");
        sb.append(this.strokeLineTransverseFarSolid);
        sb.append(", strokeLineTransverseFarFade=");
        sb.append(this.strokeLineTransverseFarFade);
        sb.append(", ratio=");
        sb.append(this.ratio);
        sb.append(", strokeLinePow=");
        sb.append(this.strokeLinePow);
        sb.append(", strokeLineMix=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.strokeLineMix, ')');
    }

    public /* synthetic */ GradientStrokeLineParams() {
        this(Color.valueOf(-1), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }
}
