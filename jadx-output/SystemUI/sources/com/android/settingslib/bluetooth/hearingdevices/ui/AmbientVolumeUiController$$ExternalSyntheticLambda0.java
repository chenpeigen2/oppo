package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.utils.ThreadUtils;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientVolumeUiController f$0;

    public /* synthetic */ AmbientVolumeUiController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        switch (i) {
            case 0:
                CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
                cachedBluetoothDevice.unregisterCallback(ambientVolumeUiController);
                ambientVolumeUiController.mVolumeController.unregisterCallback(cachedBluetoothDevice.getDevice());
                break;
            case 1:
                CachedBluetoothDevice cachedBluetoothDevice2 = (CachedBluetoothDevice) obj;
                cachedBluetoothDevice2.registerCallback(ThreadUtils.getBackgroundExecutor(), ambientVolumeUiController);
                ambientVolumeUiController.mVolumeController.registerCallback(ThreadUtils.getBackgroundExecutor(), cachedBluetoothDevice2.getDevice());
                break;
            case 2:
                ambientVolumeUiController.mVolumeController.setMuted((BluetoothDevice) obj, false);
                break;
            case 3:
                ambientVolumeUiController.mVolumeController.registerCallback(ThreadUtils.getBackgroundExecutor(), ((CachedBluetoothDevice) obj).getDevice());
                break;
            case 4:
                CachedBluetoothDevice cachedBluetoothDevice3 = (CachedBluetoothDevice) obj;
                ambientVolumeUiController.getClass();
                cachedBluetoothDevice3.unregisterCallback(ambientVolumeUiController);
                ambientVolumeUiController.mVolumeController.unregisterCallback(cachedBluetoothDevice3.getDevice());
                break;
            default:
                CachedBluetoothDevice cachedBluetoothDevice4 = (CachedBluetoothDevice) obj;
                ambientVolumeUiController.getClass();
                cachedBluetoothDevice4.registerCallback(ThreadUtils.getBackgroundExecutor(), ambientVolumeUiController);
                ambientVolumeUiController.mVolumeController.registerCallback(ThreadUtils.getBackgroundExecutor(), cachedBluetoothDevice4.getDevice());
                break;
        }
    }
}
