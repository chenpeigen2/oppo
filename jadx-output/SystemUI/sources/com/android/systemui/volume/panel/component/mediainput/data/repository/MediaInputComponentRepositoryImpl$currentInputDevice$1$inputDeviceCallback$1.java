package com.android.systemui.volume.panel.component.mediainput.data.repository;

import com.android.settingslib.media.InputRouteManager;
import com.android.settingslib.media.MediaDevice;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1 implements InputRouteManager.InputDeviceCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.settingslib.media.InputRouteManager.InputDeviceCallback
    public final void onInputDeviceListUpdated(List list) {
        Object next;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            MediaDevice mediaDevice = (MediaDevice) next;
            if (mediaDevice != null && mediaDevice.isSelected()) {
                break;
            }
        }
        producerScope.mo11133trySendJP2dKIU(next);
    }
}
