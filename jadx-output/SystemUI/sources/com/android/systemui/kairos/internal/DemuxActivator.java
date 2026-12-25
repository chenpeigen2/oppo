package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DemuxActivator {
    private final NameData nameData;
    private final Integer numKeys;
    private final MutableMapK.Factory storeFactory;
    private final EventsImpl upstream;

    public DemuxActivator(NameData nameData, Integer num, EventsImpl eventsImpl, MutableMapK.Factory factory) {
        this.nameData = nameData;
        this.numKeys = num;
        this.upstream = eventsImpl;
        this.storeFactory = factory;
        TaggingKt.forceInit(nameData);
    }

    public final DemuxNode activate(EvalScope evalScope, DemuxLifecycle demuxLifecycle) {
        DemuxNode demuxNode = new DemuxNode(this.nameData, this.storeFactory.create(this.numKeys), demuxLifecycle, this);
        ActivationResult activationResultActivate = this.upstream.activate(evalScope, demuxNode.getSchedulable());
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
        boolean z = activationResultActivate.needsEval;
        demuxNode.setUpstreamConnection(nodeConnectionComponent1);
        if (z) {
            demuxNode.updateEpoch(evalScope);
        }
        return demuxNode;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
