package com.oplus.systemui.keyguard;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardBottomAreaController$updateCameraFlow$1$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStartedWakingUp() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, "onStartedWakingUp", OplusKeyguardBottomAreaControllerEx.TAG, "updateCameraFlow");
    }
}
