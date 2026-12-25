package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InputNode implements PushNode {
    private final Function1 activate;
    private final AtomicBoolean activated;
    private final Function1 deactivate;
    private final DownstreamSet downstreamSet;
    private final NameData nameData;
    private final TransactionCache transactionCache;

    public InputNode(NameData nameData, Function1 function1, Function1 function12) {
        this.nameData = nameData;
        this.activate = function1;
        this.deactivate = function12;
        TaggingKt.forceInit(nameData);
        this.downstreamSet = new DownstreamSet();
        this.activated = new AtomicBoolean(false);
        this.transactionCache = new TransactionCache();
    }

    private final long getEpoch() {
        return this.transactionCache.getEpoch();
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void addDownstream(Schedulable schedulable) {
        this.downstreamSet.add(schedulable);
    }

    public final void addDownstreamAndActivateIfNeeded(Schedulable schedulable, EvalScope evalScope) {
        boolean zIsEmpty = GraphKt.isEmpty(this.downstreamSet);
        this.downstreamSet.add(schedulable);
        if (!zIsEmpty || this.activated.getAndSet(true)) {
            return;
        }
        this.activate.invoke(evalScope);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void deactivateIfNeeded(EvalScope evalScope) {
        if (GraphKt.isEmpty(this.downstreamSet) && this.activated.getAndSet(false)) {
            this.deactivate.invoke(evalScope);
        }
    }

    public final AtomicBoolean getActivated() {
        return this.activated;
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public DepthTracker getDepthTracker() {
        return GraphKt.getInputTracker();
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    @Override // com.android.systemui.kairos.internal.PushNode, com.android.systemui.kairos.internal.PullNode
    public Object getPushEvent(int i, EvalScope evalScope) {
        return this.transactionCache.getCurrentValue(evalScope);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public boolean hasCurrentValue(int i, EvalScope evalScope) {
        return getEpoch() == evalScope.getEpoch();
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void removeDownstream(Schedulable schedulable) {
        this.downstreamSet.remove(schedulable);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void removeDownstreamAndDeactivateIfNeeded(Schedulable schedulable, EvalScope evalScope) {
        removeDownstream(schedulable);
        deactivateIfNeeded(evalScope);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public void scheduleDeactivationIfNeeded(EvalScope evalScope) {
        if (GraphKt.isEmpty(this.downstreamSet)) {
            evalScope.scheduleDeactivation(this);
        }
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }

    public final void visit(EvalScope evalScope, Object obj) {
        this.transactionCache.put(evalScope, obj);
        if (GraphKt.scheduleAll(0, this.downstreamSet, evalScope)) {
            return;
        }
        evalScope.scheduleDeactivation(this);
    }
}
