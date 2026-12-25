package com.android.systemui.kairos.internal;

import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeferScopeImpl implements DeferScope {
    private final ArrayDeque deferrals = new ArrayDeque();

    @Override // com.android.systemui.kairos.internal.DeferScope
    public void deferAction(Function0 function0) {
        this.deferrals.addLast(function0);
    }

    @Override // com.android.systemui.kairos.internal.DeferScope
    public <R> Lazy deferAsync(Function0 function0) {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, function0);
        ArrayDeque arrayDeque = this.deferrals;
        DeferScopeImpl$$ExternalSyntheticLambda0 deferScopeImpl$$ExternalSyntheticLambda0 = new DeferScopeImpl$$ExternalSyntheticLambda0();
        deferScopeImpl$$ExternalSyntheticLambda0.f$0 = lazy;
        VarHandle.storeStoreFence();
        arrayDeque.addLast(deferScopeImpl$$ExternalSyntheticLambda0);
        return lazy;
    }

    public final void drainDeferrals() {
        while (!this.deferrals.isEmpty()) {
            ((Function0) this.deferrals.removeFirst()).invoke();
        }
    }

    public final ArrayDeque getDeferrals() {
        return this.deferrals;
    }
}
