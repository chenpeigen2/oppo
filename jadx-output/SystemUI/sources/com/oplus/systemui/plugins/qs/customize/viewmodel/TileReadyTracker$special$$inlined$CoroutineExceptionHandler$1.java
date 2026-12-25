package com.oplus.systemui.plugins.qs.customize.viewmodel;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileReadyTracker$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ TileReadyTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileReadyTracker$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key, TileReadyTracker tileReadyTracker) {
        super(key);
        this.this$0 = tileReadyTracker;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        TileReadyTracker.access$cancelTracking(this.this$0, th, "CoroutineException: " + th.getMessage());
    }
}
