package com.android.systemui.demomode;

import android.os.Bundle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DemoModeController$demoFlowForCommand$1$callback$1 implements DemoMode {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ String $command;

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.$command);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(String str, Bundle bundle) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(bundle);
    }
}
