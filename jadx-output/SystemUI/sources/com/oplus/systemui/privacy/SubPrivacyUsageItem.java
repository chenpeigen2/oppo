package com.oplus.systemui.privacy;

import android.os.Bundle;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubPrivacyUsageItem {
    public static final Companion Companion = new Companion();
    private static final String KEY_ATTRIBUTION_TAG = "attributionTag";
    private static final String KEY_DISPLAY_NAME = "displayName";
    private static final String KEY_IS_ACTIVE = "isActive";
    private static final String KEY_IS_ATTRIBUTION_SUPPORTED = "isAttributionSupported";
    private static final String KEY_IS_PHONE_CALL = "isPhoneCall";
    private static final String KEY_LAST_ACCESS_TIME_MILLIS = "lastAccessTimeMillis";
    private static final String KEY_PACKAGE_NAME = "packageName";
    private static final String KEY_PERMISSION_GROUP_NAME = "permissionGroupName";
    private static final String KEY_UID = "uid";
    private final String attributionTag;
    private final String displayName;
    public final boolean isActive;
    public final boolean isAttributionSupported;
    public final boolean isPhoneCall;
    public final long lastAccessTimeMillis;
    private final String packageName;
    private final String permissionGroupName;
    public final int uid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SubPrivacyUsageItem(String str, String str2, int i, String str3, boolean z, long j, boolean z2, String str4, boolean z3) {
        this.permissionGroupName = str;
        this.packageName = str2;
        this.uid = i;
        this.displayName = str3;
        this.isActive = z;
        this.lastAccessTimeMillis = j;
        this.isPhoneCall = z2;
        this.attributionTag = str4;
        this.isAttributionSupported = z3;
    }

    public final String component1() {
        return this.permissionGroupName;
    }

    public final String component2() {
        return this.packageName;
    }

    public final String component4() {
        return this.displayName;
    }

    public final String component8() {
        return this.attributionTag;
    }

    public final SubPrivacyUsageItem copy(String str, String str2, int i, String str3, boolean z, long j, boolean z2, String str4, boolean z3) {
        return new SubPrivacyUsageItem(str, str2, i, str3, z, j, z2, str4, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubPrivacyUsageItem)) {
            return false;
        }
        SubPrivacyUsageItem subPrivacyUsageItem = (SubPrivacyUsageItem) obj;
        return Intrinsics.areEqual(this.permissionGroupName, subPrivacyUsageItem.permissionGroupName) && Intrinsics.areEqual(this.packageName, subPrivacyUsageItem.packageName) && this.uid == subPrivacyUsageItem.uid && Intrinsics.areEqual(this.displayName, subPrivacyUsageItem.displayName) && this.isActive == subPrivacyUsageItem.isActive && this.lastAccessTimeMillis == subPrivacyUsageItem.lastAccessTimeMillis && this.isPhoneCall == subPrivacyUsageItem.isPhoneCall && Intrinsics.areEqual(this.attributionTag, subPrivacyUsageItem.attributionTag) && this.isAttributionSupported == subPrivacyUsageItem.isAttributionSupported;
    }

    public final String getAttributionTag() {
        return this.attributionTag;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final long getLastAccessTimeMillis() {
        return this.lastAccessTimeMillis;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPermissionGroupName() {
        return this.permissionGroupName;
    }

    public final int getUid() {
        return this.uid;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.uid, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.permissionGroupName.hashCode() * 31, 31, this.packageName), 31), 31, this.displayName), 31, this.isActive), 31, this.lastAccessTimeMillis), 31, this.isPhoneCall);
        String str = this.attributionTag;
        return Boolean.hashCode(this.isAttributionSupported) + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_PERMISSION_GROUP_NAME, this.permissionGroupName);
        bundle.putString("packageName", this.packageName);
        bundle.putInt("uid", this.uid);
        bundle.putString(KEY_DISPLAY_NAME, this.displayName);
        bundle.putBoolean(KEY_IS_ACTIVE, this.isActive);
        bundle.putLong(KEY_LAST_ACCESS_TIME_MILLIS, this.lastAccessTimeMillis);
        bundle.putBoolean(KEY_IS_PHONE_CALL, this.isPhoneCall);
        bundle.putString(KEY_ATTRIBUTION_TAG, this.attributionTag);
        bundle.putBoolean(KEY_IS_ATTRIBUTION_SUPPORTED, this.isAttributionSupported);
        return bundle;
    }

    public String toString() {
        String str = this.permissionGroupName;
        String str2 = this.packageName;
        String str3 = this.displayName;
        String str4 = this.attributionTag;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("SubPrivacyUsageItem(permissionGroupName=", str, ", packageName=", str2, ", uid=");
        BluetoothUtils$$ExternalSyntheticOutline0.m(this.uid, ", displayName=", str3, ", isActive=", sbM);
        sbM.append(this.isActive);
        sbM.append(", lastAccessTimeMillis=");
        sbM.append(this.lastAccessTimeMillis);
        sbM.append(", isPhoneCall=");
        sbM.append(this.isPhoneCall);
        sbM.append(", attributionTag=");
        sbM.append(str4);
        sbM.append(", isAttributionSupported=");
        sbM.append(this.isAttributionSupported);
        sbM.append(")");
        return sbM.toString();
    }
}
