package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.util.NameData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $turnOn$inlined;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1) this.$turnOn$inlined).activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent1.getDirectUpstream(), MuxDeferredKt$mergeNodes$4$1.INSTANCE$3), nodeConnectionComponent1.getSchedulerUpstream()), activationResultActivate.needsEval);
            default:
                ActivationResult activationResultActivate2 = ((EventsImpl) EventsKt.getInit((Events) this.$turnOn$inlined).connect(evalScope)).activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent12 = activationResultActivate2.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent12.getDirectUpstream(), MuxDeferredKt$mergeNodes$4$1.INSTANCE$3), nodeConnectionComponent12.getSchedulerUpstream()), activationResultActivate2.needsEval);
        }
    }
}
