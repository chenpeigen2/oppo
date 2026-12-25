package com.google.android.setupcompat.restore.restoreprogress;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RestoreProgressUiData implements Parcelable {
    public static final Parcelable.Creator<RestoreProgressUiData> CREATOR = new Creator();
    private final String bottomSheetButtonText;
    private final String bottomSheetCardDescription;
    public final boolean bottomSheetCardHighlighted;
    public final int bottomSheetCardIcon;
    public final boolean bottomSheetCardShowIndicator;
    private final String bottomSheetCardTitle;
    public final boolean bottomSheetCardVisible;
    private final String bottomSheetDescription;
    public final int bottomSheetIcon;
    public final boolean bottomSheetProgressBarVisible;
    private final String bottomSheetTitle;
    public final int progressIcon;
    public final boolean progressIndeterminate;
    private final ProgressUiType progressUiType;
    public final int progressValue;
    private final String toolTipButtonText;
    private final String toolTipDescription;
    private final String toolTipTitle;
    public final boolean toolTipVisible;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            ProgressUiType progressUiTypeValueOf = ProgressUiType.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                z2 = false;
                z = true;
            } else {
                z = false;
                z2 = false;
            }
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            boolean z8 = z2;
            int i3 = parcel.readInt();
            String string = parcel.readString();
            boolean z9 = z8;
            String string2 = parcel.readString();
            boolean z10 = true;
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = z9;
                z9 = true;
            } else {
                z3 = z9;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = true;
                z10 = z3;
            }
            if (parcel.readInt() != 0) {
                z5 = z3;
                z3 = z4;
            } else {
                z5 = z3;
            }
            if (parcel.readInt() != 0) {
                z6 = z4;
                z7 = z5;
            } else {
                z6 = z4;
                z4 = z5;
                z7 = z4;
            }
            int i4 = parcel.readInt();
            boolean z11 = z6;
            String string4 = parcel.readString();
            boolean z12 = z7;
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                z11 = z12;
            }
            return new RestoreProgressUiData(progressUiTypeValueOf, z, i, i2, i3, string, string2, string3, z9, z10, z3, z4, i4, string4, string5, z11, parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new RestoreProgressUiData[i];
        }
    }

    public RestoreProgressUiData(ProgressUiType progressUiType, boolean z, int i, int i2, int i3, String str, String str2, String str3, boolean z2, boolean z3, boolean z4, boolean z5, int i4, String str4, String str5, boolean z6, String str6, String str7, String str8) {
        this.progressUiType = progressUiType;
        this.progressIndeterminate = z;
        this.progressValue = i;
        this.progressIcon = i2;
        this.bottomSheetIcon = i3;
        this.bottomSheetTitle = str;
        this.bottomSheetDescription = str2;
        this.bottomSheetButtonText = str3;
        this.bottomSheetProgressBarVisible = z2;
        this.bottomSheetCardVisible = z3;
        this.bottomSheetCardHighlighted = z4;
        this.bottomSheetCardShowIndicator = z5;
        this.bottomSheetCardIcon = i4;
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

    public final String component6() {
        return this.bottomSheetTitle;
    }

    public final String component7() {
        return this.bottomSheetDescription;
    }

    public final String component8() {
        return this.bottomSheetButtonText;
    }

    public final RestoreProgressUiData copy(ProgressUiType progressUiType, boolean z, int i, int i2, int i3, String str, String str2, String str3, boolean z2, boolean z3, boolean z4, boolean z5, int i4, String str4, String str5, boolean z6, String str6, String str7, String str8) {
        return new RestoreProgressUiData(progressUiType, z, i, i2, i3, str, str2, str3, z2, z3, z4, z5, i4, str4, str5, z6, str6, str7, str8);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestoreProgressUiData)) {
            return false;
        }
        RestoreProgressUiData restoreProgressUiData = (RestoreProgressUiData) obj;
        return this.progressUiType == restoreProgressUiData.progressUiType && this.progressIndeterminate == restoreProgressUiData.progressIndeterminate && this.progressValue == restoreProgressUiData.progressValue && this.progressIcon == restoreProgressUiData.progressIcon && this.bottomSheetIcon == restoreProgressUiData.bottomSheetIcon && Intrinsics.areEqual(this.bottomSheetTitle, restoreProgressUiData.bottomSheetTitle) && Intrinsics.areEqual(this.bottomSheetDescription, restoreProgressUiData.bottomSheetDescription) && Intrinsics.areEqual(this.bottomSheetButtonText, restoreProgressUiData.bottomSheetButtonText) && this.bottomSheetProgressBarVisible == restoreProgressUiData.bottomSheetProgressBarVisible && this.bottomSheetCardVisible == restoreProgressUiData.bottomSheetCardVisible && this.bottomSheetCardHighlighted == restoreProgressUiData.bottomSheetCardHighlighted && this.bottomSheetCardShowIndicator == restoreProgressUiData.bottomSheetCardShowIndicator && this.bottomSheetCardIcon == restoreProgressUiData.bottomSheetCardIcon && Intrinsics.areEqual(this.bottomSheetCardTitle, restoreProgressUiData.bottomSheetCardTitle) && Intrinsics.areEqual(this.bottomSheetCardDescription, restoreProgressUiData.bottomSheetCardDescription) && this.toolTipVisible == restoreProgressUiData.toolTipVisible && Intrinsics.areEqual(this.toolTipTitle, restoreProgressUiData.toolTipTitle) && Intrinsics.areEqual(this.toolTipDescription, restoreProgressUiData.toolTipDescription) && Intrinsics.areEqual(this.toolTipButtonText, restoreProgressUiData.toolTipButtonText);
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

    public final int getBottomSheetCardIcon() {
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

    public final int getBottomSheetIcon() {
        return this.bottomSheetIcon;
    }

    public final boolean getBottomSheetProgressBarVisible() {
        return this.bottomSheetProgressBarVisible;
    }

    public final String getBottomSheetTitle() {
        return this.bottomSheetTitle;
    }

    public final int getProgressIcon() {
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
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.bottomSheetIcon, MonoSpline$$ExternalSyntheticOutline0.m(this.progressIcon, MonoSpline$$ExternalSyntheticOutline0.m(this.progressValue, ChangeSize$$ExternalSyntheticOutline0.m(this.progressUiType.hashCode() * 31, 31, this.progressIndeterminate), 31), 31), 31);
        String str = this.bottomSheetTitle;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bottomSheetDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bottomSheetButtonText;
        int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.bottomSheetCardIcon, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.bottomSheetProgressBarVisible), 31, this.bottomSheetCardVisible), 31, this.bottomSheetCardHighlighted), 31, this.bottomSheetCardShowIndicator), 31);
        String str4 = this.bottomSheetCardTitle;
        int iHashCode3 = (iM2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bottomSheetCardDescription;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.toolTipVisible);
        String str6 = this.toolTipTitle;
        int iHashCode4 = (iM3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.toolTipDescription;
        int iHashCode5 = (iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.toolTipButtonText;
        return iHashCode5 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        ProgressUiType progressUiType = this.progressUiType;
        boolean z = this.progressIndeterminate;
        int i = this.progressValue;
        int i2 = this.progressIcon;
        int i3 = this.bottomSheetIcon;
        String str = this.bottomSheetTitle;
        String str2 = this.bottomSheetDescription;
        String str3 = this.bottomSheetButtonText;
        boolean z2 = this.bottomSheetProgressBarVisible;
        boolean z3 = this.bottomSheetCardVisible;
        boolean z4 = this.bottomSheetCardHighlighted;
        boolean z5 = this.bottomSheetCardShowIndicator;
        int i4 = this.bottomSheetCardIcon;
        String str4 = this.bottomSheetCardTitle;
        String str5 = this.bottomSheetCardDescription;
        boolean z6 = this.toolTipVisible;
        String str6 = this.toolTipTitle;
        String str7 = this.toolTipDescription;
        String str8 = this.toolTipButtonText;
        StringBuilder sb = new StringBuilder("RestoreProgressUiData(progressUiType=");
        sb.append(progressUiType);
        sb.append(", progressIndeterminate=");
        sb.append(z);
        sb.append(", progressValue=");
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", progressIcon=", ", bottomSheetIcon=", sb);
        BluetoothUtils$$ExternalSyntheticOutline0.m(i3, ", bottomSheetTitle=", str, ", bottomSheetDescription=", sb);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str2, ", bottomSheetButtonText=", str3, ", bottomSheetProgressBarVisible=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", bottomSheetCardVisible=", ", bottomSheetCardHighlighted=", sb, z2, z3);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", bottomSheetCardShowIndicator=", ", bottomSheetCardIcon=", sb, z4, z5);
        BluetoothUtils$$ExternalSyntheticOutline0.m(i4, ", bottomSheetCardTitle=", str4, ", bottomSheetCardDescription=", sb);
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str5, ", toolTipVisible=", ", toolTipTitle=", sb, z6);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str6, ", toolTipDescription=", str7, ", toolTipButtonText=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str8, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.progressUiType.name());
        parcel.writeInt(this.progressIndeterminate ? 1 : 0);
        parcel.writeInt(this.progressValue);
        parcel.writeInt(this.progressIcon);
        parcel.writeInt(this.bottomSheetIcon);
        parcel.writeString(this.bottomSheetTitle);
        parcel.writeString(this.bottomSheetDescription);
        parcel.writeString(this.bottomSheetButtonText);
        parcel.writeInt(this.bottomSheetProgressBarVisible ? 1 : 0);
        parcel.writeInt(this.bottomSheetCardVisible ? 1 : 0);
        parcel.writeInt(this.bottomSheetCardHighlighted ? 1 : 0);
        parcel.writeInt(this.bottomSheetCardShowIndicator ? 1 : 0);
        parcel.writeInt(this.bottomSheetCardIcon);
        parcel.writeString(this.bottomSheetCardTitle);
        parcel.writeString(this.bottomSheetCardDescription);
        parcel.writeInt(this.toolTipVisible ? 1 : 0);
        parcel.writeString(this.toolTipTitle);
        parcel.writeString(this.toolTipDescription);
        parcel.writeString(this.toolTipButtonText);
    }
}
