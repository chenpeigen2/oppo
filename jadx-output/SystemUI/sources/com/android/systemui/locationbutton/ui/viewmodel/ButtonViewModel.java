package com.android.systemui.locationbutton.ui.viewmodel;

import android.content.res.Configuration;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ButtonViewModel {
    public final long backgroundColor;
    private final Configuration configuration;
    private final Dp cornerRadius;
    public final float height;
    public final long iconTint;
    public final float paddingBottom;
    public final float paddingLeft;
    public final float paddingRight;
    public final float paddingTop;
    private final Dp pressedCornerRadius;
    public final long strokeColor;
    public final float strokeWidth;
    public final long textColor;
    private final Integer textResId;
    public final int validationFlags;
    public final float width;

    public ButtonViewModel(float f, float f2, float f3, float f4, float f5, float f6, long j, long j2, float f7, Dp dp, Dp dp2, long j3, Integer num, long j4, Configuration configuration, int i) {
        this.width = f;
        this.height = f2;
        this.paddingLeft = f3;
        this.paddingTop = f4;
        this.paddingRight = f5;
        this.paddingBottom = f6;
        this.backgroundColor = j;
        this.strokeColor = j2;
        this.strokeWidth = f7;
        this.cornerRadius = dp;
        this.pressedCornerRadius = dp2;
        this.iconTint = j3;
        this.textResId = num;
        this.textColor = j4;
        this.configuration = configuration;
        this.validationFlags = i;
    }

    /* renamed from: component10-lTKBWiU, reason: not valid java name */
    public final Dp m6064component10lTKBWiU() {
        return this.cornerRadius;
    }

    /* renamed from: component11-lTKBWiU, reason: not valid java name */
    public final Dp m6065component11lTKBWiU() {
        return this.pressedCornerRadius;
    }

    public final Integer component13() {
        return this.textResId;
    }

    public final Configuration component15() {
        return this.configuration;
    }

    /* renamed from: copy-Whfn3yg, reason: not valid java name */
    public final ButtonViewModel m6066copyWhfn3yg(float f, float f2, float f3, float f4, float f5, float f6, long j, long j2, float f7, Dp dp, Dp dp2, long j3, Integer num, long j4, Configuration configuration, int i) {
        return new ButtonViewModel(f, f2, f3, f4, f5, f6, j, j2, f7, dp, dp2, j3, num, j4, configuration, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonViewModel)) {
            return false;
        }
        ButtonViewModel buttonViewModel = (ButtonViewModel) obj;
        if (!Dp.m4515equalsimpl0(this.width, buttonViewModel.width) || !Dp.m4515equalsimpl0(this.height, buttonViewModel.height) || !Dp.m4515equalsimpl0(this.paddingLeft, buttonViewModel.paddingLeft) || !Dp.m4515equalsimpl0(this.paddingTop, buttonViewModel.paddingTop) || !Dp.m4515equalsimpl0(this.paddingRight, buttonViewModel.paddingRight) || !Dp.m4515equalsimpl0(this.paddingBottom, buttonViewModel.paddingBottom)) {
            return false;
        }
        long j = buttonViewModel.backgroundColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.backgroundColor, j) && ULong.m10838equalsimpl0(this.strokeColor, buttonViewModel.strokeColor) && Dp.m4515equalsimpl0(this.strokeWidth, buttonViewModel.strokeWidth) && Intrinsics.areEqual(this.cornerRadius, buttonViewModel.cornerRadius) && Intrinsics.areEqual(this.pressedCornerRadius, buttonViewModel.pressedCornerRadius) && ULong.m10838equalsimpl0(this.iconTint, buttonViewModel.iconTint) && Intrinsics.areEqual(this.textResId, buttonViewModel.textResId) && ULong.m10838equalsimpl0(this.textColor, buttonViewModel.textColor) && Intrinsics.areEqual(this.configuration, buttonViewModel.configuration) && this.validationFlags == buttonViewModel.validationFlags;
    }

    /* renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m6067getBackgroundColor0d7_KjU() {
        return this.backgroundColor;
    }

    public final Configuration getConfiguration() {
        return this.configuration;
    }

    /* renamed from: getCornerRadius-lTKBWiU, reason: not valid java name */
    public final Dp m6068getCornerRadiuslTKBWiU() {
        return this.cornerRadius;
    }

    /* renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public final float m6069getHeightD9Ej5fM() {
        return this.height;
    }

    /* renamed from: getIconTint-0d7_KjU, reason: not valid java name */
    public final long m6070getIconTint0d7_KjU() {
        return this.iconTint;
    }

    /* renamed from: getPaddingBottom-D9Ej5fM, reason: not valid java name */
    public final float m6071getPaddingBottomD9Ej5fM() {
        return this.paddingBottom;
    }

    /* renamed from: getPaddingLeft-D9Ej5fM, reason: not valid java name */
    public final float m6072getPaddingLeftD9Ej5fM() {
        return this.paddingLeft;
    }

    /* renamed from: getPaddingRight-D9Ej5fM, reason: not valid java name */
    public final float m6073getPaddingRightD9Ej5fM() {
        return this.paddingRight;
    }

    /* renamed from: getPaddingTop-D9Ej5fM, reason: not valid java name */
    public final float m6074getPaddingTopD9Ej5fM() {
        return this.paddingTop;
    }

    /* renamed from: getPressedCornerRadius-lTKBWiU, reason: not valid java name */
    public final Dp m6075getPressedCornerRadiuslTKBWiU() {
        return this.pressedCornerRadius;
    }

    /* renamed from: getStrokeColor-0d7_KjU, reason: not valid java name */
    public final long m6076getStrokeColor0d7_KjU() {
        return this.strokeColor;
    }

    /* renamed from: getStrokeWidth-D9Ej5fM, reason: not valid java name */
    public final float m6077getStrokeWidthD9Ej5fM() {
        return this.strokeWidth;
    }

    /* renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    public final long m6078getTextColor0d7_KjU() {
        return this.textColor;
    }

    public final Integer getTextResId() {
        return this.textResId;
    }

    public final int getValidationFlags() {
        return this.validationFlags;
    }

    /* renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m6079getWidthD9Ej5fM() {
        return this.width;
    }

    public final int hashCode() {
        Dp.Companion companion = Dp.Companion;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.paddingBottom, ChangeSize$$ExternalSyntheticOutline0.m(this.paddingRight, ChangeSize$$ExternalSyntheticOutline0.m(this.paddingTop, ChangeSize$$ExternalSyntheticOutline0.m(this.paddingLeft, ChangeSize$$ExternalSyntheticOutline0.m(this.height, Float.hashCode(this.width) * 31, 31), 31), 31), 31), 31);
        Color.Companion companion2 = Color.Companion;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m(this.strokeWidth, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(iM, 31, this.backgroundColor), 31, this.strokeColor), 31);
        Dp dp = this.cornerRadius;
        int iHashCode = (iM2 + (dp == null ? 0 : Float.hashCode(dp.value))) * 31;
        Dp dp2 = this.pressedCornerRadius;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (dp2 == null ? 0 : Float.hashCode(dp2.value))) * 31, 31, this.iconTint);
        Integer num = this.textResId;
        return Integer.hashCode(this.validationFlags) + ((this.configuration.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((iM3 + (num != null ? num.hashCode() : 0)) * 31, 31, this.textColor)) * 31);
    }

    public String toString() {
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.width);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.height);
        String strM4516toStringimpl3 = Dp.m4516toStringimpl(this.paddingLeft);
        String strM4516toStringimpl4 = Dp.m4516toStringimpl(this.paddingTop);
        String strM4516toStringimpl5 = Dp.m4516toStringimpl(this.paddingRight);
        String strM4516toStringimpl6 = Dp.m4516toStringimpl(this.paddingBottom);
        String strM3003toStringimpl = Color.m3003toStringimpl(this.backgroundColor);
        String strM3003toStringimpl2 = Color.m3003toStringimpl(this.strokeColor);
        String strM4516toStringimpl7 = Dp.m4516toStringimpl(this.strokeWidth);
        Dp dp = this.cornerRadius;
        Dp dp2 = this.pressedCornerRadius;
        String strM3003toStringimpl3 = Color.m3003toStringimpl(this.iconTint);
        Integer num = this.textResId;
        String strM3003toStringimpl4 = Color.m3003toStringimpl(this.textColor);
        Configuration configuration = this.configuration;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ButtonViewModel(width=", strM4516toStringimpl, ", height=", strM4516toStringimpl2, ", paddingLeft=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl3, ", paddingTop=", strM4516toStringimpl4, ", paddingRight=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl5, ", paddingBottom=", strM4516toStringimpl6, ", backgroundColor=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl, ", strokeColor=", strM3003toStringimpl2, ", strokeWidth=");
        sbM.append(strM4516toStringimpl7);
        sbM.append(", cornerRadius=");
        sbM.append(dp);
        sbM.append(", pressedCornerRadius=");
        sbM.append(dp2);
        sbM.append(", iconTint=");
        sbM.append(strM3003toStringimpl3);
        sbM.append(", textResId=");
        sbM.append(num);
        sbM.append(", textColor=");
        sbM.append(strM3003toStringimpl4);
        sbM.append(", configuration=");
        sbM.append(configuration);
        sbM.append(", validationFlags=");
        sbM.append(this.validationFlags);
        sbM.append(")");
        return sbM.toString();
    }
}
