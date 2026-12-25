package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IncrementalImplKt$calmUpdates$$inlined$mapImpl$1 implements EventsImpl {
    public final /* synthetic */ EventsImpl $calm$inlined;
    public final /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(NameData nameData, EventsImpl eventsImpl, int i) {
        this.$r8$classId = i;
        this.$nameData$inlined = nameData;
        this.$calm$inlined = eventsImpl;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        int i = this.$r8$classId;
        NameData nameData = this.$nameData$inlined;
        EventsImpl eventsImpl = this.$calm$inlined;
        switch (i) {
            case 0:
                ActivationResult activationResultActivate = eventsImpl.activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
                return new ActivationResult(new NodeConnection(new MapNode(nameData, nodeConnectionComponent1.getDirectUpstream(), IncrementalImplKt$calmUpdates$changes$2.INSTANCE), nodeConnectionComponent1.getSchedulerUpstream()), activationResultActivate.needsEval);
            default:
                ActivationResult activationResultActivate2 = eventsImpl.activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent12 = activationResultActivate2.component1();
                return new ActivationResult(new NodeConnection(new MapNode(nameData, nodeConnectionComponent12.getDirectUpstream(), IncrementalImplKt$calmUpdates$changes$2.INSTANCE$1), nodeConnectionComponent12.getSchedulerUpstream()), activationResultActivate2.needsEval);
        }
    }
}
