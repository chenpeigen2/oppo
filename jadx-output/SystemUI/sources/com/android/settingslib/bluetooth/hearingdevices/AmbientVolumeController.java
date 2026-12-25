package com.android.settingslib.bluetooth.hearingdevices;

import android.bluetooth.AudioInputControl;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothVolumeControl;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import com.android.settingslib.bluetooth.VolumeControlProfile;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda0;
import com.google.common.util.concurrent.ListeningExecutorService;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AmbientVolumeController implements LocalBluetoothProfileManager.ServiceListener {
    public AmbientVolumeUiController mCallback;
    public Map mDeviceAmbientControlsMap;
    public Map mDeviceAmbientStateMap;
    public Map mDeviceCallbackMap;
    public LocalBluetoothProfileManager mProfileManager;
    public VolumeControlProfile mVolumeControlProfile;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AmbientCallback implements AudioInputControl.AudioInputCallback {
        public AmbientVolumeUiController mCallback;
        public BluetoothDevice mDevice;
        public /* synthetic */ AmbientVolumeController this$0;

        public final void onGainSettingChanged(int i) {
            if (this.mCallback != null) {
                synchronized (this.this$0.mDeviceAmbientStateMap) {
                    try {
                        Map map = this.this$0.mDeviceAmbientStateMap;
                        BluetoothDevice bluetoothDevice = this.mDevice;
                        int i2 = HearingDeviceLocalDataManager.Data.$r8$clinit;
                        RemoteAmbientState remoteAmbientState = (RemoteAmbientState) map.getOrDefault(bluetoothDevice, new RemoteAmbientState(Integer.MIN_VALUE, 2));
                        RemoteAmbientState remoteAmbientState2 = new RemoteAmbientState(i, remoteAmbientState.mute);
                        ((ArrayMap) this.this$0.mDeviceAmbientStateMap).put(this.mDevice, remoteAmbientState2);
                        if (remoteAmbientState.gainSetting != i) {
                            this.mCallback.onAmbientChanged(this.mDevice, i);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final void onMuteChanged(int i) {
            if (this.mCallback != null) {
                synchronized (this.this$0.mDeviceAmbientStateMap) {
                    try {
                        Map map = this.this$0.mDeviceAmbientStateMap;
                        BluetoothDevice bluetoothDevice = this.mDevice;
                        int i2 = HearingDeviceLocalDataManager.Data.$r8$clinit;
                        RemoteAmbientState remoteAmbientState = (RemoteAmbientState) map.getOrDefault(bluetoothDevice, new RemoteAmbientState(Integer.MIN_VALUE, 2));
                        RemoteAmbientState remoteAmbientState2 = new RemoteAmbientState(remoteAmbientState.gainSetting, i);
                        ((ArrayMap) this.this$0.mDeviceAmbientStateMap).put(this.mDevice, remoteAmbientState2);
                        if (remoteAmbientState.mute != i) {
                            this.mCallback.onMuteChanged(this.mDevice, i);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final void onSetGainSettingFailed() {
            Log.w("AmbientController", "onSetGainSettingFailed, device=" + this.mDevice);
            AmbientVolumeUiController ambientVolumeUiController = this.mCallback;
            if (ambientVolumeUiController != null) {
                ambientVolumeUiController.onCommandFailed(this.mDevice);
            }
        }

        public final void onSetMuteFailed() {
            Log.w("AmbientController", "onSetMuteFailed, device=" + this.mDevice);
            AmbientVolumeUiController ambientVolumeUiController = this.mCallback;
            if (ambientVolumeUiController != null) {
                ambientVolumeUiController.onCommandFailed(this.mDevice);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoteAmbientState extends Record {
        public final int gainSetting;
        public final int mute;

        public RemoteAmbientState(int i, int i2) {
            this.gainSetting = i;
            this.mute = i2;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof RemoteAmbientState)) {
                return false;
            }
            RemoteAmbientState remoteAmbientState = (RemoteAmbientState) obj;
            return this.gainSetting == remoteAmbientState.gainSetting && this.mute == remoteAmbientState.mute;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (this.gainSetting * 31) + this.mute;
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.gainSetting), Integer.valueOf(this.mute)};
            String[] strArrSplit = "gainSetting;mute".length() == 0 ? new String[0] : "gainSetting;mute".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(RemoteAmbientState.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != strArrSplit.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public final List getAmbientControls(BluetoothDevice bluetoothDevice) {
        if (this.mVolumeControlProfile == null) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.mDeviceAmbientControlsMap) {
            try {
                if (((ArrayMap) this.mDeviceAmbientControlsMap).containsKey(bluetoothDevice)) {
                    return (List) ((ArrayMap) this.mDeviceAmbientControlsMap).get(bluetoothDevice);
                }
                BluetoothVolumeControl bluetoothVolumeControl = this.mVolumeControlProfile.mService;
                Stream stream = (bluetoothVolumeControl == null ? Collections.EMPTY_LIST : bluetoothVolumeControl.getAudioInputControlServices(bluetoothDevice)).stream();
                AmbientVolumeController$$ExternalSyntheticLambda2 ambientVolumeController$$ExternalSyntheticLambda2 = new AmbientVolumeController$$ExternalSyntheticLambda2();
                ambientVolumeController$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                List list = stream.filter(ambientVolumeController$$ExternalSyntheticLambda2).toList();
                if (!list.isEmpty()) {
                    ((ArrayMap) this.mDeviceAmbientControlsMap).put(bluetoothDevice, list);
                }
                return list;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceConnected() {
        VolumeControlProfile volumeControlProfile = this.mVolumeControlProfile;
        if (volumeControlProfile == null || !volumeControlProfile.mIsProfileReady) {
            return;
        }
        ((CopyOnWriteArrayList) this.mProfileManager.mServiceListeners).remove(this);
        AmbientVolumeUiController ambientVolumeUiController = this.mCallback;
        if (ambientVolumeUiController != null) {
            Set set = ambientVolumeUiController.mCachedDevices;
            AmbientVolumeUiController$$ExternalSyntheticLambda0 ambientVolumeUiController$$ExternalSyntheticLambda0 = new AmbientVolumeUiController$$ExternalSyntheticLambda0(3);
            ambientVolumeUiController$$ExternalSyntheticLambda0.f$0 = ambientVolumeUiController;
            VarHandle.storeStoreFence();
            ((ArraySet) set).forEach(ambientVolumeUiController$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceDisconnected() {
    }

    public final RemoteAmbientState refreshAmbientState(BluetoothDevice bluetoothDevice) {
        int gainSetting;
        int mute;
        if (bluetoothDevice == null || !bluetoothDevice.isConnected()) {
            return null;
        }
        List ambientControls = getAmbientControls(bluetoothDevice);
        int i = HearingDeviceLocalDataManager.Data.$r8$clinit;
        int i2 = 2;
        if (ambientControls.isEmpty()) {
            gainSetting = Integer.MIN_VALUE;
        } else {
            synchronized (this.mDeviceAmbientStateMap) {
                gainSetting = ((AudioInputControl) ambientControls.getFirst()).getGainSetting();
                ((ArrayMap) this.mDeviceAmbientStateMap).put(bluetoothDevice, new RemoteAmbientState(gainSetting, ((RemoteAmbientState) this.mDeviceAmbientStateMap.getOrDefault(bluetoothDevice, new RemoteAmbientState(Integer.MIN_VALUE, 2))).mute));
            }
        }
        List ambientControls2 = getAmbientControls(bluetoothDevice);
        if (!ambientControls2.isEmpty()) {
            synchronized (this.mDeviceAmbientStateMap) {
                mute = ((AudioInputControl) ambientControls2.getFirst()).getMute();
                ((ArrayMap) this.mDeviceAmbientStateMap).put(bluetoothDevice, new RemoteAmbientState(((RemoteAmbientState) this.mDeviceAmbientStateMap.getOrDefault(bluetoothDevice, new RemoteAmbientState(Integer.MIN_VALUE, 2))).gainSetting, mute));
            }
            i2 = mute;
        }
        return new RemoteAmbientState(gainSetting, i2);
    }

    public final void registerCallback(ListeningExecutorService listeningExecutorService, BluetoothDevice bluetoothDevice) {
        AmbientVolumeUiController ambientVolumeUiController = this.mCallback;
        AmbientCallback ambientCallback = new AmbientCallback();
        ambientCallback.this$0 = this;
        ambientCallback.mDevice = bluetoothDevice;
        ambientCallback.mCallback = ambientVolumeUiController;
        VarHandle.storeStoreFence();
        synchronized (this.mDeviceCallbackMap) {
            ((ArrayMap) this.mDeviceCallbackMap).put(bluetoothDevice, ambientCallback);
        }
        List ambientControls = getAmbientControls(bluetoothDevice);
        AmbientVolumeController$$ExternalSyntheticLambda0 ambientVolumeController$$ExternalSyntheticLambda0 = new AmbientVolumeController$$ExternalSyntheticLambda0();
        ambientVolumeController$$ExternalSyntheticLambda0.f$0 = listeningExecutorService;
        ambientVolumeController$$ExternalSyntheticLambda0.f$1 = ambientCallback;
        VarHandle.storeStoreFence();
        ambientControls.forEach(ambientVolumeController$$ExternalSyntheticLambda0);
    }

    public final void setMuted(BluetoothDevice bluetoothDevice, boolean z) {
        List ambientControls = getAmbientControls(bluetoothDevice);
        AmbientVolumeController$$ExternalSyntheticLambda3 ambientVolumeController$$ExternalSyntheticLambda3 = new AmbientVolumeController$$ExternalSyntheticLambda3();
        ambientVolumeController$$ExternalSyntheticLambda3.f$0 = z;
        VarHandle.storeStoreFence();
        ambientControls.forEach(ambientVolumeController$$ExternalSyntheticLambda3);
    }

    public final void unregisterCallback(BluetoothDevice bluetoothDevice) {
        AmbientCallback ambientCallback;
        synchronized (this.mDeviceCallbackMap) {
            ambientCallback = (AmbientCallback) ((ArrayMap) this.mDeviceCallbackMap).remove(bluetoothDevice);
        }
        if (ambientCallback == null) {
            return;
        }
        List ambientControls = getAmbientControls(bluetoothDevice);
        AmbientVolumeController$$ExternalSyntheticLambda1 ambientVolumeController$$ExternalSyntheticLambda1 = new AmbientVolumeController$$ExternalSyntheticLambda1();
        ambientVolumeController$$ExternalSyntheticLambda1.f$0 = ambientCallback;
        VarHandle.storeStoreFence();
        ambientControls.forEach(ambientVolumeController$$ExternalSyntheticLambda1);
    }
}
