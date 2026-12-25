package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxPromptKt;
import com.android.systemui.kairos.util.NameData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1 implements EventsImpl {
    public final /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ EventsImpl $switchPromptImpl$inlined;

    public MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1(EventsImpl eventsImpl, NameData nameData) {
        this.$nameData$inlined = nameData;
        this.$switchPromptImpl$inlined = eventsImpl;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        ActivationResult activationResultActivate = this.$switchPromptImpl$inlined.activate(evalScope, schedulable);
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
        return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnectionComponent1.getDirectUpstream(), MuxPromptKt.AnonymousClass2.INSTANCE), nodeConnectionComponent1.getSchedulerUpstream()), activationResultActivate.needsEval);
    }
}
