package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelRadioButtonBarColors {
    public final long iconColor;
    public final long indicatorBackgroundColor;
    public final long indicatorColor;
    public final long labelColor;
    public final long selectedIconColor;
    public final long selectedLabelColor;

    public VolumePanelRadioButtonBarColors(long j, long j2, long j3, long j4, long j5, long j6) {
        this.indicatorColor = j;
        this.indicatorBackgroundColor = j2;
        this.iconColor = j3;
        this.selectedIconColor = j4;
        this.labelColor = j5;
        this.selectedLabelColor = j6;
    }

    /* renamed from: copy-tNS2XkQ, reason: not valid java name */
    public final VolumePanelRadioButtonBarColors m6934copytNS2XkQ(long j, long j2, long j3, long j4, long j5, long j6) {
        return new VolumePanelRadioButtonBarColors(j, j2, j3, j4, j5, j6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumePanelRadioButtonBarColors)) {
            return false;
        }
        VolumePanelRadioButtonBarColors volumePanelRadioButtonBarColors = (VolumePanelRadioButtonBarColors) obj;
        long j = volumePanelRadioButtonBarColors.indicatorColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.indicatorColor, j) && ULong.m10838equalsimpl0(this.indicatorBackgroundColor, volumePanelRadioButtonBarColors.indicatorBackgroundColor) && ULong.m10838equalsimpl0(this.iconColor, volumePanelRadioButtonBarColors.iconColor) && ULong.m10838equalsimpl0(this.selectedIconColor, volumePanelRadioButtonBarColors.selectedIconColor) && ULong.m10838equalsimpl0(this.labelColor, volumePanelRadioButtonBarColors.labelColor) && ULong.m10838equalsimpl0(this.selectedLabelColor, volumePanelRadioButtonBarColors.selectedLabelColor);
    }

    /* renamed from: getIconColor-0d7_KjU, reason: not valid java name */
    public final long m6935getIconColor0d7_KjU() {
        return this.iconColor;
    }

    /* renamed from: getIndicatorBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m6936getIndicatorBackgroundColor0d7_KjU() {
        return this.indicatorBackgroundColor;
    }

    /* renamed from: getIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m6937getIndicatorColor0d7_KjU() {
        return this.indicatorColor;
    }

    /* renamed from: getLabelColor-0d7_KjU, reason: not valid java name */
    public final long m6938getLabelColor0d7_KjU() {
        return this.labelColor;
    }

    /* renamed from: getSelectedIconColor-0d7_KjU, reason: not valid java name */
    public final long m6939getSelectedIconColor0d7_KjU() {
        return this.selectedIconColor;
    }

    /* renamed from: getSelectedLabelColor-0d7_KjU, reason: not valid java name */
    public final long m6940getSelectedLabelColor0d7_KjU() {
        return this.selectedLabelColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.selectedLabelColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.indicatorColor) * 31, 31, this.indicatorBackgroundColor), 31, this.iconColor), 31, this.selectedIconColor), 31, this.labelColor);
    }

    public String toString() {
        String strM3003toStringimpl = Color.m3003toStringimpl(this.indicatorColor);
        String strM3003toStringimpl2 = Color.m3003toStringimpl(this.indicatorBackgroundColor);
        String strM3003toStringimpl3 = Color.m3003toStringimpl(this.iconColor);
        String strM3003toStringimpl4 = Color.m3003toStringimpl(this.selectedIconColor);
        String strM3003toStringimpl5 = Color.m3003toStringimpl(this.labelColor);
        String strM3003toStringimpl6 = Color.m3003toStringimpl(this.selectedLabelColor);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("VolumePanelRadioButtonBarColors(indicatorColor=", strM3003toStringimpl, ", indicatorBackgroundColor=", strM3003toStringimpl2, ", iconColor=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl3, ", selectedIconColor=", strM3003toStringimpl4, ", labelColor=");
        return FontRequest$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl5, ", selectedLabelColor=", strM3003toStringimpl6, ")");
    }
}
