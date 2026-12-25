package com.android.systemui.media.controls.domain.pipeline;

import com.android.settingslib.media.MediaDevice;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AboutToConnectDevice {
    private final MediaDeviceData backupMediaDeviceData;
    private final MediaDevice fullMediaDevice;

    public AboutToConnectDevice(MediaDevice mediaDevice, MediaDeviceData mediaDeviceData) {
        this.fullMediaDevice = mediaDevice;
        this.backupMediaDeviceData = mediaDeviceData;
    }

    public final MediaDevice component1() {
        return this.fullMediaDevice;
    }

    public final MediaDeviceData component2() {
        return this.backupMediaDeviceData;
    }

    public final AboutToConnectDevice copy(MediaDevice mediaDevice, MediaDeviceData mediaDeviceData) {
        return new AboutToConnectDevice(mediaDevice, mediaDeviceData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AboutToConnectDevice)) {
            return false;
        }
        AboutToConnectDevice aboutToConnectDevice = (AboutToConnectDevice) obj;
        return Intrinsics.areEqual(this.fullMediaDevice, aboutToConnectDevice.fullMediaDevice) && Intrinsics.areEqual(this.backupMediaDeviceData, aboutToConnectDevice.backupMediaDeviceData);
    }

    public final MediaDeviceData getBackupMediaDeviceData() {
        return this.backupMediaDeviceData;
    }

    public final MediaDevice getFullMediaDevice() {
        return this.fullMediaDevice;
    }

    public final int hashCode() {
        MediaDevice mediaDevice = this.fullMediaDevice;
        int iHashCode = (mediaDevice == null ? 0 : mediaDevice.hashCode()) * 31;
        MediaDeviceData mediaDeviceData = this.backupMediaDeviceData;
        return iHashCode + (mediaDeviceData != null ? mediaDeviceData.hashCode() : 0);
    }

    public String toString() {
        return "AboutToConnectDevice(fullMediaDevice=" + this.fullMediaDevice + ", backupMediaDeviceData=" + this.backupMediaDeviceData + ")";
    }
}
