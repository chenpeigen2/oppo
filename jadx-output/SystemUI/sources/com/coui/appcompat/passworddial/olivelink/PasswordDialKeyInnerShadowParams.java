package com.coui.appcompat.passworddial.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.iola.ColorData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PasswordDialKeyInnerShadowParams {
    public static final Companion Companion = new Companion();
    public float noOffsetShadowAlpha;
    public float noOffsetShadowMix;
    public float noOffsetShadowPow;
    public float noOffsetShadowRangeDp;
    public float offsetShadowMaxAlpha;
    public float offsetShadowMinAlpha;
    public float offsetShadowMix;
    public float offsetShadowPow;
    public float offsetShadowRangeDp;
    public float offsetShadowScaleX;
    public float offsetShadowScaleY;
    public float offsetShadowXDp;
    public float offsetShadowYDp;
    private ColorData shadowColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PasswordDialKeyInnerShadowParams(ColorData colorData, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        this.shadowColor = colorData;
        this.offsetShadowMaxAlpha = f;
        this.offsetShadowMinAlpha = f2;
        this.noOffsetShadowAlpha = f3;
        this.offsetShadowRangeDp = f4;
        this.offsetShadowXDp = f5;
        this.offsetShadowYDp = f6;
        this.offsetShadowScaleX = f7;
        this.offsetShadowScaleY = f8;
        this.offsetShadowPow = f9;
        this.offsetShadowMix = f10;
        this.noOffsetShadowRangeDp = f11;
        this.noOffsetShadowPow = f12;
        this.noOffsetShadowMix = f13;
    }

    public static /* synthetic */ void getNoOffsetShadowAlpha$annotations() {
    }

    public static /* synthetic */ void getNoOffsetShadowMix$annotations() {
    }

    public static /* synthetic */ void getNoOffsetShadowPow$annotations() {
    }

    public static /* synthetic */ void getNoOffsetShadowRangeDp$annotations() {
    }

    public static /* synthetic */ void getOffsetShadowMaxAlpha$annotations() {
    }

    public static /* synthetic */ void getOffsetShadowMinAlpha$annotations() {
    }

    public static /* synthetic */ void getOffsetShadowMix$annotations() {
    }

    public static /* synthetic */ void getOffsetShadowPow$annotations() {
    }

    public static /* synthetic */ void getOffsetShadowRangeDp$annotations() {
    }

    public static /* synthetic */ void getOffsetShadowScaleX$annotations() {
    }

    public static /* synthetic */ void getOffsetShadowScaleY$annotations() {
    }

    public static /* synthetic */ void getOffsetShadowXDp$annotations() {
    }

    public static /* synthetic */ void getOffsetShadowYDp$annotations() {
    }

    public static /* synthetic */ void getShadowColor$annotations() {
    }

    public final ColorData component1() {
        return this.shadowColor;
    }

    public final PasswordDialKeyInnerShadowParams copy(ColorData colorData, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        return new PasswordDialKeyInnerShadowParams(colorData, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialKeyInnerShadowParams)) {
            return false;
        }
        PasswordDialKeyInnerShadowParams passwordDialKeyInnerShadowParams = (PasswordDialKeyInnerShadowParams) obj;
        return Intrinsics.areEqual(this.shadowColor, passwordDialKeyInnerShadowParams.shadowColor) && Float.compare(this.offsetShadowMaxAlpha, passwordDialKeyInnerShadowParams.offsetShadowMaxAlpha) == 0 && Float.compare(this.offsetShadowMinAlpha, passwordDialKeyInnerShadowParams.offsetShadowMinAlpha) == 0 && Float.compare(this.noOffsetShadowAlpha, passwordDialKeyInnerShadowParams.noOffsetShadowAlpha) == 0 && Float.compare(this.offsetShadowRangeDp, passwordDialKeyInnerShadowParams.offsetShadowRangeDp) == 0 && Float.compare(this.offsetShadowXDp, passwordDialKeyInnerShadowParams.offsetShadowXDp) == 0 && Float.compare(this.offsetShadowYDp, passwordDialKeyInnerShadowParams.offsetShadowYDp) == 0 && Float.compare(this.offsetShadowScaleX, passwordDialKeyInnerShadowParams.offsetShadowScaleX) == 0 && Float.compare(this.offsetShadowScaleY, passwordDialKeyInnerShadowParams.offsetShadowScaleY) == 0 && Float.compare(this.offsetShadowPow, passwordDialKeyInnerShadowParams.offsetShadowPow) == 0 && Float.compare(this.offsetShadowMix, passwordDialKeyInnerShadowParams.offsetShadowMix) == 0 && Float.compare(this.noOffsetShadowRangeDp, passwordDialKeyInnerShadowParams.noOffsetShadowRangeDp) == 0 && Float.compare(this.noOffsetShadowPow, passwordDialKeyInnerShadowParams.noOffsetShadowPow) == 0 && Float.compare(this.noOffsetShadowMix, passwordDialKeyInnerShadowParams.noOffsetShadowMix) == 0;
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

    public final float getNoOffsetShadowRangeDp() {
        return this.noOffsetShadowRangeDp;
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

    public final float getOffsetShadowRangeDp() {
        return this.offsetShadowRangeDp;
    }

    public final float getOffsetShadowScaleX() {
        return this.offsetShadowScaleX;
    }

    public final float getOffsetShadowScaleY() {
        return this.offsetShadowScaleY;
    }

    public final float getOffsetShadowXDp() {
        return this.offsetShadowXDp;
    }

    public final float getOffsetShadowYDp() {
        return this.offsetShadowYDp;
    }

    public final ColorData getShadowColor() {
        return this.shadowColor;
    }

    public final int hashCode() {
        return Float.hashCode(this.noOffsetShadowMix) + ChangeSize$$ExternalSyntheticOutline0.m(this.noOffsetShadowPow, ChangeSize$$ExternalSyntheticOutline0.m(this.noOffsetShadowRangeDp, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowMix, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowPow, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowScaleY, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowScaleX, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowYDp, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowXDp, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowRangeDp, ChangeSize$$ExternalSyntheticOutline0.m(this.noOffsetShadowAlpha, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowMinAlpha, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetShadowMaxAlpha, this.shadowColor.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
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

    public final void setNoOffsetShadowRangeDp(float f) {
        this.noOffsetShadowRangeDp = f;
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

    public final void setOffsetShadowRangeDp(float f) {
        this.offsetShadowRangeDp = f;
    }

    public final void setOffsetShadowScaleX(float f) {
        this.offsetShadowScaleX = f;
    }

    public final void setOffsetShadowScaleY(float f) {
        this.offsetShadowScaleY = f;
    }

    public final void setOffsetShadowXDp(float f) {
        this.offsetShadowXDp = f;
    }

    public final void setOffsetShadowYDp(float f) {
        this.offsetShadowYDp = f;
    }

    public final void setShadowColor(ColorData colorData) {
        this.shadowColor = colorData;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialKeyInnerShadowParams(shadowColor=");
        sb.append(this.shadowColor);
        sb.append(", offsetShadowMaxAlpha=");
        sb.append(this.offsetShadowMaxAlpha);
        sb.append(", offsetShadowMinAlpha=");
        sb.append(this.offsetShadowMinAlpha);
        sb.append(", noOffsetShadowAlpha=");
        sb.append(this.noOffsetShadowAlpha);
        sb.append(", offsetShadowRangeDp=");
        sb.append(this.offsetShadowRangeDp);
        sb.append(", offsetShadowXDp=");
        sb.append(this.offsetShadowXDp);
        sb.append(", offsetShadowYDp=");
        sb.append(this.offsetShadowYDp);
        sb.append(", offsetShadowScaleX=");
        sb.append(this.offsetShadowScaleX);
        sb.append(", offsetShadowScaleY=");
        sb.append(this.offsetShadowScaleY);
        sb.append(", offsetShadowPow=");
        sb.append(this.offsetShadowPow);
        sb.append(", offsetShadowMix=");
        sb.append(this.offsetShadowMix);
        sb.append(", noOffsetShadowRangeDp=");
        sb.append(this.noOffsetShadowRangeDp);
        sb.append(", noOffsetShadowPow=");
        sb.append(this.noOffsetShadowPow);
        sb.append(", noOffsetShadowMix=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.noOffsetShadowMix, ')');
    }
}
