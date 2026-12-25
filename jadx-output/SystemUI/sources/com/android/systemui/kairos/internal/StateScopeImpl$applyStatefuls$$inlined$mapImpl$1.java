package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StateScopeImpl$applyStatefuls$$inlined$mapImpl$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Events $this_applyStatefuls$inlined;
    public /* synthetic */ Function3 $transform$inlined;

    public /* synthetic */ StateScopeImpl$applyStatefuls$$inlined$mapImpl$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((EventsImpl) EventsKt.getInit(this.$this_applyStatefuls$inlined).connect(evalScope)).activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent1.getDirectUpstream(), (StateScopeImpl$$ExternalSyntheticLambda2) this.$transform$inlined), nodeConnectionComponent1.getSchedulerUpstream()), activationResultActivate.needsEval);
            case 1:
                ActivationResult activationResultActivate2 = ((EventsImpl) EventsKt.getInit(this.$this_applyStatefuls$inlined).connect(evalScope)).activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent12 = activationResultActivate2.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent12.getDirectUpstream(), (StateScopeImpl$$ExternalSyntheticLambda4) this.$transform$inlined), nodeConnectionComponent12.getSchedulerUpstream()), activationResultActivate2.needsEval);
            default:
                ActivationResult activationResultActivate3 = ((EventsImpl) EventsKt.getInit(this.$this_applyStatefuls$inlined).connect(evalScope)).activate(evalScope, schedulable);
                if (activationResultActivate3 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent13 = activationResultActivate3.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent13.getDirectUpstream(), (IncrementalImplKt$calmUpdates$maybeChanges$1) this.$transform$inlined), nodeConnectionComponent13.getSchedulerUpstream()), activationResultActivate3.needsEval);
        }
    }
}
