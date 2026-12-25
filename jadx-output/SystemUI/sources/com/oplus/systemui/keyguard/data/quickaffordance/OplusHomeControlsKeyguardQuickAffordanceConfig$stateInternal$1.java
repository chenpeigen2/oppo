package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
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
/* loaded from: classes4.dex */
final class OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ControlsListingController $listingController;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OplusHomeControlsKeyguardQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1(ControlsListingController controlsListingController, OplusHomeControlsKeyguardQuickAffordanceConfig oplusHomeControlsKeyguardQuickAffordanceConfig, Continuation continuation) {
        super(2, continuation);
        this.$listingController = controlsListingController;
        this.this$0 = oplusHomeControlsKeyguardQuickAffordanceConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1 oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1 = new OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1(this.$listingController, this.this$0, continuation);
        oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1.L$0 = obj;
        return oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusHomeControlsKeyguardQuickAffordanceConfig oplusHomeControlsKeyguardQuickAffordanceConfig = this.this$0;
            OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1 oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1 = new OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1();
            oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1.this$0 = oplusHomeControlsKeyguardQuickAffordanceConfig;
            oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) this.$listingController;
            controlsListingControllerImpl.getClass();
            controlsListingControllerImpl.addCallback((ControlsListingController.ControlsListingCallback) oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1);
            ControlsListingController controlsListingController = this.$listingController;
            OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$$ExternalSyntheticLambda0 oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$$ExternalSyntheticLambda0 = new OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$$ExternalSyntheticLambda0();
            oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$$ExternalSyntheticLambda0.f$0 = controlsListingController;
            oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$$ExternalSyntheticLambda0.f$1 = oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
