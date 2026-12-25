package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxPromptKt;
import com.android.systemui.kairos.util.NameData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StateImplKt$flattenStateImpl$$inlined$switchPromptImplSingle$1 implements EventsImpl {
    public /* synthetic */ StateImplKt$mapStateImpl$$inlined$mapImpl$1 $innerChanges$inlined;
    public /* synthetic */ NameData $nameData$inlined;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        ActivationResult activationResultActivate = this.$innerChanges$inlined.activate(evalScope, schedulable);
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
        return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent1.getDirectUpstream(), MuxPromptKt.AnonymousClass2.INSTANCE$1), nodeConnectionComponent1.getSchedulerUpstream()), activationResultActivate.needsEval);
    }
}
