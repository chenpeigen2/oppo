package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.ActivationResult;
import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.MapNode;
import com.android.systemui.kairos.internal.NodeConnection;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SwitchKt$switchEvents$$inlined$mapImpl$1 implements EventsImpl {
    public /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State $this_switchEvents$inlined;
    public /* synthetic */ Function3 $transform$inlined;

    public /* synthetic */ SwitchKt$switchEvents$$inlined$mapImpl$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((StateImpl) this.$this_switchEvents$inlined.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(evalScope)).getChanges().activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent1.getDirectUpstream(), (SwitchKt$$ExternalSyntheticLambda0) this.$transform$inlined), nodeConnectionComponent1.getSchedulerUpstream()), activationResultActivate.needsEval);
            default:
                ActivationResult activationResultActivate2 = ((StateImpl) this.$this_switchEvents$inlined.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(evalScope)).getChanges().activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnectionComponent12 = activationResultActivate2.component1();
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent12.getDirectUpstream(), (SwitchKt$$ExternalSyntheticLambda0) this.$transform$inlined), nodeConnectionComponent12.getSchedulerUpstream()), activationResultActivate2.needsEval);
        }
    }
}
