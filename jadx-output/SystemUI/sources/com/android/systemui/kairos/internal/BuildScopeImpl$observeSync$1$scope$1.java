package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.EffectScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.TransactionEffectScope;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.Transactional;
import com.android.systemui.kairos.util.NameTag;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BuildScopeImpl$observeSync$1$scope$1 implements TransactionEffectScope, TransactionScope, EffectScope {
    public /* synthetic */ EvalScope $$delegate_0;
    public /* synthetic */ EffectScope $$delegate_1;

    @Override // com.android.systemui.kairos.TransactionEffectScope, com.android.systemui.kairos.EffectScope
    public final Deferred async(CoroutineContext coroutineContext, CoroutineStart coroutineStart, NameTag nameTag, Function2 function2) {
        return this.$$delegate_1.async(coroutineContext, coroutineStart, nameTag, function2);
    }

    @Override // com.android.systemui.kairos.TransactionEffectScope, com.android.systemui.kairos.TransactionScope
    public final DeferredValue deferredTransactionScope(Function1 function1) {
        return this.$$delegate_0.deferredTransactionScope(function1);
    }

    @Override // com.android.systemui.kairos.TransactionEffectScope, com.android.systemui.kairos.EffectScope, com.android.systemui.kairos.HasNetwork
    public KairosNetwork getKairosNetwork() {
        return this.$$delegate_1.getKairosNetwork();
    }

    @Override // com.android.systemui.kairos.TransactionEffectScope, com.android.systemui.kairos.TransactionScope
    public Events getNow() {
        return this.$$delegate_0.getNow();
    }

    @Override // com.android.systemui.kairos.TransactionEffectScope, com.android.systemui.kairos.EffectScope
    public final Job launch(CoroutineContext coroutineContext, CoroutineStart coroutineStart, NameTag nameTag, Function2 function2) {
        return this.$$delegate_1.launch(coroutineContext, coroutineStart, nameTag, function2);
    }

    @Override // com.android.systemui.kairos.TransactionEffectScope, com.android.systemui.kairos.TransactionScope
    public final Object sample(State state) {
        return this.$$delegate_0.sample(state);
    }

    @Override // com.android.systemui.kairos.TransactionEffectScope, com.android.systemui.kairos.TransactionScope
    public final DeferredValue sampleDeferred(State state) {
        return this.$$delegate_0.sampleDeferred(state);
    }

    @Override // com.android.systemui.kairos.TransactionEffectScope, com.android.systemui.kairos.TransactionScope
    public final Object sample(Transactional transactional) {
        return this.$$delegate_0.sample(transactional);
    }

    @Override // com.android.systemui.kairos.TransactionEffectScope, com.android.systemui.kairos.TransactionScope
    public final DeferredValue sampleDeferred(Transactional transactional) {
        return this.$$delegate_0.sampleDeferred(transactional);
    }
}
