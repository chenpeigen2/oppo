package com.android.systemui.kairos.internal;

import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlwaysNode implements PushNode {
    public static final AlwaysNode INSTANCE = new AlwaysNode();

    @Override // com.android.systemui.kairos.internal.PushNode
    public void addDownstream(Schedulable schedulable) {
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void deactivateIfNeeded(EvalScope evalScope) {
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof AlwaysNode);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public DepthTracker getDepthTracker() {
        return GraphKt.getInputTracker();
    }

    @Override // com.android.systemui.kairos.internal.PushNode, com.android.systemui.kairos.internal.PullNode
    public final /* bridge */ /* synthetic */ Object getPushEvent(int i, EvalScope evalScope) {
        m5822getPushEvent(i, evalScope);
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public boolean hasCurrentValue(int i, EvalScope evalScope) {
        return true;
    }

    public final int hashCode() {
        return 1518855222;
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void removeDownstream(Schedulable schedulable) {
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void removeDownstreamAndDeactivateIfNeeded(Schedulable schedulable, EvalScope evalScope) {
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void scheduleDeactivationIfNeeded(EvalScope evalScope) {
    }

    public String toString() {
        return "AlwaysNode";
    }

    /* renamed from: getPushEvent, reason: collision with other method in class */
    public void m5822getPushEvent(int i, EvalScope evalScope) {
    }
}
