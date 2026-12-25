package com.coui.appcompat.passworddial.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.iola.ColorData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PasswordDialKeyOpticsParams {
    public static final Companion Companion = new Companion();
    public float opticsAlphaTarget;
    private ColorData opticsColor;
    public float opticsOffsetXDp;
    public float opticsOffsetYDp;
    public float opticsScaleX;
    public float opticsScaleY;
    public float opticsWidthDp;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PasswordDialKeyOpticsParams(ColorData colorData, float f, float f2, float f3, float f4, float f5, float f6) {
        this.opticsColor = colorData;
        this.opticsAlphaTarget = f;
        this.opticsOffsetXDp = f2;
        this.opticsOffsetYDp = f3;
        this.opticsScaleX = f4;
        this.opticsScaleY = f5;
        this.opticsWidthDp = f6;
    }

    public static /* synthetic */ void getOpticsAlphaTarget$annotations() {
    }

    public static /* synthetic */ void getOpticsColor$annotations() {
    }

    public static /* synthetic */ void getOpticsOffsetXDp$annotations() {
    }

    public static /* synthetic */ void getOpticsOffsetYDp$annotations() {
    }

    public static /* synthetic */ void getOpticsScaleX$annotations() {
    }

    public static /* synthetic */ void getOpticsScaleY$annotations() {
    }

    public static /* synthetic */ void getOpticsWidthDp$annotations() {
    }

    public final ColorData component1() {
        return this.opticsColor;
    }

    public final PasswordDialKeyOpticsParams copy(ColorData colorData, float f, float f2, float f3, float f4, float f5, float f6) {
        return new PasswordDialKeyOpticsParams(colorData, f, f2, f3, f4, f5, f6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialKeyOpticsParams)) {
            return false;
        }
        PasswordDialKeyOpticsParams passwordDialKeyOpticsParams = (PasswordDialKeyOpticsParams) obj;
        return Intrinsics.areEqual(this.opticsColor, passwordDialKeyOpticsParams.opticsColor) && Float.compare(this.opticsAlphaTarget, passwordDialKeyOpticsParams.opticsAlphaTarget) == 0 && Float.compare(this.opticsOffsetXDp, passwordDialKeyOpticsParams.opticsOffsetXDp) == 0 && Float.compare(this.opticsOffsetYDp, passwordDialKeyOpticsParams.opticsOffsetYDp) == 0 && Float.compare(this.opticsScaleX, passwordDialKeyOpticsParams.opticsScaleX) == 0 && Float.compare(this.opticsScaleY, passwordDialKeyOpticsParams.opticsScaleY) == 0 && Float.compare(this.opticsWidthDp, passwordDialKeyOpticsParams.opticsWidthDp) == 0;
    }

    public final float getOpticsAlphaTarget() {
        return this.opticsAlphaTarget;
    }

    public final ColorData getOpticsColor() {
        return this.opticsColor;
    }

    public final float getOpticsOffsetXDp() {
        return this.opticsOffsetXDp;
    }

    public final float getOpticsOffsetYDp() {
        return this.opticsOffsetYDp;
    }

    public final float getOpticsScaleX() {
        return this.opticsScaleX;
    }

    public final float getOpticsScaleY() {
        return this.opticsScaleY;
    }

    public final float getOpticsWidthDp() {
        return this.opticsWidthDp;
    }

    public final int hashCode() {
        return Float.hashCode(this.opticsWidthDp) + ChangeSize$$ExternalSyntheticOutline0.m(this.opticsScaleY, ChangeSize$$ExternalSyntheticOutline0.m(this.opticsScaleX, ChangeSize$$ExternalSyntheticOutline0.m(this.opticsOffsetYDp, ChangeSize$$ExternalSyntheticOutline0.m(this.opticsOffsetXDp, ChangeSize$$ExternalSyntheticOutline0.m(this.opticsAlphaTarget, this.opticsColor.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final void setOpticsAlphaTarget(float f) {
        this.opticsAlphaTarget = f;
    }

    public final void setOpticsColor(ColorData colorData) {
        this.opticsColor = colorData;
    }

    public final void setOpticsOffsetXDp(float f) {
        this.opticsOffsetXDp = f;
    }

    public final void setOpticsOffsetYDp(float f) {
        this.opticsOffsetYDp = f;
    }

    public final void setOpticsScaleX(float f) {
        this.opticsScaleX = f;
    }

    public final void setOpticsScaleY(float f) {
        this.opticsScaleY = f;
    }

    public final void setOpticsWidthDp(float f) {
        this.opticsWidthDp = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialKeyOpticsParams(opticsColor=");
        sb.append(this.opticsColor);
        sb.append(", opticsAlphaTarget=");
        sb.append(this.opticsAlphaTarget);
        sb.append(", opticsOffsetXDp=");
        sb.append(this.opticsOffsetXDp);
        sb.append(", opticsOffsetYDp=");
        sb.append(this.opticsOffsetYDp);
        sb.append(", opticsScaleX=");
        sb.append(this.opticsScaleX);
        sb.append(", opticsScaleY=");
        sb.append(this.opticsScaleY);
        sb.append(", opticsWidthDp=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.opticsWidthDp, ')');
    }
}
