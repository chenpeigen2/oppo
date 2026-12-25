package com.android.systemui.keyguard.domain.interactor;

import android.content.res.Resources;
import java.lang.invoke.VarHandle;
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
/* loaded from: classes3.dex */
public final class BurnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ boolean $isXAxis$inlined;
    final /* synthetic */ int $maxBurnInOffsetResourceId$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BurnInInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BurnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1(Continuation continuation, BurnInInteractor burnInInteractor, int i, boolean z) {
        super(3, continuation);
        this.this$0 = burnInInteractor;
        this.$maxBurnInOffsetResourceId$inlined = i;
        this.$isXAxis$inlined = z;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BurnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1 burnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1 = new BurnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$maxBurnInOffsetResourceId$inlined, this.$isXAxis$inlined);
        burnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        burnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1.L$1 = obj2;
        return burnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            float fFloatValue = ((Number) obj2).floatValue();
            int dimensionPixelSize = this.this$0.context.getResources().getDimensionPixelSize(this.$maxBurnInOffsetResourceId$inlined);
            Flow dozeTimeTick = this.this$0.keyguardInteractor.getDozeTimeTick();
            BurnInInteractor burnInInteractor = this.this$0;
            boolean z = this.$isXAxis$inlined;
            BurnInInteractor$burnInOffsetDefinedInPixels$1$1 burnInInteractor$burnInOffsetDefinedInPixels$1$1 = new BurnInInteractor$burnInOffsetDefinedInPixels$1$1();
            burnInInteractor$burnInOffsetDefinedInPixels$1$1.this$0 = burnInInteractor;
            burnInInteractor$burnInOffsetDefinedInPixels$1$1.$maxBurnInOffsetPixels = dimensionPixelSize;
            burnInInteractor$burnInOffsetDefinedInPixels$1$1.$isXAxis = z;
            burnInInteractor$burnInOffsetDefinedInPixels$1$1.$scale = fFloatValue;
            VarHandle.storeStoreFence();
            Flow flowConflate = FlowKt.conflate(dozeTimeTick);
            BurnInInteractor$special$$inlined$mapDirect$1 burnInInteractor$special$$inlined$mapDirect$1 = new BurnInInteractor$special$$inlined$mapDirect$1(2);
            burnInInteractor$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
            burnInInteractor$special$$inlined$mapDirect$1.$callee$inlined = burnInInteractor$burnInOffsetDefinedInPixels$1$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, burnInInteractor$special$$inlined$mapDirect$1, this) == coroutine_suspended) {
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
