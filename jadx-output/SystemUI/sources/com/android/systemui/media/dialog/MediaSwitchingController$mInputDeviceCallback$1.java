package com.android.systemui.media.dialog;

import com.android.settingslib.media.InputRouteManager;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaSwitchingController$mInputDeviceCallback$1 implements InputRouteManager.InputDeviceCallback {
    public /* synthetic */ MediaSwitchingController this$0;

    @Override // com.android.settingslib.media.InputRouteManager.InputDeviceCallback
    public final void onInputDeviceListUpdated(List list) {
        Object obj = this.this$0.mInputMediaDevicesLock;
        MediaSwitchingController mediaSwitchingController = this.this$0;
        synchronized (obj) {
            mediaSwitchingController.buildInputMediaItems(list);
            mediaSwitchingController.getMCallback().onDeviceListChanged();
        }
    }
}
