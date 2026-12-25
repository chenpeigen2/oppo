package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes2.dex */
public final class DeviceSpaceInfo {
    private final List<PanelDevice> panelDevices;
    private final int version;

    public DeviceSpaceInfo(int i, List<PanelDevice> list) {
        this.version = i;
        this.panelDevices = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceSpaceInfo copy$default(DeviceSpaceInfo deviceSpaceInfo, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = deviceSpaceInfo.version;
        }
        if ((i2 & 2) != 0) {
            list = deviceSpaceInfo.panelDevices;
        }
        return deviceSpaceInfo.copy(i, list);
    }

    public final int component1() {
        return this.version;
    }

    public final List<PanelDevice> component2() {
        return this.panelDevices;
    }

    public final DeviceSpaceInfo copy(int i, List<PanelDevice> list) {
        return new DeviceSpaceInfo(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSpaceInfo)) {
            return false;
        }
        DeviceSpaceInfo deviceSpaceInfo = (DeviceSpaceInfo) obj;
        return this.version == deviceSpaceInfo.version && Intrinsics.areEqual(this.panelDevices, deviceSpaceInfo.panelDevices);
    }

    public final List<PanelDevice> getPanelDevices() {
        return this.panelDevices;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.panelDevices.hashCode() + (Integer.hashCode(this.version) * 31);
    }

    public String toString() {
        return "DeviceSpaceInfo(version=" + this.version + ", panelDevices=" + this.panelDevices + ")";
    }
}
