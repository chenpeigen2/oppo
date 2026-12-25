package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.common.coroutine.ChannelExt;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPictorailQuickAffordanceConfig$pictorialStateModeFlow$1$mPictorialStateWatcher$1 implements PictorialStateWatcher.Observer {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialPreloadViewLoad(boolean z) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, "onPictorialPreloadViewLoad", "OplusPictorailQuickAffordanceConfig", "PictorialPreloadViewLoad");
    }
}
