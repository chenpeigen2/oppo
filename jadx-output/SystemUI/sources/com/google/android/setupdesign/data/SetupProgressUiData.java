package com.google.android.setupdesign.data;

import android.graphics.Bitmap;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.google.android.setupcompat.restore.restoreprogress.ProgressUiType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SetupProgressUiData {
    private final String bottomSheetButtonText;
    private final String bottomSheetCardDescription;
    public final boolean bottomSheetCardHighlighted;
    private final Bitmap bottomSheetCardIcon;
    public final boolean bottomSheetCardShowIndicator;
    private final String bottomSheetCardTitle;
    public final boolean bottomSheetCardVisible;
    private final String bottomSheetDescription;
    private final Bitmap bottomSheetIcon;
    public final boolean bottomSheetProgressBarVisible;
    private final String bottomSheetTitle;
    private final Bitmap progressIcon;
    public final boolean progressIndeterminate;
    private final ProgressUiType progressUiType;
    public final int progressValue;
    private final String toolTipButtonText;
    private final String toolTipDescription;
    private final String toolTipTitle;
    public final boolean toolTipVisible;

    public SetupProgressUiData(ProgressUiType progressUiType, boolean z, int i, Bitmap bitmap, Bitmap bitmap2, String str, String str2, String str3, boolean z2, boolean z3, boolean z4, boolean z5, Bitmap bitmap3, String str4, String str5, boolean z6, String str6, String str7, String str8) {
        this.progressUiType = progressUiType;
        this.progressIndeterminate = z;
        this.progressValue = i;
        this.progressIcon = bitmap;
        this.bottomSheetIcon = bitmap2;
        this.bottomSheetTitle = str;
        this.bottomSheetDescription = str2;
        this.bottomSheetButtonText = str3;
        this.bottomSheetProgressBarVisible = z2;
        this.bottomSheetCardVisible = z3;
        this.bottomSheetCardHighlighted = z4;
        this.bottomSheetCardShowIndicator = z5;
        this.bottomSheetCardIcon = bitmap3;
        this.bottomSheetCardTitle = str4;
        this.bottomSheetCardDescription = str5;
        this.toolTipVisible = z6;
        this.toolTipTitle = str6;
        this.toolTipDescription = str7;
        this.toolTipButtonText = str8;
    }

    public final ProgressUiType component1() {
        return this.progressUiType;
    }

    public final Bitmap component13() {
        return this.bottomSheetCardIcon;
    }

    public final String component14() {
        return this.bottomSheetCardTitle;
    }

    public final String component15() {
        return this.bottomSheetCardDescription;
    }

    public final String component17() {
        return this.toolTipTitle;
    }

    public final String component18() {
        return this.toolTipDescription;
    }

    public final String component19() {
        return this.toolTipButtonText;
    }

    public final Bitmap component4() {
        return this.progressIcon;
    }

    public final Bitmap component5() {
        return this.bottomSheetIcon;
    }

    public final String component6() {
        return this.bottomSheetTitle;
    }

    public final String component7() {
        return this.bottomSheetDescription;
    }

    public final String component8() {
        return this.bottomSheetButtonText;
    }

    public final SetupProgressUiData copy(ProgressUiType progressUiType, boolean z, int i, Bitmap bitmap, Bitmap bitmap2, String str, String str2, String str3, boolean z2, boolean z3, boolean z4, boolean z5, Bitmap bitmap3, String str4, String str5, boolean z6, String str6, String str7, String str8) {
        return new SetupProgressUiData(progressUiType, z, i, bitmap, bitmap2, str, str2, str3, z2, z3, z4, z5, bitmap3, str4, str5, z6, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetupProgressUiData)) {
            return false;
        }
        SetupProgressUiData setupProgressUiData = (SetupProgressUiData) obj;
        return this.progressUiType == setupProgressUiData.progressUiType && this.progressIndeterminate == setupProgressUiData.progressIndeterminate && this.progressValue == setupProgressUiData.progressValue && Intrinsics.areEqual(this.progressIcon, setupProgressUiData.progressIcon) && Intrinsics.areEqual(this.bottomSheetIcon, setupProgressUiData.bottomSheetIcon) && Intrinsics.areEqual(this.bottomSheetTitle, setupProgressUiData.bottomSheetTitle) && Intrinsics.areEqual(this.bottomSheetDescription, setupProgressUiData.bottomSheetDescription) && Intrinsics.areEqual(this.bottomSheetButtonText, setupProgressUiData.bottomSheetButtonText) && this.bottomSheetProgressBarVisible == setupProgressUiData.bottomSheetProgressBarVisible && this.bottomSheetCardVisible == setupProgressUiData.bottomSheetCardVisible && this.bottomSheetCardHighlighted == setupProgressUiData.bottomSheetCardHighlighted && this.bottomSheetCardShowIndicator == setupProgressUiData.bottomSheetCardShowIndicator && Intrinsics.areEqual(this.bottomSheetCardIcon, setupProgressUiData.bottomSheetCardIcon) && Intrinsics.areEqual(this.bottomSheetCardTitle, setupProgressUiData.bottomSheetCardTitle) && Intrinsics.areEqual(this.bottomSheetCardDescription, setupProgressUiData.bottomSheetCardDescription) && this.toolTipVisible == setupProgressUiData.toolTipVisible && Intrinsics.areEqual(this.toolTipTitle, setupProgressUiData.toolTipTitle) && Intrinsics.areEqual(this.toolTipDescription, setupProgressUiData.toolTipDescription) && Intrinsics.areEqual(this.toolTipButtonText, setupProgressUiData.toolTipButtonText);
    }

    public final String getBottomSheetButtonText() {
        return this.bottomSheetButtonText;
    }

    public final String getBottomSheetCardDescription() {
        return this.bottomSheetCardDescription;
    }

    public final boolean getBottomSheetCardHighlighted() {
        return this.bottomSheetCardHighlighted;
    }

    public final Bitmap getBottomSheetCardIcon() {
        return this.bottomSheetCardIcon;
    }

    public final boolean getBottomSheetCardShowIndicator() {
        return this.bottomSheetCardShowIndicator;
    }

    public final String getBottomSheetCardTitle() {
        return this.bottomSheetCardTitle;
    }

    public final boolean getBottomSheetCardVisible() {
        return this.bottomSheetCardVisible;
    }

    public final String getBottomSheetDescription() {
        return this.bottomSheetDescription;
    }

    public final Bitmap getBottomSheetIcon() {
        return this.bottomSheetIcon;
    }

    public final boolean getBottomSheetProgressBarVisible() {
        return this.bottomSheetProgressBarVisible;
    }

    public final String getBottomSheetTitle() {
        return this.bottomSheetTitle;
    }

    public final Bitmap getProgressIcon() {
        return this.progressIcon;
    }

    public final boolean getProgressIndeterminate() {
        return this.progressIndeterminate;
    }

    public final ProgressUiType getProgressUiType() {
        return this.progressUiType;
    }

    public final int getProgressValue() {
        return this.progressValue;
    }

    public final String getToolTipButtonText() {
        return this.toolTipButtonText;
    }

    public final String getToolTipDescription() {
        return this.toolTipDescription;
    }

    public final String getToolTipTitle() {
        return this.toolTipTitle;
    }

    public final boolean getToolTipVisible() {
        return this.toolTipVisible;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.progressValue, ChangeSize$$ExternalSyntheticOutline0.m(this.progressUiType.hashCode() * 31, 31, this.progressIndeterminate), 31);
        Bitmap bitmap = this.progressIcon;
        int iHashCode = (iM + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.bottomSheetIcon;
        int iHashCode2 = (iHashCode + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        String str = this.bottomSheetTitle;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bottomSheetDescription;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bottomSheetButtonText;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.bottomSheetProgressBarVisible), 31, this.bottomSheetCardVisible), 31, this.bottomSheetCardHighlighted), 31, this.bottomSheetCardShowIndicator);
        Bitmap bitmap3 = this.bottomSheetCardIcon;
        int iHashCode5 = (iM2 + (bitmap3 == null ? 0 : bitmap3.hashCode())) * 31;
        String str4 = this.bottomSheetCardTitle;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bottomSheetCardDescription;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.toolTipVisible);
        String str6 = this.toolTipTitle;
        int iHashCode7 = (iM3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.toolTipDescription;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.toolTipButtonText;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        ProgressUiType progressUiType = this.progressUiType;
        Bitmap bitmap = this.progressIcon;
        Bitmap bitmap2 = this.bottomSheetIcon;
        String str = this.bottomSheetTitle;
        String str2 = this.bottomSheetDescription;
        String str3 = this.bottomSheetButtonText;
        Bitmap bitmap3 = this.bottomSheetCardIcon;
        String str4 = this.bottomSheetCardTitle;
        String str5 = this.bottomSheetCardDescription;
        String str6 = this.toolTipTitle;
        String str7 = this.toolTipDescription;
        String str8 = this.toolTipButtonText;
        StringBuilder sb = new StringBuilder("SetupProgressUiData(progressUiType=");
        sb.append(progressUiType);
        sb.append(", progressIndeterminate=");
        sb.append(this.progressIndeterminate);
        sb.append(", progressValue=");
        sb.append(this.progressValue);
        sb.append(", progressIcon=");
        sb.append(bitmap);
        sb.append(", bottomSheetIcon=");
        sb.append(bitmap2);
        sb.append(", bottomSheetTitle=");
        sb.append(str);
        sb.append(", bottomSheetDescription=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str2, ", bottomSheetButtonText=", str3, ", bottomSheetProgressBarVisible=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", bottomSheetCardVisible=", ", bottomSheetCardHighlighted=", sb, this.bottomSheetProgressBarVisible, this.bottomSheetCardVisible);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", bottomSheetCardShowIndicator=", ", bottomSheetCardIcon=", sb, this.bottomSheetCardHighlighted, this.bottomSheetCardShowIndicator);
        sb.append(bitmap3);
        sb.append(", bottomSheetCardTitle=");
        sb.append(str4);
        sb.append(", bottomSheetCardDescription=");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str5, ", toolTipVisible=", ", toolTipTitle=", sb, this.toolTipVisible);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str6, ", toolTipDescription=", str7, ", toolTipButtonText=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str8, ")");
    }
}
