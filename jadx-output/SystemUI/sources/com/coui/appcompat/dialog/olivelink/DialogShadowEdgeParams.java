package com.coui.appcompat.dialog.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DialogShadowEdgeParams {
    public static final Companion Companion = new Companion();
    public float darkfadeAlphaX;
    public float darkfadeAlphaY;
    public float darkfadeWidthScale;
    public float darklineAlpha;
    public float darklineAngle;
    public float darklineWidth;
    public float fadeAlphaX;
    public float fadeAlphaY;
    public float fadeWidthScale;
    public float lineAlpha;
    public float lineAngle;
    public float lineWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DialogShadowEdgeParams(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        this.lineWidth = f;
        this.darklineWidth = f2;
        this.lineAlpha = f3;
        this.darklineAlpha = f4;
        this.lineAngle = f5;
        this.darklineAngle = f6;
        this.fadeWidthScale = f7;
        this.darkfadeWidthScale = f8;
        this.fadeAlphaX = f9;
        this.fadeAlphaY = f10;
        this.darkfadeAlphaX = f11;
        this.darkfadeAlphaY = f12;
    }

    public static /* synthetic */ void getDarkfadeAlphaX$annotations() {
    }

    public static /* synthetic */ void getDarkfadeAlphaY$annotations() {
    }

    public static /* synthetic */ void getDarkfadeWidthScale$annotations() {
    }

    public static /* synthetic */ void getDarklineAlpha$annotations() {
    }

    public static /* synthetic */ void getDarklineAngle$annotations() {
    }

    public static /* synthetic */ void getDarklineWidth$annotations() {
    }

    public static /* synthetic */ void getFadeAlphaX$annotations() {
    }

    public static /* synthetic */ void getFadeAlphaY$annotations() {
    }

    public static /* synthetic */ void getFadeWidthScale$annotations() {
    }

    public static /* synthetic */ void getLineAlpha$annotations() {
    }

    public static /* synthetic */ void getLineAngle$annotations() {
    }

    public static /* synthetic */ void getLineWidth$annotations() {
    }

    public final DialogShadowEdgeParams copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        return new DialogShadowEdgeParams(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DialogShadowEdgeParams)) {
            return false;
        }
        DialogShadowEdgeParams dialogShadowEdgeParams = (DialogShadowEdgeParams) obj;
        return Float.compare(this.lineWidth, dialogShadowEdgeParams.lineWidth) == 0 && Float.compare(this.darklineWidth, dialogShadowEdgeParams.darklineWidth) == 0 && Float.compare(this.lineAlpha, dialogShadowEdgeParams.lineAlpha) == 0 && Float.compare(this.darklineAlpha, dialogShadowEdgeParams.darklineAlpha) == 0 && Float.compare(this.lineAngle, dialogShadowEdgeParams.lineAngle) == 0 && Float.compare(this.darklineAngle, dialogShadowEdgeParams.darklineAngle) == 0 && Float.compare(this.fadeWidthScale, dialogShadowEdgeParams.fadeWidthScale) == 0 && Float.compare(this.darkfadeWidthScale, dialogShadowEdgeParams.darkfadeWidthScale) == 0 && Float.compare(this.fadeAlphaX, dialogShadowEdgeParams.fadeAlphaX) == 0 && Float.compare(this.fadeAlphaY, dialogShadowEdgeParams.fadeAlphaY) == 0 && Float.compare(this.darkfadeAlphaX, dialogShadowEdgeParams.darkfadeAlphaX) == 0 && Float.compare(this.darkfadeAlphaY, dialogShadowEdgeParams.darkfadeAlphaY) == 0;
    }

    public final float getDarkfadeAlphaX() {
        return this.darkfadeAlphaX;
    }

    public final float getDarkfadeAlphaY() {
        return this.darkfadeAlphaY;
    }

    public final float getDarkfadeWidthScale() {
        return this.darkfadeWidthScale;
    }

    public final float getDarklineAlpha() {
        return this.darklineAlpha;
    }

    public final float getDarklineAngle() {
        return this.darklineAngle;
    }

    public final float getDarklineWidth() {
        return this.darklineWidth;
    }

    public final float getFadeAlphaX() {
        return this.fadeAlphaX;
    }

    public final float getFadeAlphaY() {
        return this.fadeAlphaY;
    }

    public final float getFadeWidthScale() {
        return this.fadeWidthScale;
    }

    public final float getLineAlpha() {
        return this.lineAlpha;
    }

    public final float getLineAngle() {
        return this.lineAngle;
    }

    public final float getLineWidth() {
        return this.lineWidth;
    }

    public final int hashCode() {
        return Float.hashCode(this.darkfadeAlphaY) + ChangeSize$$ExternalSyntheticOutline0.m(this.darkfadeAlphaX, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeAlphaY, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeAlphaX, ChangeSize$$ExternalSyntheticOutline0.m(this.darkfadeWidthScale, ChangeSize$$ExternalSyntheticOutline0.m(this.fadeWidthScale, ChangeSize$$ExternalSyntheticOutline0.m(this.darklineAngle, ChangeSize$$ExternalSyntheticOutline0.m(this.lineAngle, ChangeSize$$ExternalSyntheticOutline0.m(this.darklineAlpha, ChangeSize$$ExternalSyntheticOutline0.m(this.lineAlpha, ChangeSize$$ExternalSyntheticOutline0.m(this.darklineWidth, Float.hashCode(this.lineWidth) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setDarkfadeAlphaX(float f) {
        this.darkfadeAlphaX = f;
    }

    public final void setDarkfadeAlphaY(float f) {
        this.darkfadeAlphaY = f;
    }

    public final void setDarkfadeWidthScale(float f) {
        this.darkfadeWidthScale = f;
    }

    public final void setDarklineAlpha(float f) {
        this.darklineAlpha = f;
    }

    public final void setDarklineAngle(float f) {
        this.darklineAngle = f;
    }

    public final void setDarklineWidth(float f) {
        this.darklineWidth = f;
    }

    public final void setFadeAlphaX(float f) {
        this.fadeAlphaX = f;
    }

    public final void setFadeAlphaY(float f) {
        this.fadeAlphaY = f;
    }

    public final void setFadeWidthScale(float f) {
        this.fadeWidthScale = f;
    }

    public final void setLineAlpha(float f) {
        this.lineAlpha = f;
    }

    public final void setLineAngle(float f) {
        this.lineAngle = f;
    }

    public final void setLineWidth(float f) {
        this.lineWidth = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DialogShadowEdgeParams(lineWidth=");
        sb.append(this.lineWidth);
        sb.append(", darklineWidth=");
        sb.append(this.darklineWidth);
        sb.append(", lineAlpha=");
        sb.append(this.lineAlpha);
        sb.append(", darklineAlpha=");
        sb.append(this.darklineAlpha);
        sb.append(", lineAngle=");
        sb.append(this.lineAngle);
        sb.append(", darklineAngle=");
        sb.append(this.darklineAngle);
        sb.append(", fadeWidthScale=");
        sb.append(this.fadeWidthScale);
        sb.append(", darkfadeWidthScale=");
        sb.append(this.darkfadeWidthScale);
        sb.append(", fadeAlphaX=");
        sb.append(this.fadeAlphaX);
        sb.append(", fadeAlphaY=");
        sb.append(this.fadeAlphaY);
        sb.append(", darkfadeAlphaX=");
        sb.append(this.darkfadeAlphaX);
        sb.append(", darkfadeAlphaY=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.darkfadeAlphaY, ')');
    }
}
