package com.android.systemui.kairos.internal;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class EventsImplKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.EventsImplKt$EventsImplCheap$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements EventsImpl {
        public /* synthetic */ Function2 $cheap;

        @Override // com.android.systemui.kairos.internal.EventsImpl
        public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
            return (ActivationResult) this.$cheap.invoke(evalScope, schedulable);
        }
    }

    public static final <A> EventsImpl EventsImplCheap(Function2 function2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$cheap = function2;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final <A> DepthTracker getDepthTracker(NodeConnection nodeConnection) {
        return nodeConnection.getSchedulerUpstream().getDepthTracker();
    }

    public static final <A> A getPushEvent(NodeConnection nodeConnection, int i, EvalScope evalScope) {
        return (A) nodeConnection.getDirectUpstream().getPushEvent(i, evalScope);
    }

    public static final <A> void removeDownstream(NodeConnection nodeConnection, Schedulable schedulable) {
        nodeConnection.getSchedulerUpstream().removeDownstream(schedulable);
    }

    public static final <A> void removeDownstreamAndDeactivateIfNeeded(NodeConnection nodeConnection, Schedulable schedulable, EvalScope evalScope) {
        nodeConnection.getSchedulerUpstream().removeDownstreamAndDeactivateIfNeeded(schedulable, evalScope);
    }

    public static final <A> void scheduleDeactivationIfNeeded(NodeConnection nodeConnection, EvalScope evalScope) {
        nodeConnection.getSchedulerUpstream().scheduleDeactivationIfNeeded(evalScope);
    }
}
