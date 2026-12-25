package com.oplus.systemui.keyguard.data.quickaffordance;

import android.net.Uri;
import com.android.systemui.common.coroutine.ChannelExt;
import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.utils.Util;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusCameraQuickAffordanceConfig$childrenModeFlow$1$callback$1 implements IObserverListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        ChannelExt channelExt = ChannelExt.INSTANCE;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Uri uri = Util.ROM_UPDATE_CONTENT_URI;
        channelExt.trySendWithFailureLogging(producerScope, Boolean.valueOf(ChildrenModeObserver.getInstance().mIsChildrenMode), "OplusCameraQuickAffordanceConfig", "update childrenModeFlow");
    }
}
