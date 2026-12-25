package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import com.android.systemui.statusbar.policy.DeviceControlsController;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceControlsAutoAddable$autoAddSignal$1$callback$1 implements DeviceControlsController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceControlsAutoAddable this$0;

    @Override // com.android.systemui.statusbar.policy.DeviceControlsController.Callback
    public final void onControlsUpdate(Integer num) {
        DeviceControlsAutoAddable deviceControlsAutoAddable = this.this$0;
        if (num != null) {
            this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(new AutoAddSignal.Add(deviceControlsAutoAddable.spec, num.intValue(), 4));
        }
        ((DeviceControlsControllerImpl) deviceControlsAutoAddable.deviceControlsController).removeCallback();
    }
}
