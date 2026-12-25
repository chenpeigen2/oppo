package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PullNodesKt$cached$$inlined$EventsImplCheap$1 implements EventsImpl {
    public /* synthetic */ Object $key$inlined;
    public /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId = 0;
    public /* synthetic */ Object $this_cached$inlined;

    public PullNodesKt$cached$$inlined$EventsImplCheap$1(Function1 function1, NameData nameData, Function3 function3) {
        this.$this_cached$inlined = function1;
        this.$nameData$inlined = nameData;
        this.$key$inlined = function3;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((EventsImpl) this.$this_cached$inlined).activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
                return new ActivationResult(new NodeConnection(new CachedNode(this.$nameData$inlined, (TransactionCache) this.$key$inlined, nodeConnectionComponent1.getDirectUpstream()), nodeConnectionComponent1.getSchedulerUpstream()), activationResultActivate.needsEval);
            default:
                ActivationResult activationResultActivate2 = ((EventsImpl) ((Function1) this.$this_cached$inlined).invoke(evalScope)).activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent12 = activationResultActivate2.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent12.getDirectUpstream(), (Function3) this.$key$inlined), nodeConnectionComponent12.getSchedulerUpstream()), activationResultActivate2.needsEval);
        }
    }

    public /* synthetic */ PullNodesKt$cached$$inlined$EventsImplCheap$1() {
    }
}
