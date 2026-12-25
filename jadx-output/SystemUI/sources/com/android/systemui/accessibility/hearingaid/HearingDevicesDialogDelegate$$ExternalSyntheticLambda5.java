package com.android.systemui.accessibility.hearingaid;

import android.content.ContentResolver;
import android.util.ArraySet;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda0;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda1;
import com.android.settingslib.bluetooth.hearingdevices.ui.PresetUiController;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HearingDevicesDialogDelegate f$0;

    public /* synthetic */ HearingDevicesDialogDelegate$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
        switch (i) {
            case 0:
                LocalBluetoothManager localBluetoothManager = hearingDevicesDialogDelegate.mLocalBluetoothManager;
                if (localBluetoothManager != null) {
                    localBluetoothManager.getEventManager().unregisterCallback(hearingDevicesDialogDelegate);
                }
                PresetUiController presetUiController = hearingDevicesDialogDelegate.mPresetUiController;
                if (presetUiController != null) {
                    presetUiController.stop();
                }
                AmbientVolumeUiController ambientVolumeUiController = hearingDevicesDialogDelegate.mAmbientUiController;
                if (ambientVolumeUiController == null || !ambientVolumeUiController.mStarted) {
                    return;
                }
                ambientVolumeUiController.mStarted = false;
                ambientVolumeUiController.mEventManager.unregisterCallback(ambientVolumeUiController);
                HearingDeviceLocalDataManager hearingDeviceLocalDataManager = ambientVolumeUiController.mLocalDataManager;
                synchronized (hearingDeviceLocalDataManager) {
                    if (hearingDeviceLocalDataManager.mIsStarted) {
                        hearingDeviceLocalDataManager.putAmbientVolumeSettings();
                        HearingDeviceLocalDataManager.SettingsObserver settingsObserver = hearingDeviceLocalDataManager.mSettingsObserver;
                        ContentResolver contentResolver = hearingDeviceLocalDataManager.mContext.getContentResolver();
                        settingsObserver.getClass();
                        contentResolver.unregisterContentObserver(settingsObserver);
                        hearingDeviceLocalDataManager.mIsStarted = false;
                    }
                }
                Set set = ambientVolumeUiController.mCachedDevices;
                AmbientVolumeUiController$$ExternalSyntheticLambda0 ambientVolumeUiController$$ExternalSyntheticLambda0 = new AmbientVolumeUiController$$ExternalSyntheticLambda0(4);
                ambientVolumeUiController$$ExternalSyntheticLambda0.f$0 = ambientVolumeUiController;
                VarHandle.storeStoreFence();
                ((ArraySet) set).forEach(ambientVolumeUiController$$ExternalSyntheticLambda0);
                return;
            case 1:
                AmbientVolumeUiController ambientVolumeUiController2 = hearingDevicesDialogDelegate.mAmbientUiController;
                if (ambientVolumeUiController2.mStarted) {
                    return;
                }
                ambientVolumeUiController2.mStarted = true;
                ambientVolumeUiController2.mEventManager.registerCallback(ambientVolumeUiController2);
                HearingDeviceLocalDataManager hearingDeviceLocalDataManager2 = ambientVolumeUiController2.mLocalDataManager;
                synchronized (hearingDeviceLocalDataManager2) {
                    if (!hearingDeviceLocalDataManager2.mIsStarted) {
                        hearingDeviceLocalDataManager2.mIsStarted = true;
                        hearingDeviceLocalDataManager2.getLocalDataFromSettings();
                        HearingDeviceLocalDataManager.SettingsObserver settingsObserver2 = hearingDeviceLocalDataManager2.mSettingsObserver;
                        hearingDeviceLocalDataManager2.mContext.getContentResolver().registerContentObserver(settingsObserver2.mAmbientVolumeUri, false, settingsObserver2, 0);
                    }
                }
                Set set2 = ambientVolumeUiController2.mCachedDevices;
                AmbientVolumeUiController$$ExternalSyntheticLambda0 ambientVolumeUiController$$ExternalSyntheticLambda02 = new AmbientVolumeUiController$$ExternalSyntheticLambda0(5);
                ambientVolumeUiController$$ExternalSyntheticLambda02.f$0 = ambientVolumeUiController2;
                VarHandle.storeStoreFence();
                ((ArraySet) set2).forEach(ambientVolumeUiController$$ExternalSyntheticLambda02);
                AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(4);
                ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = ambientVolumeUiController2;
                VarHandle.storeStoreFence();
                ambientVolumeUiController2.postOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda1);
                return;
            default:
                hearingDevicesDialogDelegate.mPresetUiController.start();
                return;
        }
    }
}
