package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.content.Context;
import android.os.ParcelUuid;
import android.os.UserHandle;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LocalBluetoothAdapter {
    public static final Map sInstances = new HashMap();
    public BluetoothAdapter mAdapter;
    public LocalBluetoothProfileManager mProfileManager;
    public int mState;

    public static synchronized LocalBluetoothAdapter getInstance(Context context, UserHandle userHandle) {
        Map map;
        LocalBluetoothAdapter$$ExternalSyntheticLambda0 localBluetoothAdapter$$ExternalSyntheticLambda0;
        map = sInstances;
        localBluetoothAdapter$$ExternalSyntheticLambda0 = new LocalBluetoothAdapter$$ExternalSyntheticLambda0();
        localBluetoothAdapter$$ExternalSyntheticLambda0.f$0 = context;
        localBluetoothAdapter$$ExternalSyntheticLambda0.f$1 = userHandle;
        VarHandle.storeStoreFence();
        return (LocalBluetoothAdapter) ((HashMap) map).computeIfAbsent(userHandle, localBluetoothAdapter$$ExternalSyntheticLambda0);
    }

    public String getAddress() {
        return this.mAdapter.getAddress();
    }

    public BluetoothLeScanner getBluetoothLeScanner() {
        return this.mAdapter.getBluetoothLeScanner();
    }

    public synchronized int getBluetoothState() {
        if (this.mAdapter.getState() != this.mState) {
            setBluetoothStateInt(this.mAdapter.getState());
        }
        return this.mState;
    }

    public Set<BluetoothDevice> getBondedDevices() {
        return this.mAdapter.getBondedDevices();
    }

    public int getConnectionState() {
        return this.mAdapter.getConnectionState();
    }

    public long getDiscoveryEndMillis() {
        return this.mAdapter.getDiscoveryEndMillis();
    }

    public String getName() {
        return this.mAdapter.getName();
    }

    public int getScanMode() {
        return this.mAdapter.getScanMode();
    }

    public int getState() {
        return this.mAdapter.getState();
    }

    public List<Integer> getSupportedProfiles() {
        return this.mAdapter.getSupportedProfiles();
    }

    public ParcelUuid[] getUuids() {
        List uuidsList = this.mAdapter.getUuidsList();
        ParcelUuid[] parcelUuidArr = new ParcelUuid[uuidsList.size()];
        uuidsList.toArray(parcelUuidArr);
        return parcelUuidArr;
    }

    public boolean setBluetoothEnabled(boolean z) {
        BluetoothAdapter bluetoothAdapter = this.mAdapter;
        boolean zEnable = z ? bluetoothAdapter.enable() : bluetoothAdapter.disable();
        if (zEnable) {
            setBluetoothStateInt(z ? 11 : 13);
            return zEnable;
        }
        if (this.mAdapter.getState() != this.mState) {
            setBluetoothStateInt(this.mAdapter.getState());
        }
        return zEnable;
    }

    public void setBluetoothStateInt(int i) {
        LocalBluetoothProfileManager localBluetoothProfileManager;
        synchronized (this) {
            try {
                if (this.mState == i) {
                    return;
                }
                this.mState = i;
                if (i != 12 || (localBluetoothProfileManager = this.mProfileManager) == null) {
                    return;
                }
                localBluetoothProfileManager.updateLocalProfiles();
                localBluetoothProfileManager.mEventManager.readPairedDevices();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setDiscoverableTimeout(int i) {
        this.mAdapter.setDiscoverableTimeout(Duration.ofSeconds(i));
    }

    public void setName(String str) {
        this.mAdapter.setName(str);
    }

    public void setProfileManager(LocalBluetoothProfileManager localBluetoothProfileManager) {
        this.mProfileManager = localBluetoothProfileManager;
    }

    public void setScanMode(int i) {
        this.mAdapter.setScanMode(i);
    }
}
