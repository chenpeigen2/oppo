package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingItem implements Parcelable {
    private static final String GROUP_INDEX_KEY = "groupIndex";
    private static final String IS_OPTIONAL_KEY = "isOptional";
    private final String className;
    private final Bundle extras;
    private final Integer groupIndex;
    public final boolean highlighted;
    private final String intentAction;
    public final boolean isOptional;
    private final String packageName;
    private final String preferenceKey;
    private final Bundle processedExtras;
    public final int settingId;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<DeviceSettingItem> CREATOR = new DeviceSettingItem$Companion$CREATOR$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DeviceSettingItem(int i, String str, String str2, String str3, String str4, boolean z, Integer num, boolean z2, Bundle bundle) {
        this.settingId = i;
        this.packageName = str;
        this.className = str2;
        this.intentAction = str3;
        this.preferenceKey = str4;
        this.highlighted = z;
        this.groupIndex = num;
        this.isOptional = z2;
        this.extras = bundle;
        Bundle bundle2 = new Bundle(bundle);
        if (num != null) {
            bundle2.putInt(GROUP_INDEX_KEY, num.intValue());
        }
        bundle2.putBoolean(IS_OPTIONAL_KEY, z2);
        this.processedExtras = bundle2;
    }

    public final String component2() {
        return this.packageName;
    }

    public final String component3() {
        return this.className;
    }

    public final String component4() {
        return this.intentAction;
    }

    public final String component5() {
        return this.preferenceKey;
    }

    public final Integer component7() {
        return this.groupIndex;
    }

    public final Bundle component9() {
        return this.extras;
    }

    public final DeviceSettingItem copy(int i, String str, String str2, String str3, String str4, boolean z, Integer num, boolean z2, Bundle bundle) {
        return new DeviceSettingItem(i, str, str2, str3, str4, z, num, z2, bundle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSettingItem)) {
            return false;
        }
        DeviceSettingItem deviceSettingItem = (DeviceSettingItem) obj;
        return this.settingId == deviceSettingItem.settingId && Intrinsics.areEqual(this.packageName, deviceSettingItem.packageName) && Intrinsics.areEqual(this.className, deviceSettingItem.className) && Intrinsics.areEqual(this.intentAction, deviceSettingItem.intentAction) && Intrinsics.areEqual(this.preferenceKey, deviceSettingItem.preferenceKey) && this.highlighted == deviceSettingItem.highlighted && Intrinsics.areEqual(this.groupIndex, deviceSettingItem.groupIndex) && this.isOptional == deviceSettingItem.isOptional && Intrinsics.areEqual(this.extras, deviceSettingItem.extras);
    }

    public final String getClassName() {
        return this.className;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final Integer getGroupIndex() {
        return this.groupIndex;
    }

    public final boolean getHighlighted() {
        return this.highlighted;
    }

    public final String getIntentAction() {
        return this.intentAction;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPreferenceKey() {
        return this.preferenceKey;
    }

    public final int getSettingId() {
        return this.settingId;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.settingId) * 31;
        String str = this.packageName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.className;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.intentAction;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.preferenceKey;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.highlighted);
        Integer num = this.groupIndex;
        return this.extras.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((iM + (num != null ? num.hashCode() : 0)) * 31, 31, this.isOptional);
    }

    public String toString() {
        int i = this.settingId;
        String str = this.packageName;
        String str2 = this.className;
        String str3 = this.intentAction;
        String str4 = this.preferenceKey;
        boolean z = this.highlighted;
        Integer num = this.groupIndex;
        boolean z2 = this.isOptional;
        Bundle bundle = this.extras;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "DeviceSettingItem(settingId=", ", packageName=", str, ", className=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str2, ", intentAction=", str3, ", preferenceKey=");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str4, ", highlighted=", ", groupIndex=", sbM, z);
        sbM.append(num);
        sbM.append(", isOptional=");
        sbM.append(z2);
        sbM.append(", extras=");
        sbM.append(bundle);
        sbM.append(")");
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.settingId);
        parcel.writeString(this.packageName);
        parcel.writeString(this.className);
        parcel.writeString(this.intentAction);
        parcel.writeBoolean(this.highlighted);
        parcel.writeString(this.preferenceKey);
        parcel.writeBundle(this.processedExtras);
    }
}
