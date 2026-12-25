package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes6.dex */
public final class DeviceStatus {
    private final Integer eventMessageType;
    private final String mainStatus;
    private final String subStatus;

    public /* synthetic */ DeviceStatus(String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num);
    }

    public static /* synthetic */ DeviceStatus copy$default(DeviceStatus deviceStatus, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceStatus.mainStatus;
        }
        if ((i & 2) != 0) {
            str2 = deviceStatus.subStatus;
        }
        if ((i & 4) != 0) {
            num = deviceStatus.eventMessageType;
        }
        return deviceStatus.copy(str, str2, num);
    }

    public final String component1() {
        return this.mainStatus;
    }

    public final String component2() {
        return this.subStatus;
    }

    public final Integer component3() {
        return this.eventMessageType;
    }

    public final DeviceStatus copy(String str, String str2, Integer num) {
        return new DeviceStatus(str, str2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceStatus)) {
            return false;
        }
        DeviceStatus deviceStatus = (DeviceStatus) obj;
        return Intrinsics.areEqual(this.mainStatus, deviceStatus.mainStatus) && Intrinsics.areEqual(this.subStatus, deviceStatus.subStatus) && Intrinsics.areEqual(this.eventMessageType, deviceStatus.eventMessageType);
    }

    public final Integer getEventMessageType() {
        return this.eventMessageType;
    }

    public final String getMainStatus() {
        return this.mainStatus;
    }

    public final String getSubStatus() {
        return this.subStatus;
    }

    public int hashCode() {
        int iHashCode = this.mainStatus.hashCode() * 31;
        String str = this.subStatus;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.eventMessageType;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.mainStatus;
        String str2 = this.subStatus;
        Integer num = this.eventMessageType;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("DeviceStatus(mainStatus=", str, ", subStatus=", str2, ", eventMessageType=");
        sbM.append(num);
        sbM.append(")");
        return sbM.toString();
    }

    public DeviceStatus(String str, String str2, Integer num) {
        this.mainStatus = str;
        this.subStatus = str2;
        this.eventMessageType = num;
    }
}
