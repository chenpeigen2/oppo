package com.android.systemui.kairos.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InputsKt$activated$$inlined$EventsImplCheap$1 implements EventsImpl {
    public /* synthetic */ InputNode $this_activated$inlined;

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        InputNode inputNode = this.$this_activated$inlined;
        inputNode.addDownstreamAndActivateIfNeeded(schedulable, evalScope);
        return new ActivationResult(new NodeConnection(inputNode, inputNode), inputNode.hasCurrentValue(0, evalScope));
    }
}
