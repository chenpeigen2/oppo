package com.android.systemui.kairos;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TransactionScope extends KairosScope {
    <A> DeferredValue deferredTransactionScope(Function1 function1);

    Events getNow();

    default <A> A sample(State state) {
        return (A) sampleDeferred(state).getValue();
    }

    <A> DeferredValue sampleDeferred(State state);

    <A> DeferredValue sampleDeferred(Transactional transactional);

    default <A> A sample(Transactional transactional) {
        return (A) sampleDeferred(transactional).getValue();
    }
}
