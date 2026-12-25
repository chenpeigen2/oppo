package com.android.systemui.keyguard.data.quickaffordance;

import androidx.lifecycle.Observer;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MuteQuickAffordanceConfig$asFlow$1$observer$1 implements Observer {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(obj);
    }
}
