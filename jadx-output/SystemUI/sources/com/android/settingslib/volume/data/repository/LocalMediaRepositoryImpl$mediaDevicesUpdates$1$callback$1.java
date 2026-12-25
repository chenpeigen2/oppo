package com.android.settingslib.volume.data.repository;

import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.MediaDevice;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LocalMediaRepositoryImpl$mediaDevicesUpdates$1$callback$1 implements LocalMediaManager.DeviceCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceAttributesChanged() {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(LocalMediaRepositoryImpl$DevicesUpdate$DeviceAttributesChanged.INSTANCE);
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceListUpdate(List list) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate(list));
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onSelectedDeviceStateChanged(MediaDevice mediaDevice, int i) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(LocalMediaRepositoryImpl$DevicesUpdate$SelectedDeviceStateChanged.INSTANCE);
    }
}
