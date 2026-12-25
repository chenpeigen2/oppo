package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StateImplKt$mapStateImpl$$inlined$mapImpl$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $stateImpl$inlined;
    public /* synthetic */ Function3 $transform$inlined;

    public /* synthetic */ StateImplKt$mapStateImpl$$inlined$mapImpl$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((StateImpl) ((Function1) this.$stateImpl$inlined).invoke(evalScope)).getChanges().activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent1.getDirectUpstream(), (StateImplKt$$ExternalSyntheticLambda12) this.$transform$inlined), nodeConnectionComponent1.getSchedulerUpstream()), activationResultActivate.needsEval);
            case 1:
                ActivationResult activationResultActivate2 = ((MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1) this.$stateImpl$inlined).activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent12 = activationResultActivate2.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent12.getDirectUpstream(), (StateImplKt$distinctChanges$newValues$1) this.$transform$inlined), nodeConnectionComponent12.getSchedulerUpstream()), activationResultActivate2.needsEval);
            case 2:
                ActivationResult activationResultActivate3 = ((StateImpl) ((Function1) this.$stateImpl$inlined).invoke(evalScope)).getChanges().activate(evalScope, schedulable);
                if (activationResultActivate3 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent13 = activationResultActivate3.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent13.getDirectUpstream(), (StateImplKt$$ExternalSyntheticLambda26) this.$transform$inlined), nodeConnectionComponent13.getSchedulerUpstream()), activationResultActivate3.needsEval);
            case 3:
                ActivationResult activationResultActivate4 = ((StateImpl) ((Function1) this.$stateImpl$inlined).invoke(evalScope)).getChanges().activate(evalScope, schedulable);
                if (activationResultActivate4 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent14 = activationResultActivate4.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent14.getDirectUpstream(), (StateImplKt$$ExternalSyntheticLambda27) this.$transform$inlined), nodeConnectionComponent14.getSchedulerUpstream()), activationResultActivate4.needsEval);
            case 4:
                ActivationResult activationResultActivate5 = ((StateImplKt$mapStateImpl$$inlined$mapImpl$1) this.$stateImpl$inlined).activate(evalScope, schedulable);
                if (activationResultActivate5 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent15 = activationResultActivate5.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent15.getDirectUpstream(), (StateImplKt$distinctChanges$newValues$1) this.$transform$inlined), nodeConnectionComponent15.getSchedulerUpstream()), activationResultActivate5.needsEval);
            default:
                ActivationResult activationResultActivate6 = ((StateImpl) ((Init) this.$stateImpl$inlined).connect(evalScope)).getChanges().activate(evalScope, schedulable);
                if (activationResultActivate6 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent16 = activationResultActivate6.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent16.getDirectUpstream(), (StateImplKt$$ExternalSyntheticLambda12) this.$transform$inlined), nodeConnectionComponent16.getSchedulerUpstream()), activationResultActivate6.needsEval);
        }
    }
}
