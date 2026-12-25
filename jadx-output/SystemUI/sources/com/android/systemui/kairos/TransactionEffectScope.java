package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameTag;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TransactionEffectScope extends EffectScope, TransactionScope {
    @Override // com.android.systemui.kairos.EffectScope
    /* synthetic */ Deferred async(CoroutineContext coroutineContext, CoroutineStart coroutineStart, NameTag nameTag, Function2 function2);

    @Override // com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue deferredTransactionScope(Function1 function1);

    @Override // com.android.systemui.kairos.EffectScope, com.android.systemui.kairos.HasNetwork
    /* synthetic */ KairosNetwork getKairosNetwork();

    @Override // com.android.systemui.kairos.TransactionScope
    /* synthetic */ Events getNow();

    @Override // com.android.systemui.kairos.EffectScope
    /* bridge */ /* synthetic */ default Job launch(CoroutineContext coroutineContext, CoroutineStart coroutineStart, NameTag nameTag, Function2 function2) {
        return super.launch(coroutineContext, coroutineStart, nameTag, function2);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    /* bridge */ /* synthetic */ default Object sample(State state) {
        return super.sample(state);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue sampleDeferred(State state);

    @Override // com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue sampleDeferred(Transactional transactional);

    @Override // com.android.systemui.kairos.TransactionScope
    /* bridge */ /* synthetic */ default Object sample(Transactional transactional) {
        return super.sample(transactional);
    }
}
