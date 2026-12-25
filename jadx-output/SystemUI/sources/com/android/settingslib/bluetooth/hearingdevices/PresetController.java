package com.android.settingslib.bluetooth.hearingdevices;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHapClient;
import android.bluetooth.BluetoothHapPresetInfo;
import android.util.Log;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.HapClientProfile;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import com.android.settingslib.bluetooth.hearingdevices.ui.PresetUiController;
import com.android.settingslib.utils.ThreadUtils;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PresetController implements LocalBluetoothProfileManager.ServiceListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PresetController";
    private final PresetControlCallback controlCallback;
    private final HapClientProfile hapClientProfile;
    private final LocalBluetoothProfileManager profileManager;
    private final PresetCallback remoteCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PresetCallback implements BluetoothHapClient.Callback {
        private final PresetControlCallback callback;

        public PresetCallback(PresetControlCallback presetControlCallback) {
            this.callback = presetControlCallback;
        }

        public void onPresetInfoChanged(BluetoothDevice bluetoothDevice, List<BluetoothHapPresetInfo> list, int i) {
            Log.d(PresetController.TAG, "onPresetInfoChanged, device=" + bluetoothDevice + ", reason=" + i);
            for (BluetoothHapPresetInfo bluetoothHapPresetInfo : list) {
                Log.d(PresetController.TAG, "    preset " + bluetoothHapPresetInfo.getIndex() + "=" + bluetoothHapPresetInfo.getName());
            }
            this.callback.onPresetInfoChangedFromRemote(bluetoothDevice, list);
        }

        public void onPresetSelected(BluetoothDevice bluetoothDevice, int i, int i2) {
            StringBuilder sb = new StringBuilder("onPresetSelected, device=");
            sb.append(bluetoothDevice);
            sb.append(", presetIndex=");
            sb.append(i);
            sb.append(", reason=");
            Fragment$5$$ExternalSyntheticOutline0.m(i2, PresetController.TAG, sb);
            this.callback.onPresetChangedFromRemote(bluetoothDevice, i);
        }

        public void onPresetSelectionFailed(BluetoothDevice bluetoothDevice, int i) {
            Log.w(PresetController.TAG, "onPresetSelectionFailed, device=" + bluetoothDevice);
            ((PresetUiController) this.callback).onCommandFailedFromRemote();
        }

        public final void onPresetSelectionForGroupFailed(int i, int i2) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "onPresetSelectionForGroupFailed, hapGroupId=", PresetController.TAG);
            ((PresetUiController) this.callback).onPresetGroupSelectionFailedFromRemote(i);
        }

        public void onSetPresetNameFailed(BluetoothDevice bluetoothDevice, int i) {
            Log.w(PresetController.TAG, "onSetPresetNameFailed, device=" + bluetoothDevice);
            ((PresetUiController) this.callback).onCommandFailedFromRemote();
        }

        public final void onSetPresetNameForGroupFailed(int i, int i2) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "onSetPresetNameForGroupFailed, hapGroupId=", PresetController.TAG);
            ((PresetUiController) this.callback).onCommandFailedFromRemote();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PresetControlCallback {
        void onPresetChangedFromRemote(BluetoothDevice bluetoothDevice, int i);

        void onPresetInfoChangedFromRemote(BluetoothDevice bluetoothDevice, List<BluetoothHapPresetInfo> list);
    }

    public PresetController(LocalBluetoothProfileManager localBluetoothProfileManager, PresetControlCallback presetControlCallback) {
        this.profileManager = localBluetoothProfileManager;
        this.controlCallback = presetControlCallback;
        HapClientProfile hapClientProfile = localBluetoothProfileManager.getHapClientProfile();
        this.hapClientProfile = hapClientProfile;
        this.remoteCallback = new PresetCallback(presetControlCallback);
        if (hapClientProfile == null || hapClientProfile.mIsProfileReady) {
            return;
        }
        ((CopyOnWriteArrayList) localBluetoothProfileManager.mServiceListeners).add(this);
    }

    public final int getActivePreset(BluetoothDevice bluetoothDevice) {
        HapClientProfile hapClientProfile = this.hapClientProfile;
        if (hapClientProfile == null) {
            return 0;
        }
        BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
        if (bluetoothHapClient != null) {
            return bluetoothHapClient.getActivePresetIndex(bluetoothDevice);
        }
        Log.w("HapClientProfile", "Proxy not attached to service. Cannot get active preset index.");
        return 0;
    }

    public final int getHapGroupId(BluetoothDevice bluetoothDevice) {
        HapClientProfile hapClientProfile = this.hapClientProfile;
        if (hapClientProfile == null) {
            return -1;
        }
        BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
        if (bluetoothHapClient != null) {
            return bluetoothHapClient.getHapGroup(bluetoothDevice);
        }
        Log.w("HapClientProfile", "Proxy not attached to service. Cannot get hap group.");
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<android.bluetooth.BluetoothHapPresetInfo> getPresetInfos(android.bluetooth.BluetoothDevice r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L7
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            return r2
        L7:
            com.android.settingslib.bluetooth.HapClientProfile r2 = r2.hapClientProfile
            if (r2 == 0) goto L4e
            android.bluetooth.BluetoothHapClient r2 = r2.mService
            if (r2 != 0) goto L1c
            java.lang.String r2 = "HapClientProfile"
            java.lang.String r3 = "Proxy not attached to service. Cannot get all preset info."
            android.util.Log.w(r2, r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            goto L20
        L1c:
            java.util.List r2 = r2.getAllPresetInfo(r3)
        L20:
            if (r2 == 0) goto L4e
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L2d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r0 = r2.next()
            r1 = r0
            android.bluetooth.BluetoothHapPresetInfo r1 = (android.bluetooth.BluetoothHapPresetInfo) r1
            boolean r1 = r1.isAvailable()
            if (r1 == 0) goto L2d
            r3.add(r0)
            goto L2d
        L44:
            com.android.settingslib.bluetooth.hearingdevices.PresetController$getPresetInfos$$inlined$sortedBy$1 r2 = new com.android.settingslib.bluetooth.hearingdevices.PresetController$getPresetInfos$$inlined$sortedBy$1
            r2.<init>()
            java.util.List r2 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r3, r2)
            goto L4f
        L4e:
            r2 = 0
        L4f:
            if (r2 != 0) goto L55
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
        L55:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.hearingdevices.PresetController.getPresetInfos(android.bluetooth.BluetoothDevice):java.util.List");
    }

    public final boolean isConnectedToHap(BluetoothDevice bluetoothDevice) {
        HapClientProfile hapClientProfile = this.hapClientProfile;
        return hapClientProfile != null && hapClientProfile.getConnectionStatus(bluetoothDevice) == 2;
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceConnected() {
        HapClientProfile hapClientProfile = this.hapClientProfile;
        if (hapClientProfile == null || !hapClientProfile.mIsProfileReady) {
            return;
        }
        ((CopyOnWriteArrayList) this.profileManager.mServiceListeners).remove(this);
        registerCallback(ThreadUtils.getBackgroundExecutor());
        ((PresetUiController) this.controlCallback).refresh();
    }

    @Override // com.android.settingslib.bluetooth.LocalBluetoothProfileManager.ServiceListener
    public final void onServiceDisconnected() {
    }

    public final void registerCallback(Executor executor) {
        try {
            HapClientProfile hapClientProfile = this.hapClientProfile;
            if (hapClientProfile != null) {
                PresetCallback presetCallback = this.remoteCallback;
                BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
                if (bluetoothHapClient == null) {
                    Log.w("HapClientProfile", "Proxy not attached to service. Cannot register callback.");
                } else {
                    bluetoothHapClient.registerCallback(executor, presetCallback);
                }
            }
        } catch (IllegalArgumentException e) {
            Log.i(TAG, "Skip registering the callback, " + e.getMessage());
        }
    }

    public final void selectPreset(BluetoothDevice bluetoothDevice, int i) {
        Log.d(TAG, "selectPreset, presetIndex=" + i + ", device=" + bluetoothDevice);
        if (!bluetoothDevice.isConnected()) {
            Log.w(TAG, "selectPreset ignored, device is not connected. device=" + bluetoothDevice);
            return;
        }
        HapClientProfile hapClientProfile = this.hapClientProfile;
        if (hapClientProfile != null) {
            BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
            if (bluetoothHapClient == null) {
                Log.w("HapClientProfile", "Proxy not attached to service. Cannot select preset.");
            } else {
                bluetoothHapClient.selectPreset(bluetoothDevice, i);
            }
        }
    }

    public final void selectPresetForGroup(int i, int i2) {
        ExifInterface$$ExternalSyntheticOutline1.m("selectPresetForGroup, presetIndex=", i2, i, ", groupId=", TAG);
        HapClientProfile hapClientProfile = this.hapClientProfile;
        if (hapClientProfile != null) {
            BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
            if (bluetoothHapClient == null) {
                Log.w("HapClientProfile", "Proxy not attached to service. Cannot select preset for group.");
            } else {
                bluetoothHapClient.selectPresetForGroup(i, i2);
            }
        }
    }

    public final boolean supportsSynchronizedPresets(BluetoothDevice bluetoothDevice) {
        BluetoothHapClient bluetoothHapClient;
        HapClientProfile hapClientProfile = this.hapClientProfile;
        if (hapClientProfile == null || (bluetoothHapClient = hapClientProfile.mService) == null) {
            return false;
        }
        return bluetoothHapClient.supportsSynchronizedPresets(bluetoothDevice);
    }

    public final void unregisterCallback() {
        try {
            HapClientProfile hapClientProfile = this.hapClientProfile;
            if (hapClientProfile != null) {
                PresetCallback presetCallback = this.remoteCallback;
                BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
                if (bluetoothHapClient == null) {
                    Log.w("HapClientProfile", "Proxy not attached to service. Cannot unregister callback.");
                } else {
                    bluetoothHapClient.unregisterCallback(presetCallback);
                }
            }
        } catch (IllegalArgumentException e) {
            MotionLayout$$ExternalSyntheticOutline0.m("Cannot unregister callback, ", e.getMessage(), TAG);
        }
    }
}
