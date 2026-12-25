package com.android.systemui.kairos.internal;

import kotlin.coroutines.ContinuationInterceptor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface NetworkScope extends InitScope {
    Scheduler getCompactor();

    long getEpoch();

    Network getNetwork();

    @Override // com.android.systemui.kairos.internal.InitScope
    /* synthetic */ Object getNetworkId();

    Scheduler getScheduler();

    TransactionStore getTransactionStore();

    void scheduleDeactivation(Output output);

    void scheduleDeactivation(PushNode pushNode);

    void scheduleDispatchedOutput(ContinuationInterceptor continuationInterceptor, Function0 function0);

    void scheduleMuxMover(MuxDeferredNode muxDeferredNode);

    void scheduleOutput(Output output);
}
