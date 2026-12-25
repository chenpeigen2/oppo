package com.android.settingslib.bluetooth;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ProfileConnectionState {
    public final int bluetoothProfile;
    private final CachedBluetoothDevice cachedDevice;
    public final int state;

    public ProfileConnectionState(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        this.cachedDevice = cachedBluetoothDevice;
        this.state = i;
        this.bluetoothProfile = i2;
    }

    public final CachedBluetoothDevice component1() {
        return this.cachedDevice;
    }

    public final ProfileConnectionState copy(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        return new ProfileConnectionState(cachedBluetoothDevice, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileConnectionState)) {
            return false;
        }
        ProfileConnectionState profileConnectionState = (ProfileConnectionState) obj;
        return Intrinsics.areEqual(this.cachedDevice, profileConnectionState.cachedDevice) && this.state == profileConnectionState.state && this.bluetoothProfile == profileConnectionState.bluetoothProfile;
    }

    public final int getBluetoothProfile() {
        return this.bluetoothProfile;
    }

    public final CachedBluetoothDevice getCachedDevice() {
        return this.cachedDevice;
    }

    public final int getState() {
        return this.state;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bluetoothProfile) + MonoSpline$$ExternalSyntheticOutline0.m(this.state, this.cachedDevice.hashCode() * 31, 31);
    }

    public String toString() {
        CachedBluetoothDevice cachedBluetoothDevice = this.cachedDevice;
        StringBuilder sb = new StringBuilder("ProfileConnectionState(cachedDevice=");
        sb.append(cachedBluetoothDevice);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", bluetoothProfile=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.bluetoothProfile, ")", sb);
    }
}
