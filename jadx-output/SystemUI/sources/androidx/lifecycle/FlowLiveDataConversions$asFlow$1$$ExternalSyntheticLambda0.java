package androidx.lifecycle;

import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FlowLiveDataConversions$asFlow$1$$ExternalSyntheticLambda0 implements Observer {
    public /* synthetic */ ProducerScope f$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f$0.mo11133trySendJP2dKIU(obj);
    }
}
