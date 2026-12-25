package com.android.systemui.brightness.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpSize;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BrightnessSliderDimensions {
    public static final Companion Companion = new Companion();
    private static final BrightnessSliderDimensions Default = new BrightnessSliderDimensions(DpKt.m4523DpSizeYgX7TsA(Dp.m4514constructorimpl(28.0f), Dp.m4514constructorimpl(28.0f)), Dp.m4514constructorimpl(52.0f), Dp.m4514constructorimpl(4.0f), Dp.m4514constructorimpl(40.0f), Dp.m4514constructorimpl(6.0f), Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(10.0f), Dp.m4514constructorimpl(6.0f));
    public final float backgroundFrameHeight;
    public final float backgroundFrameWidth;
    public final float backgroundRoundedCorner;
    public final long iconSize;
    public final float thumbHeight;
    public final float thumbWidth;
    public final float trackHeight;
    public final float verticalPadding;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final BrightnessSliderDimensions getDefault() {
            return BrightnessSliderDimensions.Default;
        }
    }

    public BrightnessSliderDimensions(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.iconSize = j;
        this.thumbHeight = f;
        this.thumbWidth = f2;
        this.trackHeight = f3;
        this.verticalPadding = f4;
        this.backgroundRoundedCorner = f5;
        this.backgroundFrameWidth = f6;
        this.backgroundFrameHeight = f7;
    }

    /* renamed from: copy-tfyOrME, reason: not valid java name */
    public final BrightnessSliderDimensions m5538copytfyOrME(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        return new BrightnessSliderDimensions(j, f, f2, f3, f4, f5, f6, f7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BrightnessSliderDimensions) {
            BrightnessSliderDimensions brightnessSliderDimensions = (BrightnessSliderDimensions) obj;
            if (this.iconSize == brightnessSliderDimensions.iconSize && Dp.m4515equalsimpl0(this.thumbHeight, brightnessSliderDimensions.thumbHeight) && Dp.m4515equalsimpl0(this.thumbWidth, brightnessSliderDimensions.thumbWidth) && Dp.m4515equalsimpl0(this.trackHeight, brightnessSliderDimensions.trackHeight) && Dp.m4515equalsimpl0(this.verticalPadding, brightnessSliderDimensions.verticalPadding) && Dp.m4515equalsimpl0(this.backgroundRoundedCorner, brightnessSliderDimensions.backgroundRoundedCorner) && Dp.m4515equalsimpl0(this.backgroundFrameWidth, brightnessSliderDimensions.backgroundFrameWidth) && Dp.m4515equalsimpl0(this.backgroundFrameHeight, brightnessSliderDimensions.backgroundFrameHeight)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: getBackgroundFrameHeight-D9Ej5fM, reason: not valid java name */
    public final float m5539getBackgroundFrameHeightD9Ej5fM() {
        return this.backgroundFrameHeight;
    }

    /* renamed from: getBackgroundFrameWidth-D9Ej5fM, reason: not valid java name */
    public final float m5540getBackgroundFrameWidthD9Ej5fM() {
        return this.backgroundFrameWidth;
    }

    /* renamed from: getBackgroundRoundedCorner-D9Ej5fM, reason: not valid java name */
    public final float m5541getBackgroundRoundedCornerD9Ej5fM() {
        return this.backgroundRoundedCorner;
    }

    /* renamed from: getIconSize-MYxV2XQ, reason: not valid java name */
    public final long m5542getIconSizeMYxV2XQ() {
        return this.iconSize;
    }

    /* renamed from: getThumbHeight-D9Ej5fM, reason: not valid java name */
    public final float m5543getThumbHeightD9Ej5fM() {
        return this.thumbHeight;
    }

    /* renamed from: getThumbWidth-D9Ej5fM, reason: not valid java name */
    public final float m5544getThumbWidthD9Ej5fM() {
        return this.thumbWidth;
    }

    /* renamed from: getTrackHeight-D9Ej5fM, reason: not valid java name */
    public final float m5545getTrackHeightD9Ej5fM() {
        return this.trackHeight;
    }

    /* renamed from: getVerticalPadding-D9Ej5fM, reason: not valid java name */
    public final float m5546getVerticalPaddingD9Ej5fM() {
        return this.verticalPadding;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.iconSize) * 31;
        Dp.Companion companion = Dp.Companion;
        return Float.hashCode(this.backgroundFrameHeight) + ChangeSize$$ExternalSyntheticOutline0.m(this.backgroundFrameWidth, ChangeSize$$ExternalSyntheticOutline0.m(this.backgroundRoundedCorner, ChangeSize$$ExternalSyntheticOutline0.m(this.verticalPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.trackHeight, ChangeSize$$ExternalSyntheticOutline0.m(this.thumbWidth, ChangeSize$$ExternalSyntheticOutline0.m(this.thumbHeight, iHashCode, 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        String strM4544toStringimpl = DpSize.m4544toStringimpl(this.iconSize);
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.thumbHeight);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.thumbWidth);
        String strM4516toStringimpl3 = Dp.m4516toStringimpl(this.trackHeight);
        String strM4516toStringimpl4 = Dp.m4516toStringimpl(this.verticalPadding);
        String strM4516toStringimpl5 = Dp.m4516toStringimpl(this.backgroundRoundedCorner);
        String strM4516toStringimpl6 = Dp.m4516toStringimpl(this.backgroundFrameWidth);
        String strM4516toStringimpl7 = Dp.m4516toStringimpl(this.backgroundFrameHeight);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("BrightnessSliderDimensions(iconSize=", strM4544toStringimpl, ", thumbHeight=", strM4516toStringimpl, ", thumbWidth=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl2, ", trackHeight=", strM4516toStringimpl3, ", verticalPadding=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl4, ", backgroundRoundedCorner=", strM4516toStringimpl5, ", backgroundFrameWidth=");
        return FontRequest$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl6, ", backgroundFrameHeight=", strM4516toStringimpl7, ")");
    }
}
