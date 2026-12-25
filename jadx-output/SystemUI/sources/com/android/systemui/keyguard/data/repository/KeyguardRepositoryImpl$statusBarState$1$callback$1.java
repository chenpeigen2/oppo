package com.android.systemui.keyguard.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardRepositoryImpl$statusBarState$1$callback$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ KeyguardRepositoryImpl this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        ChannelExt channelExt = ChannelExt.INSTANCE;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        this.this$0.getClass();
        channelExt.trySendWithFailureLogging(producerScope, KeyguardRepositoryImpl.statusBarStateIntToObject(i), "KeyguardRepositoryImpl", "state");
    }
}
