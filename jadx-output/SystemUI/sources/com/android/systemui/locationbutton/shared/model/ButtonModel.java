package com.android.systemui.locationbutton.shared.model;

import android.content.res.Configuration;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ButtonModel {
    public final long backgroundColor;
    private final Configuration configuration;
    private final Float cornerRadius;
    public final float density;
    public final int height;
    public final long iconTint;
    public final int paddingBottom;
    public final int paddingLeft;
    public final int paddingRight;
    public final int paddingTop;
    private final Float pressedCornerRadius;
    public final long strokeColor;
    public final int strokeWidth;
    public final long textColor;
    private final Integer textResId;
    public final int textType;
    public final int validationFlags;
    public final int width;

    public ButtonModel(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, int i7, Float f, Float f2, long j3, Integer num, long j4, Configuration configuration, float f3, int i8, int i9) {
        this.width = i;
        this.height = i2;
        this.paddingLeft = i3;
        this.paddingTop = i4;
        this.paddingRight = i5;
        this.paddingBottom = i6;
        this.backgroundColor = j;
        this.strokeColor = j2;
        this.strokeWidth = i7;
        this.cornerRadius = f;
        this.pressedCornerRadius = f2;
        this.iconTint = j3;
        this.textResId = num;
        this.textColor = j4;
        this.configuration = configuration;
        this.density = f3;
        this.textType = i8;
        this.validationFlags = i9;
    }

    /* renamed from: copy-SY0volc$default, reason: not valid java name */
    public static /* synthetic */ ButtonModel m6057copySY0volc$default(ButtonModel buttonModel, int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, int i7, Float f, Float f2, long j3, Integer num, long j4, Configuration configuration, float f3, int i8, int i9, int i10) {
        int i11;
        int i12;
        int i13 = (i10 & 1) != 0 ? buttonModel.width : i;
        int i14 = (i10 & 2) != 0 ? buttonModel.height : i2;
        int i15 = (i10 & 4) != 0 ? buttonModel.paddingLeft : i3;
        int i16 = (i10 & 8) != 0 ? buttonModel.paddingTop : i4;
        int i17 = (i10 & 16) != 0 ? buttonModel.paddingRight : i5;
        int i18 = (i10 & 32) != 0 ? buttonModel.paddingBottom : i6;
        long j5 = (i10 & 64) != 0 ? buttonModel.backgroundColor : j;
        long j6 = (i10 & 128) != 0 ? buttonModel.strokeColor : j2;
        int i19 = (i10 & 256) != 0 ? buttonModel.strokeWidth : i7;
        Float f4 = (i10 & 512) != 0 ? buttonModel.cornerRadius : f;
        Float f5 = (i10 & 1024) != 0 ? buttonModel.pressedCornerRadius : f2;
        int i20 = i13;
        int i21 = i14;
        long j7 = (i10 & 2048) != 0 ? buttonModel.iconTint : j3;
        Integer num2 = (i10 & 4096) != 0 ? buttonModel.textResId : num;
        long j8 = j7;
        long j9 = (i10 & 8192) != 0 ? buttonModel.textColor : j4;
        Configuration configuration2 = (i10 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? buttonModel.configuration : configuration;
        float f6 = (32768 & i10) != 0 ? buttonModel.density : f3;
        int i22 = (i10 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? buttonModel.textType : i8;
        if ((i10 & 131072) != 0) {
            i12 = i22;
            i11 = buttonModel.validationFlags;
        } else {
            i11 = i9;
            i12 = i22;
        }
        return buttonModel.m6058copySY0volc(i20, i21, i15, i16, i17, i18, j5, j6, i19, f4, f5, j8, num2, j9, configuration2, f6, i12, i11);
    }

    public final Float component10() {
        return this.cornerRadius;
    }

    public final Float component11() {
        return this.pressedCornerRadius;
    }

    public final Integer component13() {
        return this.textResId;
    }

    public final Configuration component15() {
        return this.configuration;
    }

    /* renamed from: copy-SY0volc, reason: not valid java name */
    public final ButtonModel m6058copySY0volc(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, int i7, Float f, Float f2, long j3, Integer num, long j4, Configuration configuration, float f3, int i8, int i9) {
        return new ButtonModel(i, i2, i3, i4, i5, i6, j, j2, i7, f, f2, j3, num, j4, configuration, f3, i8, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonModel)) {
            return false;
        }
        ButtonModel buttonModel = (ButtonModel) obj;
        if (this.width != buttonModel.width || this.height != buttonModel.height || this.paddingLeft != buttonModel.paddingLeft || this.paddingTop != buttonModel.paddingTop || this.paddingRight != buttonModel.paddingRight || this.paddingBottom != buttonModel.paddingBottom) {
            return false;
        }
        long j = buttonModel.backgroundColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.backgroundColor, j) && ULong.m10838equalsimpl0(this.strokeColor, buttonModel.strokeColor) && this.strokeWidth == buttonModel.strokeWidth && Intrinsics.areEqual((Object) this.cornerRadius, (Object) buttonModel.cornerRadius) && Intrinsics.areEqual((Object) this.pressedCornerRadius, (Object) buttonModel.pressedCornerRadius) && ULong.m10838equalsimpl0(this.iconTint, buttonModel.iconTint) && Intrinsics.areEqual(this.textResId, buttonModel.textResId) && ULong.m10838equalsimpl0(this.textColor, buttonModel.textColor) && Intrinsics.areEqual(this.configuration, buttonModel.configuration) && Float.compare(this.density, buttonModel.density) == 0 && this.textType == buttonModel.textType && this.validationFlags == buttonModel.validationFlags;
    }

    /* renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m6059getBackgroundColor0d7_KjU() {
        return this.backgroundColor;
    }

    public final Configuration getConfiguration() {
        return this.configuration;
    }

    public final Float getCornerRadius() {
        return this.cornerRadius;
    }

    public final float getDensity() {
        return this.density;
    }

    public final int getHeight() {
        return this.height;
    }

    /* renamed from: getIconTint-0d7_KjU, reason: not valid java name */
    public final long m6060getIconTint0d7_KjU() {
        return this.iconTint;
    }

    public final int getPaddingBottom() {
        return this.paddingBottom;
    }

    public final int getPaddingLeft() {
        return this.paddingLeft;
    }

    public final int getPaddingRight() {
        return this.paddingRight;
    }

    public final int getPaddingTop() {
        return this.paddingTop;
    }

    public final Float getPressedCornerRadius() {
        return this.pressedCornerRadius;
    }

    /* renamed from: getStrokeColor-0d7_KjU, reason: not valid java name */
    public final long m6061getStrokeColor0d7_KjU() {
        return this.strokeColor;
    }

    public final int getStrokeWidth() {
        return this.strokeWidth;
    }

    /* renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    public final long m6062getTextColor0d7_KjU() {
        return this.textColor;
    }

    public final Integer getTextResId() {
        return this.textResId;
    }

    public final int getTextType() {
        return this.textType;
    }

    public final int getValidationFlags() {
        return this.validationFlags;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.paddingBottom, MonoSpline$$ExternalSyntheticOutline0.m(this.paddingRight, MonoSpline$$ExternalSyntheticOutline0.m(this.paddingTop, MonoSpline$$ExternalSyntheticOutline0.m(this.paddingLeft, MonoSpline$$ExternalSyntheticOutline0.m(this.height, Integer.hashCode(this.width) * 31, 31), 31), 31), 31), 31);
        Color.Companion companion = Color.Companion;
        int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.strokeWidth, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(iM, 31, this.backgroundColor), 31, this.strokeColor), 31);
        Float f = this.cornerRadius;
        int iHashCode = (iM2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.pressedCornerRadius;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31, 31, this.iconTint);
        Integer num = this.textResId;
        return Integer.hashCode(this.validationFlags) + MonoSpline$$ExternalSyntheticOutline0.m(this.textType, ChangeSize$$ExternalSyntheticOutline0.m(this.density, (this.configuration.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((iM3 + (num != null ? num.hashCode() : 0)) * 31, 31, this.textColor)) * 31, 31), 31);
    }

    public String toString() {
        String strM3003toStringimpl = Color.m3003toStringimpl(this.backgroundColor);
        String strM3003toStringimpl2 = Color.m3003toStringimpl(this.strokeColor);
        Float f = this.cornerRadius;
        Float f2 = this.pressedCornerRadius;
        String strM3003toStringimpl3 = Color.m3003toStringimpl(this.iconTint);
        Integer num = this.textResId;
        String strM3003toStringimpl4 = Color.m3003toStringimpl(this.textColor);
        Configuration configuration = this.configuration;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("ButtonModel(width=", this.width, this.height, ", height=", ", paddingLeft=");
        RectList$$ExternalSyntheticOutline0.m(this.paddingLeft, this.paddingTop, ", paddingTop=", ", paddingRight=", sbM);
        RectList$$ExternalSyntheticOutline0.m(this.paddingRight, this.paddingBottom, ", paddingBottom=", ", backgroundColor=", sbM);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl, ", strokeColor=", strM3003toStringimpl2, ", strokeWidth=");
        sbM.append(this.strokeWidth);
        sbM.append(", cornerRadius=");
        sbM.append(f);
        sbM.append(", pressedCornerRadius=");
        sbM.append(f2);
        sbM.append(", iconTint=");
        sbM.append(strM3003toStringimpl3);
        sbM.append(", textResId=");
        sbM.append(num);
        sbM.append(", textColor=");
        sbM.append(strM3003toStringimpl4);
        sbM.append(", configuration=");
        sbM.append(configuration);
        sbM.append(", density=");
        sbM.append(this.density);
        sbM.append(", textType=");
        return TimerSpan$$ExternalSyntheticOutline0.m(this.textType, this.validationFlags, ", validationFlags=", ")", sbM);
    }
}
