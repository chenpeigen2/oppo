package com.android.systemui.keyboard.shortcut.ui.composable;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InteractionsConfig {
    public final long focusOutlineColor;
    public final float focusOutlineCornerRadius;
    public final float focusOutlinePadding;
    public final float focusOutlineStrokeWidth;
    public final float hoverOverlayAlpha;
    public final long hoverOverlayColor;
    public final float hoverPadding;
    public final float pressedOverlayAlpha;
    public final long pressedOverlayColor;
    public final float pressedPadding;
    public final float surfaceCornerRadius;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InteractionsConfig(long j, long j2, long j3, float f, float f2, float f3, float f4, float f5, int i) {
        long jM3027getTransparent0d7_KjU = (i & 1) != 0 ? Color.Companion.m3027getTransparent0d7_KjU() : j;
        float f6 = (i & 2) != 0 ? 0.0f : 0.11f;
        long jM3027getTransparent0d7_KjU2 = (i & 4) != 0 ? Color.Companion.m3027getTransparent0d7_KjU() : j2;
        float f7 = (i & 8) != 0 ? 0.0f : 0.15f;
        long jM3027getTransparent0d7_KjU3 = (i & 16) != 0 ? Color.Companion.m3027getTransparent0d7_KjU() : j3;
        float fM4514constructorimpl = (i & 32) != 0 ? Dp.m4514constructorimpl(0.0f) : f;
        float fM4514constructorimpl2 = (i & 64) != 0 ? Dp.m4514constructorimpl(0.0f) : f2;
        float fM4514constructorimpl3 = (i & 128) != 0 ? Dp.m4514constructorimpl(0.0f) : f3;
        float fM4514constructorimpl4 = (i & 256) != 0 ? Dp.m4514constructorimpl(0.0f) : f4;
        float fM4514constructorimpl5 = (i & 512) != 0 ? Dp.m4514constructorimpl(0.0f) : f5;
        this(jM3027getTransparent0d7_KjU, f6, jM3027getTransparent0d7_KjU2, f7, jM3027getTransparent0d7_KjU3, fM4514constructorimpl, fM4514constructorimpl2, fM4514constructorimpl3, fM4514constructorimpl4, fM4514constructorimpl5, fM4514constructorimpl5);
    }

    /* renamed from: copy-BhP_44M, reason: not valid java name */
    public final InteractionsConfig m5907copyBhP_44M(long j, float f, long j2, float f2, long j3, float f3, float f4, float f5, float f6, float f7, float f8) {
        return new InteractionsConfig(j, f, j2, f2, j3, f3, f4, f5, f6, f7, f8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InteractionsConfig)) {
            return false;
        }
        InteractionsConfig interactionsConfig = (InteractionsConfig) obj;
        long j = interactionsConfig.hoverOverlayColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.hoverOverlayColor, j) && Float.compare(this.hoverOverlayAlpha, interactionsConfig.hoverOverlayAlpha) == 0 && ULong.m10838equalsimpl0(this.pressedOverlayColor, interactionsConfig.pressedOverlayColor) && Float.compare(this.pressedOverlayAlpha, interactionsConfig.pressedOverlayAlpha) == 0 && ULong.m10838equalsimpl0(this.focusOutlineColor, interactionsConfig.focusOutlineColor) && Dp.m4515equalsimpl0(this.focusOutlineStrokeWidth, interactionsConfig.focusOutlineStrokeWidth) && Dp.m4515equalsimpl0(this.focusOutlinePadding, interactionsConfig.focusOutlinePadding) && Dp.m4515equalsimpl0(this.surfaceCornerRadius, interactionsConfig.surfaceCornerRadius) && Dp.m4515equalsimpl0(this.focusOutlineCornerRadius, interactionsConfig.focusOutlineCornerRadius) && Dp.m4515equalsimpl0(this.hoverPadding, interactionsConfig.hoverPadding) && Dp.m4515equalsimpl0(this.pressedPadding, interactionsConfig.pressedPadding);
    }

    /* renamed from: getFocusOutlineColor-0d7_KjU, reason: not valid java name */
    public final long m5908getFocusOutlineColor0d7_KjU() {
        return this.focusOutlineColor;
    }

    /* renamed from: getFocusOutlineCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m5909getFocusOutlineCornerRadiusD9Ej5fM() {
        return this.focusOutlineCornerRadius;
    }

    /* renamed from: getFocusOutlinePadding-D9Ej5fM, reason: not valid java name */
    public final float m5910getFocusOutlinePaddingD9Ej5fM() {
        return this.focusOutlinePadding;
    }

    /* renamed from: getFocusOutlineStrokeWidth-D9Ej5fM, reason: not valid java name */
    public final float m5911getFocusOutlineStrokeWidthD9Ej5fM() {
        return this.focusOutlineStrokeWidth;
    }

    public final float getHoverOverlayAlpha() {
        return this.hoverOverlayAlpha;
    }

    /* renamed from: getHoverOverlayColor-0d7_KjU, reason: not valid java name */
    public final long m5912getHoverOverlayColor0d7_KjU() {
        return this.hoverOverlayColor;
    }

    /* renamed from: getHoverPadding-D9Ej5fM, reason: not valid java name */
    public final float m5913getHoverPaddingD9Ej5fM() {
        return this.hoverPadding;
    }

    public final float getPressedOverlayAlpha() {
        return this.pressedOverlayAlpha;
    }

    /* renamed from: getPressedOverlayColor-0d7_KjU, reason: not valid java name */
    public final long m5914getPressedOverlayColor0d7_KjU() {
        return this.pressedOverlayColor;
    }

    /* renamed from: getPressedPadding-D9Ej5fM, reason: not valid java name */
    public final float m5915getPressedPaddingD9Ej5fM() {
        return this.pressedPadding;
    }

    /* renamed from: getSurfaceCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m5916getSurfaceCornerRadiusD9Ej5fM() {
        return this.surfaceCornerRadius;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.pressedOverlayAlpha, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.hoverOverlayAlpha, Long.hashCode(this.hoverOverlayColor) * 31, 31), 31, this.pressedOverlayColor), 31), 31, this.focusOutlineColor);
        Dp.Companion companion2 = Dp.Companion;
        return Float.hashCode(this.pressedPadding) + ChangeSize$$ExternalSyntheticOutline0.m(this.hoverPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.focusOutlineCornerRadius, ChangeSize$$ExternalSyntheticOutline0.m(this.surfaceCornerRadius, ChangeSize$$ExternalSyntheticOutline0.m(this.focusOutlinePadding, ChangeSize$$ExternalSyntheticOutline0.m(this.focusOutlineStrokeWidth, iM, 31), 31), 31), 31), 31);
    }

    public String toString() {
        String strM3003toStringimpl = Color.m3003toStringimpl(this.hoverOverlayColor);
        String strM3003toStringimpl2 = Color.m3003toStringimpl(this.pressedOverlayColor);
        String strM3003toStringimpl3 = Color.m3003toStringimpl(this.focusOutlineColor);
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.focusOutlineStrokeWidth);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.focusOutlinePadding);
        String strM4516toStringimpl3 = Dp.m4516toStringimpl(this.surfaceCornerRadius);
        String strM4516toStringimpl4 = Dp.m4516toStringimpl(this.focusOutlineCornerRadius);
        String strM4516toStringimpl5 = Dp.m4516toStringimpl(this.hoverPadding);
        String strM4516toStringimpl6 = Dp.m4516toStringimpl(this.pressedPadding);
        StringBuilder sbM = ConstraintSet$$ExternalSyntheticOutline0.m("InteractionsConfig(hoverOverlayColor=", strM3003toStringimpl, ", hoverOverlayAlpha=", this.hoverOverlayAlpha, ", pressedOverlayColor=");
        sbM.append(strM3003toStringimpl2);
        sbM.append(", pressedOverlayAlpha=");
        sbM.append(this.pressedOverlayAlpha);
        sbM.append(", focusOutlineColor=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl3, ", focusOutlineStrokeWidth=", strM4516toStringimpl, ", focusOutlinePadding=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl2, ", surfaceCornerRadius=", strM4516toStringimpl3, ", focusOutlineCornerRadius=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl4, ", hoverPadding=", strM4516toStringimpl5, ", pressedPadding=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl6, ")");
    }

    public InteractionsConfig(long j, float f, long j2, float f2, long j3, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.hoverOverlayColor = j;
        this.hoverOverlayAlpha = f;
        this.pressedOverlayColor = j2;
        this.pressedOverlayAlpha = f2;
        this.focusOutlineColor = j3;
        this.focusOutlineStrokeWidth = f3;
        this.focusOutlinePadding = f4;
        this.surfaceCornerRadius = f5;
        this.focusOutlineCornerRadius = f6;
        this.hoverPadding = f7;
        this.pressedPadding = f8;
    }
}
