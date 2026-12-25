package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ConnectionStatusModel {
    private final List<CachedBluetoothDevice> connectedDevices;
    public final int maxConnectionState;

    /* JADX WARN: Multi-variable type inference failed */
    public ConnectionStatusModel(int i, List<? extends CachedBluetoothDevice> list) {
        this.maxConnectionState = i;
        this.connectedDevices = list;
    }

    public final List<CachedBluetoothDevice> component2() {
        return this.connectedDevices;
    }

    public final ConnectionStatusModel copy(int i, List<? extends CachedBluetoothDevice> list) {
        return new ConnectionStatusModel(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnectionStatusModel)) {
            return false;
        }
        ConnectionStatusModel connectionStatusModel = (ConnectionStatusModel) obj;
        return this.maxConnectionState == connectionStatusModel.maxConnectionState && Intrinsics.areEqual(this.connectedDevices, connectionStatusModel.connectedDevices);
    }

    public final List<CachedBluetoothDevice> getConnectedDevices() {
        return this.connectedDevices;
    }

    public final int getMaxConnectionState() {
        return this.maxConnectionState;
    }

    public final int hashCode() {
        return this.connectedDevices.hashCode() + (Integer.hashCode(this.maxConnectionState) * 31);
    }

    public String toString() {
        return "ConnectionStatusModel(maxConnectionState=" + this.maxConnectionState + ", connectedDevices=" + this.connectedDevices + ")";
    }
}
