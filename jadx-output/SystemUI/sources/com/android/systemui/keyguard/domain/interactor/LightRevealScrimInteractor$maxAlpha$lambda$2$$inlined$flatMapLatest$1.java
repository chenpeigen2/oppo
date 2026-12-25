package com.android.systemui.keyguard.domain.interactor;

import java.lang.invoke.VarHandle;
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
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LightRevealScrimInteractor$maxAlpha$lambda$2$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LightRevealScrimInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightRevealScrimInteractor$maxAlpha$lambda$2$$inlined$flatMapLatest$1(LightRevealScrimInteractor lightRevealScrimInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = lightRevealScrimInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LightRevealScrimInteractor$maxAlpha$lambda$2$$inlined$flatMapLatest$1 lightRevealScrimInteractor$maxAlpha$lambda$2$$inlined$flatMapLatest$1 = new LightRevealScrimInteractor$maxAlpha$lambda$2$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        lightRevealScrimInteractor$maxAlpha$lambda$2$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        lightRevealScrimInteractor$maxAlpha$lambda$2$$inlined$flatMapLatest$1.L$1 = obj2;
        return lightRevealScrimInteractor$maxAlpha$lambda$2$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                flowFlowOf = FlowKt.flowOf(Boxing.boxFloat(1.0f));
            } else {
                StateFlow useDarkWallpaperScrim = this.this$0.repository.getUseDarkWallpaperScrim();
                LightRevealScrimInteractor$maxAlpha$lambda$2$lambda$1$$inlined$map$1 lightRevealScrimInteractor$maxAlpha$lambda$2$lambda$1$$inlined$map$1 = new LightRevealScrimInteractor$maxAlpha$lambda$2$lambda$1$$inlined$map$1();
                lightRevealScrimInteractor$maxAlpha$lambda$2$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = useDarkWallpaperScrim;
                VarHandle.storeStoreFence();
                flowFlowOf = lightRevealScrimInteractor$maxAlpha$lambda$2$lambda$1$$inlined$map$1;
            }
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
