package com.android.systemui.keyguard.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeTransitionCallback;
import com.android.systemui.keyguard.shared.model.DozeTransitionModel;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardRepositoryImpl$dozeTransitionModel$1$callback$1 implements DozeTransitionCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ KeyguardRepositoryImpl this$0;

    @Override // com.android.systemui.doze.DozeTransitionCallback
    public final void onDozeTransition(DozeMachine.State state, DozeMachine.State state2) {
        ChannelExt channelExt = ChannelExt.INSTANCE;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        this.this$0.getClass();
        channelExt.trySendWithFailureLogging(producerScope, new DozeTransitionModel(KeyguardRepositoryImpl.dozeMachineStateToModel(state), KeyguardRepositoryImpl.dozeMachineStateToModel(state2)), "KeyguardRepositoryImpl", "doze transition model");
    }
}
