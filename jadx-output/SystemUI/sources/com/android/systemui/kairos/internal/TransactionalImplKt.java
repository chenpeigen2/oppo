package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.TransactionalImpl;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TransactionalImplKt {
    public static final <A> Lazy sample(TransactionalImpl transactionalImpl, EvalScope evalScope) {
        if (transactionalImpl instanceof TransactionalImpl.Const) {
            return ((TransactionalImpl.Const) transactionalImpl).getValue();
        }
        if (!(transactionalImpl instanceof TransactionalImpl.Impl)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        TransactionalImpl.Impl impl = (TransactionalImpl.Impl) transactionalImpl;
        TransactionCache cache = impl.getCache();
        TransactionalImplKt$$ExternalSyntheticLambda0 transactionalImplKt$$ExternalSyntheticLambda0 = new TransactionalImplKt$$ExternalSyntheticLambda0(0);
        transactionalImplKt$$ExternalSyntheticLambda0.f$0 = evalScope;
        transactionalImplKt$$ExternalSyntheticLambda0.f$1 = impl;
        VarHandle.storeStoreFence();
        return (Lazy) cache.getOrPut(evalScope, transactionalImplKt$$ExternalSyntheticLambda0);
    }

    public static final <A> TransactionalImpl transactionalImpl(Function1 function1) {
        return new TransactionalImpl.Impl(function1);
    }
}
