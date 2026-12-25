package com.android.settingslib.bluetooth.devicesettings.shared.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingConfigNodeModel$Group {
    private final List<DeviceSettingConfigNodeModel$Item> children;
    private final String key;
    private final String preferenceCategoryTitle;

    /* JADX WARN: Multi-variable type inference failed */
    public DeviceSettingConfigNodeModel$Group(String str, String str2, List<? extends DeviceSettingConfigNodeModel$Item> list) {
        this.key = str;
        this.preferenceCategoryTitle = str2;
        this.children = list;
    }

    public final String component1() {
        return this.key;
    }

    public final String component2() {
        return this.preferenceCategoryTitle;
    }

    public final List<DeviceSettingConfigNodeModel$Item> component3() {
        return this.children;
    }

    public final DeviceSettingConfigNodeModel$Group copy(String str, String str2, List<? extends DeviceSettingConfigNodeModel$Item> list) {
        return new DeviceSettingConfigNodeModel$Group(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSettingConfigNodeModel$Group)) {
            return false;
        }
        DeviceSettingConfigNodeModel$Group deviceSettingConfigNodeModel$Group = (DeviceSettingConfigNodeModel$Group) obj;
        return Intrinsics.areEqual(this.key, deviceSettingConfigNodeModel$Group.key) && Intrinsics.areEqual(this.preferenceCategoryTitle, deviceSettingConfigNodeModel$Group.preferenceCategoryTitle) && Intrinsics.areEqual(this.children, deviceSettingConfigNodeModel$Group.children);
    }

    public final List<DeviceSettingConfigNodeModel$Item> getChildren() {
        return this.children;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPreferenceCategoryTitle() {
        return this.preferenceCategoryTitle;
    }

    public final int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        String str = this.preferenceCategoryTitle;
        return this.children.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.key;
        String str2 = this.preferenceCategoryTitle;
        return CarZone$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Group(key=", str, ", preferenceCategoryTitle=", str2, ", children="), this.children, ")");
    }
}
