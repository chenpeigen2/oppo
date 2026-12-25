package com.android.systemui.kairos.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PushNode extends PullNode {
    void addDownstream(Schedulable schedulable);

    void deactivateIfNeeded(EvalScope evalScope);

    DepthTracker getDepthTracker();

    @Override // com.android.systemui.kairos.internal.PullNode
    /* synthetic */ Object getPushEvent(int i, EvalScope evalScope);

    boolean hasCurrentValue(int i, EvalScope evalScope);

    void removeDownstream(Schedulable schedulable);

    void removeDownstreamAndDeactivateIfNeeded(Schedulable schedulable, EvalScope evalScope);

    void scheduleDeactivationIfNeeded(EvalScope evalScope);
}
