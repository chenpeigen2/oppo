package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeAudio;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LeAudioProfile implements LocalBluetoothProfile {
    public final BluetoothAdapter mBluetoothAdapter;
    public final ConcurrentHashMap mCachedCallbackExecutorMap = new ConcurrentHashMap();
    public final CachedBluetoothDeviceManager mDeviceManager;
    public boolean mIsProfileReady;
    public final LocalBluetoothProfileManager mProfileManager;
    public BluetoothLeAudio mService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class LeAudioServiceListener implements BluetoothProfile.ServiceListener {
        public /* synthetic */ LeAudioProfile this$0;

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            this.this$0.mService = (BluetoothLeAudio) bluetoothProfile;
            List<BluetoothDevice> arrayList = new ArrayList<>();
            try {
                arrayList = this.this$0.mService.getConnectedDevices();
            } catch (IllegalStateException unused) {
                Log.e("LeAudioProfile", "Bluetooth service connected error for IllegalStateException");
            }
            while (!arrayList.isEmpty()) {
                BluetoothDevice bluetoothDeviceRemove = arrayList.remove(0);
                CachedBluetoothDevice cachedBluetoothDeviceFindDevice = this.this$0.mDeviceManager.findDevice(bluetoothDeviceRemove);
                if (cachedBluetoothDeviceFindDevice == null) {
                    cachedBluetoothDeviceFindDevice = this.this$0.mDeviceManager.addDevice(bluetoothDeviceRemove);
                }
                cachedBluetoothDeviceFindDevice.onProfileStateChanged(this.this$0, 2);
                cachedBluetoothDeviceFindDevice.refresh();
            }
            CachedBluetoothDeviceManager cachedBluetoothDeviceManager = this.this$0.mDeviceManager;
            synchronized (cachedBluetoothDeviceManager) {
                cachedBluetoothDeviceManager.mHearingAidDeviceManager.updateHearingAidsDevices();
            }
            this.this$0.mProfileManager.callServiceConnectedListeners();
            LeAudioProfile leAudioProfile = this.this$0;
            if (leAudioProfile.mIsProfileReady) {
                return;
            }
            leAudioProfile.mIsProfileReady = true;
            ConcurrentHashMap concurrentHashMap = leAudioProfile.mCachedCallbackExecutorMap;
            LeAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0 leAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0 = new LeAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0();
            leAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            concurrentHashMap.forEach(leAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public final void onServiceDisconnected(int i) {
            this.this$0.mProfileManager.callServiceDisconnectedListeners();
            LeAudioProfile leAudioProfile = this.this$0;
            if (leAudioProfile.mIsProfileReady) {
                leAudioProfile.mIsProfileReady = false;
                leAudioProfile.mCachedCallbackExecutorMap.clear();
            }
        }
    }

    public LeAudioProfile(Context context, CachedBluetoothDeviceManager cachedBluetoothDeviceManager, LocalBluetoothProfileManager localBluetoothProfileManager, Handler handler) {
        this.mDeviceManager = cachedBluetoothDeviceManager;
        this.mProfileManager = localBluetoothProfileManager;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mBluetoothAdapter = defaultAdapter;
        LeAudioServiceListener leAudioServiceListener = new LeAudioServiceListener();
        leAudioServiceListener.this$0 = this;
        VarHandle.storeStoreFence();
        defaultAdapter.getProfileProxy(context, new BluetoothProfileListenerProxy(leAudioServiceListener, handler), 22);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean accessProfileEnabled() {
        return true;
    }

    public final void finalize() {
        if (this.mService != null) {
            try {
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(22, this.mService);
                this.mService = null;
            } catch (Throwable th) {
                Log.w("LeAudioProfile", "Error cleaning up LeAudio proxy", th);
            }
        }
    }

    public List<BluetoothDevice> getActiveDevices() {
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        return bluetoothAdapter == null ? new ArrayList() : bluetoothAdapter.getActiveDevices(22);
    }

    public int getBroadcastToUnicastFallbackGroup() {
        BluetoothLeAudio bluetoothLeAudio = this.mService;
        if (bluetoothLeAudio != null) {
            return bluetoothLeAudio.getBroadcastToUnicastFallbackGroup();
        }
        Log.w("LeAudioProfile", "Proxy not attached to service. Cannot get fallback group.");
        return -1;
    }

    public List<BluetoothDevice> getConnectableDevices() {
        int[] iArr = {0, 2, 1, 3};
        BluetoothLeAudio bluetoothLeAudio = this.mService;
        return bluetoothLeAudio == null ? new ArrayList(0) : bluetoothLeAudio.getDevicesMatchingConnectionStates(iArr);
    }

    public List<BluetoothDevice> getConnectedDevices() {
        int[] iArr = {2, 1, 3};
        BluetoothLeAudio bluetoothLeAudio = this.mService;
        return bluetoothLeAudio == null ? new ArrayList(0) : bluetoothLeAudio.getDevicesMatchingConnectionStates(iArr);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getConnectionPolicy(BluetoothDevice bluetoothDevice) {
        BluetoothLeAudio bluetoothLeAudio = this.mService;
        if (bluetoothLeAudio == null || bluetoothDevice == null) {
            return 0;
        }
        return bluetoothLeAudio.getConnectionPolicy(bluetoothDevice);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getConnectionStatus(BluetoothDevice bluetoothDevice) {
        BluetoothLeAudio bluetoothLeAudio = this.mService;
        if (bluetoothLeAudio == null) {
            return 0;
        }
        return bluetoothLeAudio.getConnectionState(bluetoothDevice);
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final int getDrawableResource(BluetoothClass bluetoothClass) {
        if (bluetoothClass == null) {
            Log.e("LeAudioProfile", "No btClass.");
            return R.drawable.ic_bt_le_audio_speakers;
        }
        int deviceClass = bluetoothClass.getDeviceClass();
        return (deviceClass == 1024 || deviceClass == 1028 || deviceClass == 1040 || deviceClass == 1048) ? R.drawable.ic_bt_le_audio : R.drawable.ic_bt_le_audio_speakers;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public int getOrdinal() {
        return 1;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public int getProfileId() {
        return 22;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean isEnabled(BluetoothDevice bluetoothDevice) {
        BluetoothLeAudio bluetoothLeAudio = this.mService;
        return (bluetoothLeAudio == null || bluetoothDevice == null || bluetoothLeAudio.getConnectionPolicy(bluetoothDevice) <= 0) ? false : true;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfile
    public final boolean isProfileReady() {
        return this.mIsProfileReady;
    }

    public boolean setActiveDevice(BluetoothDevice bluetoothDevice) {
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter == null) {
            return false;
        }
        return bluetoothDevice == null ? bluetoothAdapter.removeActiveDevice(2) : bluetoothAdapter.setActiveDevice(bluetoothDevice, 2);
    }

    public void setBroadcastToUnicastFallbackGroup(int i) {
        BluetoothLeAudio bluetoothLeAudio = this.mService;
        if (bluetoothLeAudio == null) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Proxy not attached to service. Cannot set fallback group: ", "LeAudioProfile");
        } else {
            bluetoothLeAudio.setBroadcastToUnicastFallbackGroup(i);
        }
    }

    public final String toString() {
        return "LE_AUDIO";
    }
}
