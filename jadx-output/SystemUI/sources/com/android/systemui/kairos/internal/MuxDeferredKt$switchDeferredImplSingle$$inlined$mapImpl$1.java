package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MuxDeferredKt$switchDeferredImplSingle$$inlined$mapImpl$1 implements EventsImpl {
    public final /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ EventsImpl $switchDeferredImpl$inlined;

    public MuxDeferredKt$switchDeferredImplSingle$$inlined$mapImpl$1(EventsImpl eventsImpl, NameData nameData) {
        this.$nameData$inlined = nameData;
        this.$switchDeferredImpl$inlined = eventsImpl;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        ActivationResult activationResultActivate = this.$switchDeferredImpl$inlined.activate(evalScope, schedulable);
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
        return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent1.getDirectUpstream(), MuxDeferredKt$mergeNodes$4$1.INSTANCE$2), nodeConnectionComponent1.getSchedulerUpstream()), activationResultActivate.needsEval);
    }
}
