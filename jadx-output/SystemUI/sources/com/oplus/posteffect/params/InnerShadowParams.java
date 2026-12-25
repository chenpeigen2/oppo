package com.oplus.posteffect.params;

import android.graphics.Color;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class InnerShadowParams {
    public static final Companion Companion = new Companion();
    public float noOffsetShadowAlpha;
    public float noOffsetShadowMix;
    public float noOffsetShadowPow;
    public float noOffsetShadowRange;
    public float offsetShadowMaxAlpha;
    public float offsetShadowMinAlpha;
    public float offsetShadowMix;
    public float offsetShadowPow;
    public float offsetShadowRange;
    public float offsetShadowScaleX;
    public float offsetShadowScaleY;
    public float offsetShadowX;
    public float offsetShadowY;
    private Color shadowColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public InnerShadowParams(Color color, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        this.shadowColor = color;
        this.offsetShadowMaxAlpha = f;
        this.offsetShadowMinAlpha = f2;
        this.noOffsetShadowAlpha = f3;
        this.offsetShadowRange = f4;
        this.offsetShadowX = f5;
        this.offsetShadowY = f6;
        this.offsetShadowScaleX = f7;
        this.offsetShadowScaleY = f8;
        this.offsetShadowPow = f9;
        this.offsetShadowMix = f10;
        this.noOffsetShadowRange = f11;
        this.noOffsetShadowPow = f12;
        this.noOffsetShadowMix = f13;
    }

    public static /* synthetic */ InnerShadowParams copy$default(InnerShadowParams innerShadowParams, Color color, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, int i) {
        Color color2;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        Color color3 = (i & 1) != 0 ? innerShadowParams.shadowColor : color;
        float f21 = innerShadowParams.offsetShadowMaxAlpha;
        Color color4 = color3;
        float f22 = innerShadowParams.offsetShadowMinAlpha;
        float f23 = innerShadowParams.noOffsetShadowAlpha;
        float f24 = (i & 16) != 0 ? innerShadowParams.offsetShadowRange : f;
        float f25 = (i & 32) != 0 ? innerShadowParams.offsetShadowX : f2;
        float f26 = (i & 64) != 0 ? innerShadowParams.offsetShadowY : f3;
        float f27 = (i & 128) != 0 ? innerShadowParams.offsetShadowScaleX : f4;
        float f28 = (i & 256) != 0 ? innerShadowParams.offsetShadowScaleY : f5;
        float f29 = (i & 512) != 0 ? innerShadowParams.offsetShadowPow : f6;
        float f30 = (i & 1024) != 0 ? innerShadowParams.offsetShadowMix : f7;
        float f31 = (i & 2048) != 0 ? innerShadowParams.noOffsetShadowRange : f8;
        float f32 = (i & 4096) != 0 ? innerShadowParams.noOffsetShadowPow : f9;
        if ((i & 8192) != 0) {
            float f33 = f32;
            f20 = innerShadowParams.noOffsetShadowMix;
            color2 = color4;
            f11 = f24;
            f12 = f25;
            f13 = f26;
            f14 = f27;
            f15 = f28;
            f16 = f29;
            f17 = f30;
            f18 = f31;
            f19 = f33;
        } else {
            color2 = color4;
            f11 = f24;
            f12 = f25;
            f13 = f26;
            f14 = f27;
            f15 = f28;
            f16 = f29;
            f17 = f30;
            f18 = f31;
            f19 = f32;
            f20 = f10;
        }
        return innerShadowParams.copy(color2, f21, f22, f23, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20);
    }

    public final Color component1() {
        return this.shadowColor;
    }

    public final InnerShadowParams copy(Color color, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        return new InnerShadowParams(color, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13);
    }

    public final void copyFrom(InnerShadowParams innerShadowParams) {
        Color colorValueOf;
        if (innerShadowParams == null || (colorValueOf = innerShadowParams.shadowColor) == null) {
            colorValueOf = Color.valueOf(-1);
        }
        this.shadowColor = colorValueOf;
        this.offsetShadowMaxAlpha = innerShadowParams != null ? innerShadowParams.offsetShadowMaxAlpha : 0.0f;
        this.offsetShadowMinAlpha = innerShadowParams != null ? innerShadowParams.offsetShadowMinAlpha : 0.0f;
        this.noOffsetShadowAlpha = innerShadowParams != null ? innerShadowParams.noOffsetShadowAlpha : 0.0f;
        this.offsetShadowRange = innerShadowParams != null ? innerShadowParams.offsetShadowRange : 0.0f;
        this.offsetShadowX = innerShadowParams != null ? innerShadowParams.offsetShadowX : 0.0f;
        this.offsetShadowY = innerShadowParams != null ? innerShadowParams.offsetShadowY : 0.0f;
        this.offsetShadowScaleX = innerShadowParams != null ? innerShadowParams.offsetShadowScaleX : 1.0f;
        this.offsetShadowScaleY = innerShadowParams != null ? innerShadowParams.offsetShadowScaleY : 1.0f;
        this.offsetShadowPow = innerShadowParams != null ? innerShadowParams.offsetShadowPow : 1.0f;
        this.offsetShadowMix = innerShadowParams != null ? innerShadowParams.offsetShadowMix : 0.0f;
        this.noOffsetShadowRange = innerShadowParams != null ? innerShadowParams.noOffsetShadowRange : 0.0f;
        this.noOffsetShadowPow = innerShadowParams != null ? innerShadowParams.noOffsetShadowPow : 1.0f;
        this.noOffsetShadowMix = innerShadowParams != null ? innerShadowParams.noOffsetShadowMix : 0.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerShadowParams)) {
            return false;
        }
        InnerShadowParams innerShadowParams = (InnerShadowParams) obj;
        return Intrinsics.areEqual(this.shadowColor, innerShadowParams.shadowColor) && Float.compare(this.offsetShadowMaxAlpha, innerShadowParams.offsetShadowMaxAlpha) == 0 && Float.compare(this.offsetShadowMinAlpha, innerShadowParams.offsetShadowMinAlpha) == 0 && Float.compare(this.noOffsetShadowAlpha, innerShadowParams.noOffsetShadowAlpha) == 0 && Float.compare(this.offsetShadowRange, innerShadowParams.offsetShadowRange) == 0 && Float.compare(this.offsetShadowX, innerShadowParams.offsetShadowX) == 0 && Float.compare(this.offsetShadowY, innerShadowParams.offsetShadowY) == 0 && Float.compare(this.offsetShadowScaleX, innerShadowParams.offsetShadowScaleX) == 0 && Float.compare(this.offsetShadowScaleY, innerShadowParams.offsetShadowScaleY) == 0 && Float.compare(this.offsetShadowPow, innerShadowParams.offsetShadowPow) == 0 && Float.compare(this.offsetShadowMix, innerShadowParams.offsetShadowMix) == 0 && Float.compare(this.noOffsetShadowRange, innerShadowParams.noOffsetShadowRange) == 0 && Float.compare(this.noOffsetShadowPow, innerShadowParams.noOffsetShadowPow) == 0 && Float.compare(this.noOffsetShadowMix, innerShadowParams.noOffsetShadowMix) == 0;
    }

    public final float getNoOffsetShadowAlpha() {
        return this.noOffsetShadowAlpha;
    }

    public final float getNoOffsetShadowMix() {
        return this.noOffsetShadowMix;
    }

    public final float getNoOffsetShadowPow() {
        return this.noOffsetShadowPow;
    }

    public final float getNoOffsetShadowRange() {
        return this.noOffsetShadowRange;
    }

    public final float getOffsetShadowMaxAlpha() {
        return this.offsetShadowMaxAlpha;
    }

    public final float getOffsetShadowMinAlpha() {
        return this.offsetShadowMinAlpha;
    }

    public final float getOffsetShadowMix() {
        return this.offsetShadowMix;
    }

    public final float getOffsetShadowPow() {
        return this.offsetShadowPow;
    }

    public final float getOffsetShadowRange() {
        return this.offsetShadowRange;
    }

    public final float getOffsetShadowScaleX() {
        return this.offsetShadowScaleX;
    }

    public final float getOffsetShadowScaleY() {
        return this.offsetShadowScaleY;
    }

    public final float getOffsetShadowX() {
        return this.offsetShadowX;
    }

    public final float getOffsetShadowY() {
        return this.offsetShadowY;
    }

    public final Color getShadowColor() {
        return this.shadowColor;
    }

    public final int hashCode() {
        return Float.hashCode(this.noOffsetShadowMix) + ChangeSize$$ExternalSyntheticOutline0.m(this.noOffsetShadowPow, ChangeSize$$ExternalSyntheticOutline0.m(this.noOffsetShadowRange, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowMix, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowPow, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowScaleY, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowScaleX, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowY, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowX, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowRange, ChangeSize$$ExternalSyntheticOutline0.m(this.noOffsetShadowAlpha, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowMinAlpha, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowMaxAlpha, this.shadowColor.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setNoOffsetShadowAlpha(float f) {
        this.noOffsetShadowAlpha = f;
    }

    public final void setNoOffsetShadowMix(float f) {
        this.noOffsetShadowMix = f;
    }

    public final void setNoOffsetShadowPow(float f) {
        this.noOffsetShadowPow = f;
    }

    public final void setNoOffsetShadowRange(float f) {
        this.noOffsetShadowRange = f;
    }

    public final void setOffsetShadowMaxAlpha(float f) {
        this.offsetShadowMaxAlpha = f;
    }

    public final void setOffsetShadowMinAlpha(float f) {
        this.offsetShadowMinAlpha = f;
    }

    public final void setOffsetShadowMix(float f) {
        this.offsetShadowMix = f;
    }

    public final void setOffsetShadowPow(float f) {
        this.offsetShadowPow = f;
    }

    public final void setOffsetShadowRange(float f) {
        this.offsetShadowRange = f;
    }

    public final void setOffsetShadowScaleX(float f) {
        this.offsetShadowScaleX = f;
    }

    public final void setOffsetShadowScaleY(float f) {
        this.offsetShadowScaleY = f;
    }

    public final void setOffsetShadowX(float f) {
        this.offsetShadowX = f;
    }

    public final void setOffsetShadowY(float f) {
        this.offsetShadowY = f;
    }

    public final void setShadowColor(Color color) {
        this.shadowColor = color;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("InnerShadowParams(shadowColor=");
        sb.append(this.shadowColor);
        sb.append(", offsetShadowMaxAlpha=");
        sb.append(this.offsetShadowMaxAlpha);
        sb.append(", offsetShadowMinAlpha=");
        sb.append(this.offsetShadowMinAlpha);
        sb.append(", noOffsetShadowAlpha=");
        sb.append(this.noOffsetShadowAlpha);
        sb.append(", offsetShadowRange=");
        sb.append(this.offsetShadowRange);
        sb.append(", offsetShadowX=");
        sb.append(this.offsetShadowX);
        sb.append(", offsetShadowY=");
        sb.append(this.offsetShadowY);
        sb.append(", offsetShadowScaleX=");
        sb.append(this.offsetShadowScaleX);
        sb.append(", offsetShadowScaleY=");
        sb.append(this.offsetShadowScaleY);
        sb.append(", offsetShadowPow=");
        sb.append(this.offsetShadowPow);
        sb.append(", offsetShadowMix=");
        sb.append(this.offsetShadowMix);
        sb.append(", noOffsetShadowRange=");
        sb.append(this.noOffsetShadowRange);
        sb.append(", noOffsetShadowPow=");
        sb.append(this.noOffsetShadowPow);
        sb.append(", noOffsetShadowMix=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.noOffsetShadowMix, ')');
    }

    public /* synthetic */ InnerShadowParams() {
        this(Color.valueOf(-1), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f);
    }
}
