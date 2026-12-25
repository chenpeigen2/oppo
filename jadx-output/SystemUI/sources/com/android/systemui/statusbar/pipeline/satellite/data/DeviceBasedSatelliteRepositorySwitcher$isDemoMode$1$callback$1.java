package com.android.systemui.statusbar.pipeline.satellite.data;

import android.os.Bundle;
import com.android.systemui.demomode.DemoMode;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceBasedSatelliteRepositorySwitcher$isDemoMode$1$callback$1 implements DemoMode {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ DeviceBasedSatelliteRepositorySwitcher this$0;

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(String str, Bundle bundle) {
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        this.this$0.demoImpl.stopProcessingCommands();
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.FALSE);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        this.this$0.demoImpl.startProcessingCommands();
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.TRUE);
    }
}
