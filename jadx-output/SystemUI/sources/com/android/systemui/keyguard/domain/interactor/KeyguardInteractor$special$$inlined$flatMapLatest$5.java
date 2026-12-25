package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.shade.data.repository.ShadeRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardInteractor$special$$inlined$flatMapLatest$5 extends SuspendLambda implements Function3 {
    final /* synthetic */ ShadeRepository $shadeRepository$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ KeyguardInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardInteractor$special$$inlined$flatMapLatest$5(Continuation continuation, ShadeRepository shadeRepository, KeyguardInteractor keyguardInteractor) {
        super(3, continuation);
        this.$shadeRepository$inlined = shadeRepository;
        this.this$0 = keyguardInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardInteractor$special$$inlined$flatMapLatest$5 keyguardInteractor$special$$inlined$flatMapLatest$5 = new KeyguardInteractor$special$$inlined$flatMapLatest$5((Continuation) obj3, this.$shadeRepository$inlined, this.this$0);
        keyguardInteractor$special$$inlined$flatMapLatest$5.L$0 = (FlowCollector) obj;
        keyguardInteractor$special$$inlined$flatMapLatest$5.L$1 = obj2;
        return keyguardInteractor$special$$inlined$flatMapLatest$5.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowCombineTransform = FlowKt.combineTransform(FlowKt.onStart(this.$shadeRepository$inlined.getLegacyShadeExpansion(), new KeyguardInteractor$keyguardTranslationY$1$1(2, null)), FlowKt.onStart(this.this$0.keyguardTransitionInteractor.transitionValue(KeyguardState.GONE), new KeyguardInteractor$keyguardTranslationY$1$2(2, null)), new KeyguardInteractor$keyguardTranslationY$1$3(((Number) obj2).intValue(), null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowCombineTransform, this) == coroutine_suspended) {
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
