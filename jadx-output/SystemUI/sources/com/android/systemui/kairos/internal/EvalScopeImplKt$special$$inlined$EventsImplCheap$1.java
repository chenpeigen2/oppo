package com.android.systemui.kairos.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EvalScopeImplKt$special$$inlined$EventsImplCheap$1 implements EventsImpl {
    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        AlwaysNode alwaysNode = AlwaysNode.INSTANCE;
        return new ActivationResult(new NodeConnection(alwaysNode, alwaysNode), true);
    }
}
