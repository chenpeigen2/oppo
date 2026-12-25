package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.util.NameData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EvalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public /* synthetic */ Events $switchOff$inlined;
    public /* synthetic */ StateImplKt$distinctChanges$newValues$1 $transform$inlined;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        ActivationResult activationResultActivate = ((EventsImpl) EventsKt.getInit(this.$switchOff$inlined).connect(evalScope)).activate(evalScope, schedulable);
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
        return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent1.getDirectUpstream(), this.$transform$inlined), nodeConnectionComponent1.getSchedulerUpstream()), activationResultActivate.needsEval);
    }
}
