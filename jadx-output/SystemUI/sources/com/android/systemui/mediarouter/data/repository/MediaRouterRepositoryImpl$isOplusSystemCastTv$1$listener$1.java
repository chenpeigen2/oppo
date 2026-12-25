package com.android.systemui.mediarouter.data.repository;

import com.oplusos.systemui.common.observer.IObserverListener;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaRouterRepositoryImpl$isOplusSystemCastTv$1$listener$1 implements IObserverListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ MediaRouterRepositoryImpl this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(this.this$0.castController.getIsOplusSystemTvCast()));
    }
}
