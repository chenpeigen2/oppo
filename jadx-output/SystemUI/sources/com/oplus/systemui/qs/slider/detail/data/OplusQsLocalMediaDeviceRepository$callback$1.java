package com.oplus.systemui.qs.slider.detail.data;

import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.MediaDevice;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsLocalMediaDeviceRepository$callback$1 implements LocalMediaManager.DeviceCallback {
    public /* synthetic */ OplusQsLocalMediaDeviceRepository this$0;

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceAttributesChanged() {
        this.this$0.updateMediaDevice();
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceListUpdate(List list) {
        this.this$0.updateMediaDevice();
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onSelectedDeviceStateChanged(MediaDevice mediaDevice, int i) {
        this.this$0.updateMediaDevice();
    }
}
