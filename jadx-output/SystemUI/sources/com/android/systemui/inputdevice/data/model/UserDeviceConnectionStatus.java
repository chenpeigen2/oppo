package com.android.systemui.inputdevice.data.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserDeviceConnectionStatus {
    public final boolean isConnected;
    public final int userId;

    public UserDeviceConnectionStatus(boolean z, int i) {
        this.isConnected = z;
        this.userId = i;
    }

    public final UserDeviceConnectionStatus copy(boolean z, int i) {
        return new UserDeviceConnectionStatus(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserDeviceConnectionStatus)) {
            return false;
        }
        UserDeviceConnectionStatus userDeviceConnectionStatus = (UserDeviceConnectionStatus) obj;
        return this.isConnected == userDeviceConnectionStatus.isConnected && this.userId == userDeviceConnectionStatus.userId;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userId) + (Boolean.hashCode(this.isConnected) * 31);
    }

    public String toString() {
        return "UserDeviceConnectionStatus(isConnected=" + this.isConnected + ", userId=" + this.userId + ")";
    }
}
