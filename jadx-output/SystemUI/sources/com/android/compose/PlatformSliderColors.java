package com.android.compose;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PlatformSliderColors {
    public final long disabledIconColor;
    public final long disabledIndicatorColor;
    public final long disabledLabelColor;
    public final long disabledTrackColor;
    public final long iconColor;
    public final long indicatorColor;
    public final long labelColorOnIndicator;
    public final long labelColorOnTrack;
    public final long trackColor;

    public PlatformSliderColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        this.trackColor = j;
        this.indicatorColor = j2;
        this.iconColor = j3;
        this.labelColorOnIndicator = j4;
        this.labelColorOnTrack = j5;
        this.disabledTrackColor = j6;
        this.disabledIndicatorColor = j7;
        this.disabledIconColor = j8;
        this.disabledLabelColor = j9;
    }

    /* renamed from: copy-5r9EGqc, reason: not valid java name */
    public final PlatformSliderColors m4834copy5r9EGqc(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        return new PlatformSliderColors(j, j2, j3, j4, j5, j6, j7, j8, j9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlatformSliderColors)) {
            return false;
        }
        PlatformSliderColors platformSliderColors = (PlatformSliderColors) obj;
        long j = platformSliderColors.trackColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.trackColor, j) && ULong.m10838equalsimpl0(this.indicatorColor, platformSliderColors.indicatorColor) && ULong.m10838equalsimpl0(this.iconColor, platformSliderColors.iconColor) && ULong.m10838equalsimpl0(this.labelColorOnIndicator, platformSliderColors.labelColorOnIndicator) && ULong.m10838equalsimpl0(this.labelColorOnTrack, platformSliderColors.labelColorOnTrack) && ULong.m10838equalsimpl0(this.disabledTrackColor, platformSliderColors.disabledTrackColor) && ULong.m10838equalsimpl0(this.disabledIndicatorColor, platformSliderColors.disabledIndicatorColor) && ULong.m10838equalsimpl0(this.disabledIconColor, platformSliderColors.disabledIconColor) && ULong.m10838equalsimpl0(this.disabledLabelColor, platformSliderColors.disabledLabelColor);
    }

    /* renamed from: getDisabledIconColor-0d7_KjU, reason: not valid java name */
    public final long m4835getDisabledIconColor0d7_KjU() {
        return this.disabledIconColor;
    }

    /* renamed from: getDisabledIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m4836getDisabledIndicatorColor0d7_KjU() {
        return this.disabledIndicatorColor;
    }

    /* renamed from: getDisabledLabelColor-0d7_KjU, reason: not valid java name */
    public final long m4837getDisabledLabelColor0d7_KjU() {
        return this.disabledLabelColor;
    }

    /* renamed from: getDisabledTrackColor-0d7_KjU, reason: not valid java name */
    public final long m4838getDisabledTrackColor0d7_KjU() {
        return this.disabledTrackColor;
    }

    /* renamed from: getIconColor-0d7_KjU, reason: not valid java name */
    public final long m4839getIconColor0d7_KjU() {
        return this.iconColor;
    }

    /* renamed from: getIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m4840getIndicatorColor0d7_KjU() {
        return this.indicatorColor;
    }

    /* renamed from: getLabelColorOnIndicator-0d7_KjU, reason: not valid java name */
    public final long m4841getLabelColorOnIndicator0d7_KjU() {
        return this.labelColorOnIndicator;
    }

    /* renamed from: getLabelColorOnTrack-0d7_KjU, reason: not valid java name */
    public final long m4842getLabelColorOnTrack0d7_KjU() {
        return this.labelColorOnTrack;
    }

    /* renamed from: getTrackColor-0d7_KjU, reason: not valid java name */
    public final long m4843getTrackColor0d7_KjU() {
        return this.trackColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.disabledLabelColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.trackColor) * 31, 31, this.indicatorColor), 31, this.iconColor), 31, this.labelColorOnIndicator), 31, this.labelColorOnTrack), 31, this.disabledTrackColor), 31, this.disabledIndicatorColor), 31, this.disabledIconColor);
    }

    public String toString() {
        String strM3003toStringimpl = Color.m3003toStringimpl(this.trackColor);
        String strM3003toStringimpl2 = Color.m3003toStringimpl(this.indicatorColor);
        String strM3003toStringimpl3 = Color.m3003toStringimpl(this.iconColor);
        String strM3003toStringimpl4 = Color.m3003toStringimpl(this.labelColorOnIndicator);
        String strM3003toStringimpl5 = Color.m3003toStringimpl(this.labelColorOnTrack);
        String strM3003toStringimpl6 = Color.m3003toStringimpl(this.disabledTrackColor);
        String strM3003toStringimpl7 = Color.m3003toStringimpl(this.disabledIndicatorColor);
        String strM3003toStringimpl8 = Color.m3003toStringimpl(this.disabledIconColor);
        String strM3003toStringimpl9 = Color.m3003toStringimpl(this.disabledLabelColor);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("PlatformSliderColors(trackColor=", strM3003toStringimpl, ", indicatorColor=", strM3003toStringimpl2, ", iconColor=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl3, ", labelColorOnIndicator=", strM3003toStringimpl4, ", labelColorOnTrack=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl5, ", disabledTrackColor=", strM3003toStringimpl6, ", disabledIndicatorColor=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl7, ", disabledIconColor=", strM3003toStringimpl8, ", disabledLabelColor=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl9, ")");
    }
}
