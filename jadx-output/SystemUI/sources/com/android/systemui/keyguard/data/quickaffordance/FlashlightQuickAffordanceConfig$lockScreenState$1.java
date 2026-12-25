package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class FlashlightQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FlashlightQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightQuickAffordanceConfig$lockScreenState$1(FlashlightQuickAffordanceConfig flashlightQuickAffordanceConfig, Continuation continuation) {
        super(2, continuation);
        this.this$0 = flashlightQuickAffordanceConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlashlightQuickAffordanceConfig$lockScreenState$1 flashlightQuickAffordanceConfig$lockScreenState$1 = new FlashlightQuickAffordanceConfig$lockScreenState$1(this.this$0, continuation);
        flashlightQuickAffordanceConfig$lockScreenState$1.L$0 = obj;
        return flashlightQuickAffordanceConfig$lockScreenState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlashlightQuickAffordanceConfig$lockScreenState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlashlightQuickAffordanceConfig flashlightQuickAffordanceConfig = this.this$0;
            FlashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1 flashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1 = new FlashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1();
            flashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1.$$this$conflatedCallbackFlow = producerScope;
            flashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1.this$0 = flashlightQuickAffordanceConfig;
            VarHandle.storeStoreFence();
            ((FlashlightControllerImpl) flashlightQuickAffordanceConfig.flashlightController).addCallback(flashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1);
            FlashlightQuickAffordanceConfig flashlightQuickAffordanceConfig2 = this.this$0;
            FlashlightQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 flashlightQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 = new FlashlightQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0();
            flashlightQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0.f$0 = flashlightQuickAffordanceConfig2;
            flashlightQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0.f$1 = flashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(flashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, flashlightQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
