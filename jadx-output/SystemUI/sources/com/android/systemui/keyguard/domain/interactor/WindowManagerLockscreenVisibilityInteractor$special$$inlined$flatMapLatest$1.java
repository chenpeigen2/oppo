package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.TransitionStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ FromAlternateBouncerTransitionInteractor $fromAlternateBouncerInteractor$inlined;
    final /* synthetic */ FromPrimaryBouncerTransitionInteractor $fromBouncerInteractor$inlined;
    final /* synthetic */ FromLockscreenTransitionInteractor $fromLockscreenInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor, FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor, FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor) {
        super(3, continuation);
        this.$fromLockscreenInteractor$inlined = fromLockscreenTransitionInteractor;
        this.$fromBouncerInteractor$inlined = fromPrimaryBouncerTransitionInteractor;
        this.$fromAlternateBouncerInteractor$inlined = fromAlternateBouncerTransitionInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$1 windowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$1 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$fromLockscreenInteractor$inlined, this.$fromBouncerInteractor$inlined, this.$fromAlternateBouncerInteractor$inlined);
        windowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        windowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return windowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iOrdinal = ((TransitionStep) obj2).getFrom().ordinal();
            Flow flowFlowOf = iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 6 ? iOrdinal != 10 ? FlowKt.flowOf((Object) null) : FlowKt.flowOf(Boxing.boxBoolean(false)) : this.$fromLockscreenInteractor$inlined.getSurfaceBehindVisibility() : this.$fromBouncerInteractor$inlined.getSurfaceBehindVisibility() : this.$fromAlternateBouncerInteractor$inlined.getSurfaceBehindVisibility();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
