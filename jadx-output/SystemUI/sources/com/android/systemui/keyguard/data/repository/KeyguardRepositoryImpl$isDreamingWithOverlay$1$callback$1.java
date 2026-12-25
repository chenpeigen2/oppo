package com.android.systemui.keyguard.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.dreams.DreamOverlayCallbackController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardRepositoryImpl$isDreamingWithOverlay$1$callback$1 implements DreamOverlayCallbackController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.dreams.DreamOverlayCallbackController.Callback
    public final void onStartDream() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Boolean.TRUE, "KeyguardRepositoryImpl", "updated isDreamingWithOverlay");
    }

    @Override // com.android.systemui.dreams.DreamOverlayCallbackController.Callback
    public final void onWakeUp() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Boolean.FALSE, "KeyguardRepositoryImpl", "updated isDreamingWithOverlay");
    }
}
