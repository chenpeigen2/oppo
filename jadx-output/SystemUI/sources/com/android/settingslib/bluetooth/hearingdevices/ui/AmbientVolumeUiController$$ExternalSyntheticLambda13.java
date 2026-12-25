package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda13 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientVolumeUiController f$0;
    public /* synthetic */ AtomicBoolean f$1;

    public /* synthetic */ AmbientVolumeUiController$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                AmbientVolumeUiController ambientVolumeUiController = this.f$0;
                AtomicBoolean atomicBoolean = this.f$1;
                Integer num = (Integer) obj;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj2;
                AmbientVolumeLayout ambientVolumeLayout = (AmbientVolumeLayout) ambientVolumeUiController.mAmbientLayout;
                if (ambientVolumeLayout.getSliderMuteState(num.intValue()) == 1) {
                    ambientVolumeLayout.setSliderMuteState(num.intValue(), 0);
                    ambientVolumeUiController.mVolumeController.setMuted(bluetoothDevice, false);
                    atomicBoolean.set(true);
                    break;
                }
                break;
            default:
                AmbientVolumeUiController ambientVolumeUiController2 = this.f$0;
                AtomicBoolean atomicBoolean2 = this.f$1;
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) obj2;
                HearingDeviceLocalDataManager hearingDeviceLocalDataManager = ambientVolumeUiController2.mLocalDataManager;
                AmbientVolumeLayout ambientVolumeLayout2 = (AmbientVolumeLayout) ambientVolumeUiController2.mAmbientLayout;
                if (ambientVolumeLayout2.getSliderMuteState(((Integer) obj).intValue()) == 0) {
                    HearingDeviceLocalDataManager.Data data = hearingDeviceLocalDataManager.get(bluetoothDevice2);
                    int i = ambientVolumeLayout2.mExpanded ? data.ambient : data.groupAmbient;
                    AmbientVolumeUiController$$ExternalSyntheticLambda20 ambientVolumeUiController$$ExternalSyntheticLambda20 = new AmbientVolumeUiController$$ExternalSyntheticLambda20(0);
                    ambientVolumeUiController$$ExternalSyntheticLambda20.f$0 = ambientVolumeUiController2;
                    ambientVolumeUiController$$ExternalSyntheticLambda20.f$1 = bluetoothDevice2;
                    ambientVolumeUiController$$ExternalSyntheticLambda20.f$2 = i;
                    VarHandle.storeStoreFence();
                    if (atomicBoolean2.get()) {
                        ambientVolumeUiController2.postDelayedOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda20, 1000L);
                    } else {
                        ambientVolumeUiController$$ExternalSyntheticLambda20.run();
                    }
                }
                hearingDeviceLocalDataManager.updateAmbientControlExpanded(bluetoothDevice2, ambientVolumeLayout2.mExpanded);
                break;
        }
    }
}
