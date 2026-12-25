package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.Transactional;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EvalScopeImpl implements EvalScope, NetworkScope, DeferScope, TransactionScope {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final /* synthetic */ NetworkScope $$delegate_0;
    public final /* synthetic */ DeferScope $$delegate_1;
    private final Lazy now$delegate;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(EvalScopeImpl.class, "result");
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference0Impl};
    }

    public EvalScopeImpl(NetworkScope networkScope, DeferScope deferScope) {
        this.$$delegate_0 = networkScope;
        this.$$delegate_1 = deferScope;
        EvalScopeImpl$$ExternalSyntheticLambda1 evalScopeImpl$$ExternalSyntheticLambda1 = new EvalScopeImpl$$ExternalSyntheticLambda1(0);
        evalScopeImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.now$delegate = LazyKt__LazyJVMKt.lazy(evalScopeImpl$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.DeferScope
    public void deferAction(Function0 function0) {
        this.$$delegate_1.deferAction(function0);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.DeferScope
    public <R> Lazy deferAsync(Function0 function0) {
        return this.$$delegate_1.deferAsync(function0);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <R> DeferredValue deferredTransactionScope(Function1 function1) {
        EvalScopeImpl$$ExternalSyntheticLambda0 evalScopeImpl$$ExternalSyntheticLambda0 = new EvalScopeImpl$$ExternalSyntheticLambda0(0);
        evalScopeImpl$$ExternalSyntheticLambda0.f$0 = function1;
        evalScopeImpl$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return new DeferredValue(deferAsync(evalScopeImpl$$ExternalSyntheticLambda0));
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public Scheduler getCompactor() {
        return this.$$delegate_0.getCompactor();
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public long getEpoch() {
        return this.$$delegate_0.getEpoch();
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public Network getNetwork() {
        return this.$$delegate_0.getNetwork();
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope, com.android.systemui.kairos.internal.InitScope
    public Object getNetworkId() {
        return this.$$delegate_0.getNetworkId();
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public Events getNow() {
        return (Events) this.now$delegate.getValue();
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public Scheduler getScheduler() {
        return this.$$delegate_0.getScheduler();
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public TransactionStore getTransactionStore() {
        return this.$$delegate_0.getTransactionStore();
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> A sample(State state) {
        return (A) super.sample(state);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> DeferredValue sampleDeferred(Transactional transactional) {
        EvalScopeImpl$$ExternalSyntheticLambda0 evalScopeImpl$$ExternalSyntheticLambda0 = new EvalScopeImpl$$ExternalSyntheticLambda0(1);
        evalScopeImpl$$ExternalSyntheticLambda0.f$1 = this;
        evalScopeImpl$$ExternalSyntheticLambda0.f$0 = transactional;
        VarHandle.storeStoreFence();
        return new DeferredValue(deferAsync(evalScopeImpl$$ExternalSyntheticLambda0));
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDeactivation(Output output) {
        this.$$delegate_0.scheduleDeactivation(output);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDispatchedOutput(ContinuationInterceptor continuationInterceptor, Function0 function0) {
        this.$$delegate_0.scheduleDispatchedOutput(continuationInterceptor, function0);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleMuxMover(MuxDeferredNode muxDeferredNode) {
        this.$$delegate_0.scheduleMuxMover(muxDeferredNode);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleOutput(Output output) {
        this.$$delegate_0.scheduleOutput(output);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> A sample(Transactional transactional) {
        return (A) super.sample(transactional);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDeactivation(PushNode pushNode) {
        this.$$delegate_0.scheduleDeactivation(pushNode);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> DeferredValue sampleDeferred(State state) {
        EvalScopeImpl$$ExternalSyntheticLambda0 evalScopeImpl$$ExternalSyntheticLambda0 = new EvalScopeImpl$$ExternalSyntheticLambda0(2);
        evalScopeImpl$$ExternalSyntheticLambda0.f$0 = state;
        evalScopeImpl$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return new DeferredValue(deferAsync(evalScopeImpl$$ExternalSyntheticLambda0));
    }
}
