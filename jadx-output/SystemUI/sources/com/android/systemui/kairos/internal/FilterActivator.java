package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FilterActivator {
    private final Function1 getUpstream;
    private final NameData nameData;
    private final Function2 predicate;

    public FilterActivator(NameData nameData, Function1 function1, Function2 function2) {
        this.nameData = nameData;
        this.getUpstream = function1;
        this.predicate = function2;
        TaggingKt.forceInit(nameData);
    }

    public final FilterNode activate(EvalScope evalScope, FilterLifecycle filterLifecycle) {
        FilterNode filterNode = new FilterNode(this.nameData, filterLifecycle, this, this.predicate);
        ActivationResult activationResultActivate = ((EventsImpl) this.getUpstream.invoke(evalScope)).activate(evalScope, filterNode.getSchedulable());
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
        boolean z = activationResultActivate.needsEval;
        filterNode.setUpstreamConnection(nodeConnectionComponent1);
        if (z && ((Boolean) this.predicate.invoke(evalScope, EventsImplKt.getPushEvent(nodeConnectionComponent1, 0, evalScope))).booleanValue()) {
            filterNode.updateEpoch(evalScope);
        }
        return filterNode;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
