package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.Transactional;
import kotlin.Lazy;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface EvalScope extends NetworkScope, DeferScope, TransactionScope {
    /* synthetic */ void deferAction(Function0 function0);

    /* synthetic */ Lazy deferAsync(Function0 function0);

    /* synthetic */ DeferredValue deferredTransactionScope(Function1 function1);

    @Override // com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ Scheduler getCompactor();

    @Override // com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ long getEpoch();

    @Override // com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ Network getNetwork();

    @Override // com.android.systemui.kairos.internal.NetworkScope, com.android.systemui.kairos.internal.InitScope
    /* synthetic */ Object getNetworkId();

    /* synthetic */ Events getNow();

    @Override // com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ Scheduler getScheduler();

    @Override // com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ TransactionStore getTransactionStore();

    /* bridge */ /* synthetic */ default Object sample(State state) {
        return super.sample(state);
    }

    /* synthetic */ DeferredValue sampleDeferred(State state);

    /* synthetic */ DeferredValue sampleDeferred(Transactional transactional);

    @Override // com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ void scheduleDeactivation(Output output);

    @Override // com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ void scheduleDeactivation(PushNode pushNode);

    @Override // com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ void scheduleDispatchedOutput(ContinuationInterceptor continuationInterceptor, Function0 function0);

    @Override // com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ void scheduleMuxMover(MuxDeferredNode muxDeferredNode);

    @Override // com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ void scheduleOutput(Output output);

    /* bridge */ /* synthetic */ default Object sample(Transactional transactional) {
        return super.sample(transactional);
    }
}
