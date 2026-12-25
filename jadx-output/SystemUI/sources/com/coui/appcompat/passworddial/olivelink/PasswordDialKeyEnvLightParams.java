package com.coui.appcompat.passworddial.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coui.iola.ColorData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PasswordDialKeyEnvLightParams {
    public static final Companion Companion = new Companion();
    public int receiverBlendMode;
    public float receiverCornerRadiusScale;
    public float receiverCornerSmooth;
    public float receiverGlowIntensity;
    public float receiverGlowThicknessDp;
    public float sourceAnchorX;
    public float sourceAnchorY;
    private ColorData sourceColor;
    public float sourceFalloff;
    public float sourceIntensity;
    public float sourceRadiusMinDp;
    public float sourceRadiusScale;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PasswordDialKeyEnvLightParams(ColorData colorData, float f, float f2, float f3, float f4, float f5, float f6, int i, float f7, float f8, float f9, float f10) {
        this.sourceColor = colorData;
        this.sourceIntensity = f;
        this.sourceRadiusScale = f2;
        this.sourceRadiusMinDp = f3;
        this.sourceFalloff = f4;
        this.sourceAnchorX = f5;
        this.sourceAnchorY = f6;
        this.receiverBlendMode = i;
        this.receiverCornerRadiusScale = f7;
        this.receiverCornerSmooth = f8;
        this.receiverGlowIntensity = f9;
        this.receiverGlowThicknessDp = f10;
    }

    public static /* synthetic */ void getReceiverBlendMode$annotations() {
    }

    public static /* synthetic */ void getReceiverCornerRadiusScale$annotations() {
    }

    public static /* synthetic */ void getReceiverCornerSmooth$annotations() {
    }

    public static /* synthetic */ void getReceiverGlowIntensity$annotations() {
    }

    public static /* synthetic */ void getReceiverGlowThicknessDp$annotations() {
    }

    public static /* synthetic */ void getSourceAnchorX$annotations() {
    }

    public static /* synthetic */ void getSourceAnchorY$annotations() {
    }

    public static /* synthetic */ void getSourceColor$annotations() {
    }

    public static /* synthetic */ void getSourceFalloff$annotations() {
    }

    public static /* synthetic */ void getSourceIntensity$annotations() {
    }

    public static /* synthetic */ void getSourceRadiusMinDp$annotations() {
    }

    public static /* synthetic */ void getSourceRadiusScale$annotations() {
    }

    public final ColorData component1() {
        return this.sourceColor;
    }

    public final PasswordDialKeyEnvLightParams copy(ColorData colorData, float f, float f2, float f3, float f4, float f5, float f6, int i, float f7, float f8, float f9, float f10) {
        return new PasswordDialKeyEnvLightParams(colorData, f, f2, f3, f4, f5, f6, i, f7, f8, f9, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialKeyEnvLightParams)) {
            return false;
        }
        PasswordDialKeyEnvLightParams passwordDialKeyEnvLightParams = (PasswordDialKeyEnvLightParams) obj;
        return Intrinsics.areEqual(this.sourceColor, passwordDialKeyEnvLightParams.sourceColor) && Float.compare(this.sourceIntensity, passwordDialKeyEnvLightParams.sourceIntensity) == 0 && Float.compare(this.sourceRadiusScale, passwordDialKeyEnvLightParams.sourceRadiusScale) == 0 && Float.compare(this.sourceRadiusMinDp, passwordDialKeyEnvLightParams.sourceRadiusMinDp) == 0 && Float.compare(this.sourceFalloff, passwordDialKeyEnvLightParams.sourceFalloff) == 0 && Float.compare(this.sourceAnchorX, passwordDialKeyEnvLightParams.sourceAnchorX) == 0 && Float.compare(this.sourceAnchorY, passwordDialKeyEnvLightParams.sourceAnchorY) == 0 && this.receiverBlendMode == passwordDialKeyEnvLightParams.receiverBlendMode && Float.compare(this.receiverCornerRadiusScale, passwordDialKeyEnvLightParams.receiverCornerRadiusScale) == 0 && Float.compare(this.receiverCornerSmooth, passwordDialKeyEnvLightParams.receiverCornerSmooth) == 0 && Float.compare(this.receiverGlowIntensity, passwordDialKeyEnvLightParams.receiverGlowIntensity) == 0 && Float.compare(this.receiverGlowThicknessDp, passwordDialKeyEnvLightParams.receiverGlowThicknessDp) == 0;
    }

    public final int getReceiverBlendMode() {
        return this.receiverBlendMode;
    }

    public final float getReceiverCornerRadiusScale() {
        return this.receiverCornerRadiusScale;
    }

    public final float getReceiverCornerSmooth() {
        return this.receiverCornerSmooth;
    }

    public final float getReceiverGlowIntensity() {
        return this.receiverGlowIntensity;
    }

    public final float getReceiverGlowThicknessDp() {
        return this.receiverGlowThicknessDp;
    }

    public final float getSourceAnchorX() {
        return this.sourceAnchorX;
    }

    public final float getSourceAnchorY() {
        return this.sourceAnchorY;
    }

    public final ColorData getSourceColor() {
        return this.sourceColor;
    }

    public final float getSourceFalloff() {
        return this.sourceFalloff;
    }

    public final float getSourceIntensity() {
        return this.sourceIntensity;
    }

    public final float getSourceRadiusMinDp() {
        return this.sourceRadiusMinDp;
    }

    public final float getSourceRadiusScale() {
        return this.sourceRadiusScale;
    }

    public final int hashCode() {
        return Float.hashCode(this.receiverGlowThicknessDp) + ChangeSize$$ExternalSyntheticOutline0.m(this.receiverGlowIntensity, ChangeSize$$ExternalSyntheticOutline0.m(this.receiverCornerSmooth, ChangeSize$$ExternalSyntheticOutline0.m(this.receiverCornerRadiusScale, MonoSpline$$ExternalSyntheticOutline0.m(this.receiverBlendMode, ChangeSize$$ExternalSyntheticOutline0.m(this.sourceAnchorY, ChangeSize$$ExternalSyntheticOutline0.m(this.sourceAnchorX, ChangeSize$$ExternalSyntheticOutline0.m(this.sourceFalloff, ChangeSize$$ExternalSyntheticOutline0.m(this.sourceRadiusMinDp, ChangeSize$$ExternalSyntheticOutline0.m(this.sourceRadiusScale, ChangeSize$$ExternalSyntheticOutline0.m(this.sourceIntensity, this.sourceColor.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setReceiverBlendMode(int i) {
        this.receiverBlendMode = i;
    }

    public final void setReceiverCornerRadiusScale(float f) {
        this.receiverCornerRadiusScale = f;
    }

    public final void setReceiverCornerSmooth(float f) {
        this.receiverCornerSmooth = f;
    }

    public final void setReceiverGlowIntensity(float f) {
        this.receiverGlowIntensity = f;
    }

    public final void setReceiverGlowThicknessDp(float f) {
        this.receiverGlowThicknessDp = f;
    }

    public final void setSourceAnchorX(float f) {
        this.sourceAnchorX = f;
    }

    public final void setSourceAnchorY(float f) {
        this.sourceAnchorY = f;
    }

    public final void setSourceColor(ColorData colorData) {
        this.sourceColor = colorData;
    }

    public final void setSourceFalloff(float f) {
        this.sourceFalloff = f;
    }

    public final void setSourceIntensity(float f) {
        this.sourceIntensity = f;
    }

    public final void setSourceRadiusMinDp(float f) {
        this.sourceRadiusMinDp = f;
    }

    public final void setSourceRadiusScale(float f) {
        this.sourceRadiusScale = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialKeyEnvLightParams(sourceColor=");
        sb.append(this.sourceColor);
        sb.append(", sourceIntensity=");
        sb.append(this.sourceIntensity);
        sb.append(", sourceRadiusScale=");
        sb.append(this.sourceRadiusScale);
        sb.append(", sourceRadiusMinDp=");
        sb.append(this.sourceRadiusMinDp);
        sb.append(", sourceFalloff=");
        sb.append(this.sourceFalloff);
        sb.append(", sourceAnchorX=");
        sb.append(this.sourceAnchorX);
        sb.append(", sourceAnchorY=");
        sb.append(this.sourceAnchorY);
        sb.append(", receiverBlendMode=");
        sb.append(this.receiverBlendMode);
        sb.append(", receiverCornerRadiusScale=");
        sb.append(this.receiverCornerRadiusScale);
        sb.append(", receiverCornerSmooth=");
        sb.append(this.receiverCornerSmooth);
        sb.append(", receiverGlowIntensity=");
        sb.append(this.receiverGlowIntensity);
        sb.append(", receiverGlowThicknessDp=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.receiverGlowThicknessDp, ')');
    }
}
