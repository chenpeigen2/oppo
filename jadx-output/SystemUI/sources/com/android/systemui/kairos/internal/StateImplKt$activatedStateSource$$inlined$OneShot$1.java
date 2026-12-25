package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.Schedulable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StateImplKt$activatedStateSource$$inlined$OneShot$1 implements Function2 {
    public final /* synthetic */ EventsImpl $calm$inlined;
    public final /* synthetic */ StateSource $store$inlined;

    public StateImplKt$activatedStateSource$$inlined$OneShot$1(EventsImpl eventsImpl, StateSource stateSource) {
        this.$calm$inlined = eventsImpl;
        this.$store$inlined = stateSource;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EvalScope evalScope = (EvalScope) obj;
        StateSource stateSource = this.$store$inlined;
        ActivationResult activationResultActivate = this.$calm$inlined.activate(evalScope, new Schedulable.S(stateSource));
        if (activationResultActivate != null) {
            NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
            boolean z = activationResultActivate.needsEval;
            stateSource.setUpstreamConnection(nodeConnectionComponent1);
            if (z) {
                stateSource.schedule(0, evalScope);
            }
        }
        return Unit.INSTANCE;
    }
}
