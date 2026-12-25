package com.android.systemui.qs.tiles.impl.hearingdevices.domain.model;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HearingDevicesTileModel {
    public final boolean isAnyActiveHearingDevice;
    public final boolean isAnyPairedHearingDevice;

    public HearingDevicesTileModel(boolean z, boolean z2) {
        this.isAnyActiveHearingDevice = z;
        this.isAnyPairedHearingDevice = z2;
    }

    public final HearingDevicesTileModel copy(boolean z, boolean z2) {
        return new HearingDevicesTileModel(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HearingDevicesTileModel)) {
            return false;
        }
        HearingDevicesTileModel hearingDevicesTileModel = (HearingDevicesTileModel) obj;
        return this.isAnyActiveHearingDevice == hearingDevicesTileModel.isAnyActiveHearingDevice && this.isAnyPairedHearingDevice == hearingDevicesTileModel.isAnyPairedHearingDevice;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isAnyPairedHearingDevice) + (Boolean.hashCode(this.isAnyActiveHearingDevice) * 31);
    }

    public String toString() {
        return IconProvider$$ExternalSyntheticOutline0.m("HearingDevicesTileModel(isAnyActiveHearingDevice=", ", isAnyPairedHearingDevice=", ")", this.isAnyActiveHearingDevice, this.isAnyPairedHearingDevice);
    }
}
