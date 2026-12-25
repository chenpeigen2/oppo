package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.android.internal.annotations.VisibleForTesting;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CachedBluetoothDeviceManager {

    @VisibleForTesting
    static int sLateBondingTimeoutMillis = 10000;
    public final LocalBluetoothManager mBtManager;

    @VisibleForTesting
    final List<CachedBluetoothDevice> mCachedDevices;
    public final Context mContext;

    @VisibleForTesting
    CsipDeviceManager mCsipDeviceManager;

    @VisibleForTesting
    HearingAidDeviceManager mHearingAidDeviceManager;

    public CachedBluetoothDeviceManager(Context context, LocalBluetoothManager localBluetoothManager) {
        ArrayList arrayList = new ArrayList();
        this.mCachedDevices = arrayList;
        this.mContext = context;
        this.mBtManager = localBluetoothManager;
        HearingAidDeviceManager hearingAidDeviceManager = new HearingAidDeviceManager();
        hearingAidDeviceManager.mDevicesConnectionStatus = -1;
        hearingAidDeviceManager.mInitialDevicesConnectionStatusUpdate = false;
        hearingAidDeviceManager.mContext = context;
        hearingAidDeviceManager.mContentResolver = context.getContentResolver();
        hearingAidDeviceManager.mBtManager = localBluetoothManager;
        hearingAidDeviceManager.mCachedDevices = arrayList;
        hearingAidDeviceManager.mRoutingHelper = new HearingAidAudioRoutingHelper(context);
        VarHandle.storeStoreFence();
        this.mHearingAidDeviceManager = hearingAidDeviceManager;
        CsipDeviceManager csipDeviceManager = new CsipDeviceManager();
        csipDeviceManager.mContext = context;
        csipDeviceManager.mBtManager = localBluetoothManager;
        csipDeviceManager.mCachedDevices = arrayList;
        VarHandle.storeStoreFence();
        this.mCsipDeviceManager = csipDeviceManager;
    }

    public final CachedBluetoothDevice addDevice(BluetoothDevice bluetoothDevice) {
        CachedBluetoothDevice cachedBluetoothDeviceFindDevice;
        LocalBluetoothProfileManager profileManager = this.mBtManager.getProfileManager();
        synchronized (this) {
            try {
                cachedBluetoothDeviceFindDevice = findDevice(bluetoothDevice);
                if (cachedBluetoothDeviceFindDevice == null && profileManager != null) {
                    cachedBluetoothDeviceFindDevice = new CachedBluetoothDevice(this.mContext, profileManager, bluetoothDevice);
                    this.mCsipDeviceManager.initCsipDeviceIfNeeded(cachedBluetoothDeviceFindDevice);
                    HearingAidInfo hearingAidInfoGenerateHearingAidInfo = this.mHearingAidDeviceManager.generateHearingAidInfo(cachedBluetoothDeviceFindDevice);
                    if (hearingAidInfoGenerateHearingAidInfo != null) {
                        cachedBluetoothDeviceFindDevice.setHearingAidInfo(hearingAidInfoGenerateHearingAidInfo);
                    }
                    if (!this.mCsipDeviceManager.setMemberDeviceIfNeeded(cachedBluetoothDeviceFindDevice) && !this.mHearingAidDeviceManager.setSubDeviceIfNeeded(cachedBluetoothDeviceFindDevice)) {
                        this.mCachedDevices.add(cachedBluetoothDeviceFindDevice);
                        this.mBtManager.getEventManager().dispatchDeviceAdded(cachedBluetoothDeviceFindDevice);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cachedBluetoothDeviceFindDevice;
    }

    public final synchronized void clearNonBondedDevices() {
        clearNonBondedSubDevices();
        ArrayList arrayList = new ArrayList();
        Stream<CachedBluetoothDevice> streamFilter = this.mCachedDevices.stream().filter(new CachedBluetoothDeviceManager$$ExternalSyntheticLambda0(0));
        CachedBluetoothDeviceManager$$ExternalSyntheticLambda1 cachedBluetoothDeviceManager$$ExternalSyntheticLambda1 = new CachedBluetoothDeviceManager$$ExternalSyntheticLambda1();
        cachedBluetoothDeviceManager$$ExternalSyntheticLambda1.f$0 = arrayList;
        VarHandle.storeStoreFence();
        streamFilter.forEach(cachedBluetoothDeviceManager$$ExternalSyntheticLambda1);
        this.mCachedDevices.removeAll(arrayList);
    }

    public final void clearNonBondedSubDevices() {
        int i = 1;
        for (int size = this.mCachedDevices.size() - 1; size >= 0; size--) {
            CachedBluetoothDevice cachedBluetoothDevice = this.mCachedDevices.get(size);
            Set<CachedBluetoothDevice> memberDevice = cachedBluetoothDevice.getMemberDevice();
            if (!memberDevice.isEmpty()) {
                memberDevice.removeIf(new CachedBluetoothDeviceManager$$ExternalSyntheticLambda0(i));
                return;
            }
            CachedBluetoothDevice subDevice = cachedBluetoothDevice.getSubDevice();
            if (subDevice != null && subDevice.getDevice().getBondState() == 10) {
                subDevice.release();
                cachedBluetoothDevice.setSubDevice(null);
            }
        }
    }

    public final synchronized CachedBluetoothDevice findDevice(BluetoothDevice bluetoothDevice) {
        for (CachedBluetoothDevice cachedBluetoothDevice : this.mCachedDevices) {
            if (cachedBluetoothDevice.getDevice().equals(bluetoothDevice)) {
                return cachedBluetoothDevice;
            }
            Set<CachedBluetoothDevice> memberDevice = cachedBluetoothDevice.getMemberDevice();
            if (!memberDevice.isEmpty()) {
                for (CachedBluetoothDevice cachedBluetoothDevice2 : memberDevice) {
                    if (cachedBluetoothDevice2.getDevice().equals(bluetoothDevice)) {
                        return cachedBluetoothDevice2;
                    }
                }
            }
            CachedBluetoothDevice subDevice = cachedBluetoothDevice.getSubDevice();
            if (subDevice != null && subDevice.getDevice().equals(bluetoothDevice)) {
                return subDevice;
            }
        }
        return null;
    }

    public synchronized Collection<CachedBluetoothDevice> getCachedDevicesCopy() {
        return new ArrayList(this.mCachedDevices);
    }

    public HearingAidDeviceManager getHearingAidDeviceManager() {
        return this.mHearingAidDeviceManager;
    }
}
